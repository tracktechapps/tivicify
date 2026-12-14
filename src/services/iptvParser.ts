import { ChannelItem } from '../types';

/**
 * Create a stable deterministic ID from channel name and stream URL
 * so React keys, favorites, and Multi-View slots never collide or shift.
 */
function createStableChannelId(name: string, streamUrl: string): string {
  const input = `${name.trim().toLowerCase()}|${streamUrl.trim()}`;
  let hash = 2166136261;
  for (let i = 0; i < input.length; i++) {
    hash ^= input.charCodeAt(i);
    hash = Math.imul(hash, 16777619);
  }
  return `iptv-${(hash >>> 0).toString(36)}`;
}

/**
 * Infer streamType from a stream URL accurately (supports query strings, YouTube, etc.)
 */
export function detectStreamType(url: string): 'hls' | 'mp4' | 'embed' {
  const lower = url.toLowerCase().trim();
  if (
    lower.includes('youtube.com/') ||
    lower.includes('youtu.be/') ||
    lower.includes('twitch.tv/') ||
    lower.includes('dailymotion.com/embed')
  ) {
    return 'embed';
  }
  if (lower.includes('.m3u8') || lower.includes('cmaf') || lower.includes('/hls/')) {
    return 'hls';
  }
  if (lower.includes('.mp4') || lower.includes('.webm') || lower.includes('.mkv')) {
    return 'mp4';
  }
  // Most IPTV streams without extensions are HLS or MPEG-TS
  return 'hls';
}

/**
 * Convert raw YouTube URLs into clean embeddable URLs where possible
 */
export function normalizeEmbedUrl(url: string): string {
  const trimmed = url.trim();
  // https://www.youtube.com/channel/UC.../live
  const channelLiveMatch = trimmed.match(/youtube\.com\/channel\/(UC[a-zA-Z0-9_-]+)/i);
  if (channelLiveMatch) {
    return `https://www.youtube.com/embed/live_stream?channel=${channelLiveMatch[1]}&autoplay=1`;
  }
  // https://www.youtube.com/watch?v=VIDEO_ID
  const watchMatch = trimmed.match(/[?&]v=([a-zA-Z0-9_-]{11})/);
  if (watchMatch) {
    return `https://www.youtube.com/embed/${watchMatch[1]}?autoplay=1`;
  }
  // https://youtu.be/VIDEO_ID
  const shortMatch = trimmed.match(/youtu\.be\/([a-zA-Z0-9_-]{11})/);
  if (shortMatch) {
    return `https://www.youtube.com/embed/${shortMatch[1]}?autoplay=1`;
  }
  return trimmed;
}

export function parseM3UPlaylist(content: string): ChannelItem[] {
  const lines = content.split(/\r?\n/);
  const channels: ChannelItem[] = [];
  const seenUrls = new Set<string>();

  let currentChannel: Partial<ChannelItem> | null = null;

  for (let i = 0; i < lines.length; i++) {
    const line = lines[i].trim();

    if (!line) continue;

    if (line.startsWith('#EXTINF:')) {
      currentChannel = {};

      const tvgNameMatch = line.match(/tvg-name="([^"]+)"/i);
      const tvgLogoMatch = line.match(/tvg-logo="([^"]+)"/i);
      const groupTitleMatch = line.match(/group-title="([^"]+)"/i);

      const commaIndex = line.lastIndexOf(',');
      let channelName = commaIndex !== -1 ? line.substring(commaIndex + 1).trim() : '';

      if (!channelName && tvgNameMatch) {
        channelName = tvgNameMatch[1];
      }

      // Clean up Free-TV / iptv-org markers like Ⓨ or [Geo-blocked]
      channelName = channelName.replace(/\s*Ⓨ\s*$/u, '').trim();

      currentChannel.name = channelName || 'Untitled Channel';
      currentChannel.logoUrl = tvgLogoMatch ? tvgLogoMatch[1] : undefined;
      currentChannel.category = groupTitleMatch
        ? groupTitleMatch[1].split(';')[0].trim() || 'General'
        : 'General';
    } else if (
      !line.startsWith('#') &&
      (line.startsWith('http://') ||
        line.startsWith('https://') ||
        line.toLowerCase().includes('.m3u8') ||
        line.toLowerCase().includes('.ts'))
    ) {
      if (currentChannel) {
        const normalizedUrl = line.trim();
        if (seenUrls.has(normalizedUrl)) {
          currentChannel = null;
          continue;
        }
        seenUrls.add(normalizedUrl);

        const streamType = detectStreamType(normalizedUrl);
        const name = currentChannel.name || `Channel ${channels.length + 1}`;

        channels.push({
          id: createStableChannelId(name, normalizedUrl),
          name,
          logoUrl: currentChannel.logoUrl,
          streamUrl: normalizedUrl,
          streamType,
          category: currentChannel.category || 'General',
          currentProgram: 'Live Broadcast',
          epgDescription: 'Streaming live broadcast feed via IPTV directory.',
        });
        currentChannel = null;
      }
    }
  }

  return channels;
}

export async function fetchM3UFromUrl(url: string): Promise<ChannelItem[]> {
  const response = await fetch(url);
  if (!response.ok) {
    throw new Error(`Failed to load playlist: ${response.statusText}`);
  }
  const text = await response.text();
  return parseM3UPlaylist(text);
}
