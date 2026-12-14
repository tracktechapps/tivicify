<?php
// Tivicify CORS & Mixed-Content HLS Stream Proxy
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type, Range, Authorization');

if (($_SERVER['REQUEST_METHOD'] ?? '') === 'OPTIONS') {
    http_response_code(200);
    exit;
}

$targetUrl = trim($_GET['url'] ?? '');
if (empty($targetUrl) || !preg_match('/^https?:\/\//i', $targetUrl)) {
    http_response_code(400);
    header('Content-Type: application/json');
    echo json_encode(['error' => 'Invalid or missing stream URL']);
    exit;
}

// SSRF protection: block loopback / private / link-local hosts
$parsed = parse_url($targetUrl);
$host = $parsed['host'] ?? '';
if (empty($host) || in_array(strtolower($host), ['localhost', '127.0.0.1', '::1'])) {
    http_response_code(403);
    exit;
}
$ip = gethostbyname($host);
if (filter_var($ip, FILTER_VALIDATE_IP, FILTER_FLAG_NO_PRIV_RANGE | FILTER_FLAG_NO_RES_RANGE) === false) {
    http_response_code(403);
    exit;
}

$ch = curl_init($targetUrl);
curl_setopt_array($ch, [
    CURLOPT_RETURNTRANSFER => true,
    CURLOPT_FOLLOWLOCATION => true,
    CURLOPT_MAXREDIRS => 5,
    CURLOPT_CONNECTTIMEOUT => 6,
    CURLOPT_TIMEOUT => 15,
    CURLOPT_SSL_VERIFYPEER => false,
    CURLOPT_USERAGENT => 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36',
    CURLOPT_HTTPHEADER => [
        'Accept: */*',
        'Connection: keep-alive'
    ]
]);

$body = curl_exec($ch);
$status = curl_getinfo($ch, CURLINFO_HTTP_CODE);
$contentType = curl_getinfo($ch, CURLINFO_CONTENT_TYPE) ?: 'application/octet-stream';
$effectiveUrl = curl_getinfo($ch, CURLINFO_EFFECTIVE_URL) ?: $targetUrl;
$curlErr = curl_error($ch);
curl_close($ch);

if ($body === false || $status >= 400 || $status === 0) {
    http_response_code($status >= 400 ? $status : 502);
    header('Content-Type: application/json');
    echo json_encode(['error' => 'Upstream stream unavailable', 'status' => $status, 'detail' => $curlErr]);
    exit;
}

// Check if response is an M3U8 playlist
$isPlaylist = stripos($contentType, 'mpegurl') !== false
    || stripos($effectiveUrl, '.m3u8') !== false
    || strpos(ltrim($body), '#EXTM3U') === 0;

if ($isPlaylist) {
    header('Content-Type: application/vnd.apple.mpegurl; charset=UTF-8');
    header('Cache-Control: no-cache');

    // Compute base URL for resolving relative paths
    $effParts = parse_url($effectiveUrl);
    $schemeHost = ($effParts['scheme'] ?? 'https') . '://' . ($effParts['host'] ?? $host)
        . (isset($effParts['port']) ? ':' . $effParts['port'] : '');
    $path = $effParts['path'] ?? '/';
    $baseDir = substr($path, 0, strrpos($path, '/') + 1);

    $scheme = (!empty($_SERVER['HTTPS']) && $_SERVER['HTTPS'] !== 'off') ? 'https' : 'http';
    $proxyBase = $scheme . '://' . ($_SERVER['HTTP_HOST'] ?? 'localhost') . strtok($_SERVER['REQUEST_URI'], '?') . '?url=';

    $resolveUrl = function ($ref) use ($schemeHost, $baseDir, $effParts) {
        $ref = trim($ref);
        if (preg_match('/^https?:\/\//i', $ref)) return $ref;
        if (strpos($ref, '//') === 0) return ($effParts['scheme'] ?? 'https') . ':' . $ref;
        if (strpos($ref, '/') === 0) return $schemeHost . $ref;
        return $schemeHost . $baseDir . $ref;
    };

    $lines = preg_split("/\r?\n/", $body);
    $out = [];
    foreach ($lines as $line) {
        $trimmed = trim($line);
        if ($trimmed === '') {
            $out[] = $line;
            continue;
        }
        // Rewrite URI="..." inside EXT-X-KEY / EXT-X-MEDIA / EXT-X-MAP tags
        if ($trimmed[0] === '#') {
            $rewritten = preg_replace_callback('/URI="([^"]+)"/i', function ($m) use ($resolveUrl, $proxyBase) {
                return 'URI="' . $proxyBase . urlencode($resolveUrl($m[1])) . '"';
            }, $line);
            $out[] = $rewritten;
            continue;
        }
        $out[] = $proxyBase . urlencode($resolveUrl($trimmed));
    }
    echo implode("\n", $out);
    exit;
}

// Binary segment passthrough
header('Content-Type: ' . $contentType);
echo $body;
