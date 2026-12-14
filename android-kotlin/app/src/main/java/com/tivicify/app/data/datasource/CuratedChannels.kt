package com.tivicify.app.data.datasource

import com.tivicify.app.data.model.ChannelItem

object CuratedChannels {
    val channels: List<ChannelItem> = listOf(
        // --- NIGERIAN & AFRICAN VERIFIED LIVE TV ---
        ChannelItem(
            id = "ch-ng-news-central",
            name = "News Central HD",
            logoUrl = "https://i.imgur.com/1oSxhmp.png",
            streamUrl = "https://wf.newscentral.ng:8443/hls/stream.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "News Central Live & African Perspectives",
            epgDescription = "24/7 pan-African news network broadcasting live from Lagos with breaking Nigerian and continental headlines.",
            channelNumber = 101
        ),
        ChannelItem(
            id = "ch-ng-ait",
            name = "AIT Live (Africa Independent TV)",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/2/25/AIT_Logo.jpg",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_001/Stream/playlist.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "Kakaaki: The African Voice",
            epgDescription = "Nigeria's pioneer independent television network covering politics, national affairs, culture, and drama.",
            channelNumber = 102
        ),
        ChannelItem(
            id = "ch-ng-arise-news",
            name = "Arise News HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/e/e4/Arise_News_logo.png",
            streamUrl = "https://live20.bozztv.com/dvrfl06/astv/astv-arise/index.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "The Morning Show with Reuben Abati",
            epgDescription = "Premier international news broadcasting live from Lagos, Abuja, London and New York with in-depth African analysis.",
            channelNumber = 103
        ),
        ChannelItem(
            id = "ch-ng-channels-tv",
            name = "Channels TV HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/7/76/Channels_TV.jpg",
            streamUrl = "https://cs2.push2stream.com/CHANNELSTV-DVR/playlist.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "Politics Today & News at 10",
            epgDescription = "Multi-award-winning 24/7 Nigerian news station providing balanced national reporting and investigative journalism.",
            channelNumber = 104
        ),
        ChannelItem(
            id = "ch-ng-tvc-news",
            name = "TVC News Nigeria HD",
            logoUrl = "https://i.imgur.com/ReV8R5S.png",
            streamUrl = "https://tvce.gridpapaservers.com/TVCSEPT/ngrp:myStream_all/playlist.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "TVC Breakfast & Journalists' Hangout",
            epgDescription = "Live 24-hour Nigerian and African news, breaking headlines, business, and investigative reporting from Lagos.",
            channelNumber = 105
        ),
        ChannelItem(
            id = "ch-ng-wazobia-max",
            name = "Wazobia Max TV Nigeria",
            logoUrl = "https://i.imgur.com/sEnLR0B.jpeg",
            streamUrl = "https://wazobia.live:8333/channel/wmax.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "Pidgin Comedy, Talk & Nollywood",
            epgDescription = "Nigeria's #1 Pidgin English television network delivering entertainment, comedy, music, and lifestyle.",
            channelNumber = 106
        ),
        ChannelItem(
            id = "ch-ng-rave-tv",
            name = "Rave TV Lagos",
            logoUrl = "https://i.imgur.com/pXKQE0G.png",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_039/Stream/playlist.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "City Pulse Lagos & Youth Culture",
            epgDescription = "Interactive, youth-oriented entertainment and lifestyle television station.",
            channelNumber = 107
        ),
        ChannelItem(
            id = "ch-ng-itage-tv",
            name = "Itage TV Nigeria",
            logoUrl = "https://i.imgur.com/ojLIfkt.jpeg",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_011/Stream/playlist.m3u8",
            category = "Movies",
            country = "Nigeria 🇳🇬",
            currentProgram = "African Cinema, Drama & Culture",
            epgDescription = "Nigerian entertainment television showcasing Nollywood storytelling, dramas, and cultural programming.",
            channelNumber = 108
        ),
        ChannelItem(
            id = "ch-ng-superscreen",
            name = "Superscreen TV Lagos",
            logoUrl = "https://i.imgur.com/DuhRy48.png",
            streamUrl = "https://video1.getstreamhosting.com:1936/8398/8398/playlist.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "Lagos Live & Family Shows",
            epgDescription = "Independent Nigerian family television network featuring drama, talk shows, and music.",
            channelNumber = 109
        ),
        ChannelItem(
            id = "ch-redbull-tv",
            name = "Red Bull Action TV",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/f/f5/RedBullTVLogo.svg",
            streamUrl = "https://amg01076-redbull-redbulltv-samsungau-440ba.amagi.tv/playlist/amg01076-redbull-redbulltv-samsungau/playlist.m3u8",
            backupStreamUrls = listOf("https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8"),
            category = "Sports",
            country = "Sports ⚽",
            currentProgram = "Extreme Sports & Championship Live",
            epgDescription = "24/7 extreme sports action: international motorsport, cliff diving, surfing, and championship highlights.",
            channelNumber = 110
        ),
        ChannelItem(
            id = "ch-fifa-sports",
            name = "FIFA+ Live Football Channel",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/1/10/FIFA_logo_without_slogan.svg",
            streamUrl = "https://fifa-fifaplus1-1-au.samsung.wurl.tv/playlist.m3u8",
            category = "Sports",
            country = "Sports ⚽",
            currentProgram = "World Cup Rewind & International Live Matches",
            epgDescription = "Official FIFA channel streaming world championship football archives, live domestic league matches, and player documentaries.",
            channelNumber = 111
        ),
        ChannelItem(
            id = "ch-ng-waptv",
            name = "Wap TV Nigeria (Wale Adenuga)",
            logoUrl = "https://i.imgur.com/Djng8pI.png",
            streamUrl = "https://newproxy3.vidivu.tv/waptv/index.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "Papa Ajasco & Company, Akpan & Oduma",
            epgDescription = "Popular indigenous family entertainment network showcasing Papa Ajasco comedy, Nollywood drama, and Nigerian cultural shows.",
            channelNumber = 112
        ),
        ChannelItem(
            id = "ch-ng-soundcity",
            name = "Soundcity TV Nigeria",
            logoUrl = "https://i.imgur.com/fKtPcT4.png",
            streamUrl = "https://cs2.push2stream.com/SOUNDCITY/playlist.m3u8",
            category = "Music",
            country = "Nigeria 🇳🇬",
            currentProgram = "Top 10 Nigeria Countdown & Afrobeats 24/7",
            epgDescription = "Pan-African music and lifestyle channel delivering non-stop music videos, artist interviews, and awards.",
            channelNumber = 113
        ),
        ChannelItem(
            id = "ch-ng-advocate",
            name = "Advocate Broadcasting Network",
            logoUrl = "https://i.imgur.com/eZrhTam.png",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_045/Stream/playlist.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "National Affairs & Commentary",
            epgDescription = "Nigerian news, current affairs, and community broadcasting network.",
            channelNumber = 114
        ),
        ChannelItem(
            id = "ch-ng-loveworldsat",
            name = "LoveworldSAT Nigeria",
            logoUrl = "https://i.imgur.com/Fg65XCS.png",
            streamUrl = "https://cdnstack.internetmultimediaonline.org/lwsat/lwsat.stream/index.m3u8",
            category = "Religious",
            country = "Nigeria 🇳🇬",
            currentProgram = "Your Loveworld Specials & Global Prayer",
            epgDescription = "Global satellite television network delivering Christian programming and youth ministry.",
            channelNumber = 115
        ),

        // --- KID ZONE & CARTOONS ---
        ChannelItem(
            id = "ch-cartoon-network",
            name = "Cartoon Network (India)",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/8/80/Cartoon_Network_2010_logo.svg",
            streamUrl = "https://drk6xq0vhn.gpcdn.net/live/cn_sd_abr/index.m3u8",
            category = "Kids",
            country = "Kid Zone 👶",
            currentProgram = "Ben 10, Teen Titans & Classic Toons",
            epgDescription = "Non-stop top-rated animation series, adventures, and cartoons for children of all ages.",
            channelNumber = 201
        ),
        ChannelItem(
            id = "ch-cartoon-classics",
            name = "Cartoon Classics 24/7",
            logoUrl = "https://images.unsplash.com/photo-1534447677768-be436bb09401?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://daiconnect.com/live/hls/tvup/rk-cartoonclassics/578f4b7eb725168349ec0af81b21d388/index.m3u8",
            category = "Kids",
            country = "Kid Zone 👶",
            currentProgram = "Looney Tunes, Popeye & Vintage Cartoons",
            epgDescription = "Timeless classic animation, Popeye, Betty Boop, and Golden Age animated shorts restored.",
            channelNumber = 202
        ),
        ChannelItem(
            id = "ch-abc-kids",
            name = "ABC Kids TV Zone",
            logoUrl = "https://images.unsplash.com/photo-1563089145-599997674d42?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://c.mjh.nz/abc-kids.m3u8",
            category = "Kids",
            country = "Kid Zone 👶",
            currentProgram = "Preschool Learning & Animated Adventures",
            epgDescription = "Safe, educational, award-winning programs designed for young children and families.",
            channelNumber = 203
        ),

        // --- TECH, SCIENCE & EXPLORATION ---
        ChannelItem(
            id = "ch-discovery-channel",
            name = "Discovery Channel HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/2/23/Discovery_Channel_logo_2019.svg",
            streamUrl = "https://streaming.aurora.enhanced.live/live/mpc/enl0eG1mLmVncmVzcy5mZDJ2eHI=/out/v1/IT_SIMULCAST/DISCOVERYCHANNEL/CMAF/index.m3u8",
            category = "Tech",
            country = "Tech & Science 🔬",
            currentProgram = "Mythbusters & Modern Engineering",
            epgDescription = "Premier international science and technology network exploring modern innovation and wildlife.",
            channelNumber = 301
        ),
        ChannelItem(
            id = "ch-discovery-science",
            name = "Discovery Science HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/4/4e/Discovery_Science_logo_2017.svg",
            streamUrl = "https://drk6xq0vhn.gpcdn.net/live/discovery_science_abr/index.m3u8",
            category = "Tech",
            country = "Tech & Science 🔬",
            currentProgram = "How It's Made & Space Mysteries",
            epgDescription = "In-depth tech documentaries, futuristic robotics, physics breakthroughs, and cosmos explorations.",
            channelNumber = 302
        ),
        ChannelItem(
            id = "ch-nasa-hd",
            name = "NASA TV HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/e/e5/NASA_logo.svg",
            streamUrl = "https://ntv1.akamaized.net/hls/live/2014075/NASA-NTV1-HLS/master.m3u8",
            category = "Tech",
            country = "USA / Tech 🚀",
            currentProgram = "Live ISS Feed & Artemis Deep Space",
            epgDescription = "Continuous high definition live space exploration, rocket launches, and spacewalks from NASA.",
            channelNumber = 303
        ),

        // --- GLOBAL NEWS ---
        ChannelItem(
            id = "ch-aljazeera-en",
            name = "Al Jazeera English HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/f/f2/Al_Jazeera_English_logo.svg",
            streamUrl = "https://live-hls-web-aje.getaj.net/AJE/03.m3u8",
            category = "News",
            country = "Global 🌍",
            currentProgram = "NewsHour Live & Inside Story",
            epgDescription = "Global international news channel broadcasting unbiased reporting from the Middle East, Africa, and beyond.",
            channelNumber = 401
        ),
        ChannelItem(
            id = "ch-sky-news",
            name = "Sky News UK",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/3/30/Sky_News_logo_2015.svg",
            streamUrl = "https://skynews-live.akamaized.net/hls/live/2011550/skynews_live1/index.m3u8",
            category = "News",
            country = "UK 🇬🇧",
            currentProgram = "Sky News at Ten & Global View",
            epgDescription = "Award-winning continuous news broadcasting from London and around the globe.",
            channelNumber = 402
        ),
        ChannelItem(
            id = "ch-dw-english",
            name = "DW News 24/7",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/7/75/Deutsche_Welle_symbol_2012.svg",
            streamUrl = "https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8",
            category = "News",
            country = "Germany 🇩🇪",
            currentProgram = "Global NewsHour & Business Insights",
            epgDescription = "Germany international broadcaster delivering worldwide news and investigative reports in English.",
            channelNumber = 403
        ),
        ChannelItem(
            id = "ch-france24-en",
            name = "France 24 HD",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/2/23/France24_2013_logo.svg",
            streamUrl = "https://static.france24.com/live/F24_EN_LO_HLS/live_tv.m3u8",
            category = "News",
            country = "France 🇫🇷",
            currentProgram = "The World This Week",
            epgDescription = "French international news network covering global perspectives from Paris.",
            channelNumber = 404
        )
    )
}
