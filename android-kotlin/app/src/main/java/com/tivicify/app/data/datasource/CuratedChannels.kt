package com.tivicify.app.data.datasource

import com.tivicify.app.data.model.ChannelItem

object CuratedChannels {
    val channels: List<ChannelItem> = listOf(
        // --- NIGERIAN & AFRICAN VERIFIED LIVE TV ---
        ChannelItem(
            id = "ch-ng-silverbird",
            name = "Silverbird News 24 (1080p)",
            logoUrl = "https://i.imgur.com/ssEAjq5.jpeg",
            streamUrl = "https://tc1-atunwadigital.streamguys1.com/silverbird/silverbirdtv/playlist.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "Silverbird Live Bulletin & Business Today",
            epgDescription = "Premier Nigerian 24-hour national and African international news & entertainment network.",
            channelNumber = 101
        ),
        ChannelItem(
            id = "ch-ng-news-central",
            name = "News Central HD",
            logoUrl = "https://i.imgur.com/1oSxhmp.png",
            streamUrl = "https://wf.newscentral.ng:8443/hls/stream.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "News Central Live & African Perspectives",
            epgDescription = "24/7 pan-African news network broadcasting live from Lagos with breaking Nigerian and continental headlines.",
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
            id = "ch-ng-wazobia-ph",
            name = "Wazobia Max Port Harcourt",
            logoUrl = "https://i.imgur.com/sEnLR0B.jpeg",
            streamUrl = "https://wazobia.live:8333/channel/wmaxph.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "South-South Vibes & Local Drama",
            epgDescription = "Live broadcast from Port Harcourt featuring Niger Delta culture, comedy, music, and talk shows.",
            channelNumber = 107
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
            channelNumber = 108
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
            channelNumber = 109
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
            channelNumber = 110
        ),
        ChannelItem(
            id = "ch-ng-teleregency",
            name = "Tele Regency TV Nigeria",
            logoUrl = "https://teleregency.tv/logo-white.png",
            streamUrl = "https://streams.playtv.com.ng/Tele-Regency_TRTV/index.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "National Headlines & African Horizons",
            epgDescription = "Comprehensive Nigerian news, business developments, and public affairs.",
            channelNumber = 111
        ),
        ChannelItem(
            id = "ch-ng-fortis-tv",
            name = "Fortis TV Nigeria",
            logoUrl = "https://i.imgur.com/HoO9Urd.jpg",
            streamUrl = "https://stream.fortistv.com/hls/fortis-news/index.m3u8",
            category = "News",
            country = "Nigeria 🇳🇬",
            currentProgram = "African Current Affairs & Documentaries",
            epgDescription = "Independent Nigerian television broadcaster bringing contemporary news and cultural perspectives.",
            channelNumber = 112
        ),
        ChannelItem(
            id = "ch-ng-rapid-tv",
            name = "Rapid TV Nigeria",
            logoUrl = "https://i.imgur.com/FkMNcj1.jpeg",
            streamUrl = "https://stream-hls.castr-cdn.com/6a05a899db0ebd344a759542/live_9655bc604f8211f19e748901a3f596d0/index.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "Rapid Afternoon Mix & Music Showcase",
            epgDescription = "Fast-paced Nigerian music, talk shows, and metropolitan entertainment.",
            channelNumber = 113
        ),
        ChannelItem(
            id = "ch-ng-nigbati",
            name = "Nigbati TV (Yoruba)",
            logoUrl = "https://images.unsplash.com/photo-1579783900882-c0d3dad7b119?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_023/Stream/playlist.m3u8",
            category = "Culture",
            country = "Nigeria 🇳🇬",
            currentProgram = "Yoruba Cinema & Cultural Heritage",
            epgDescription = "Indigenous Yoruba culture, folklore, language promotion, and traditional arts.",
            channelNumber = 114
        ),
        ChannelItem(
            id = "ch-ng-qausain",
            name = "Qausain TV (Hausa)",
            logoUrl = "https://i.ibb.co/N70QyQ7/Qausain-TV-logo.png",
            streamUrl = "https://acasmedia3.acangroup.org/qausaintv/qausaintv_output/playlist.m3u8",
            category = "Culture",
            country = "Nigeria 🇳🇬",
            currentProgram = "Labaran Duniya & Kannywood Cinema",
            epgDescription = "Hausa language broadcasting covering Northern Nigeria, Niger, and West Africa.",
            channelNumber = 115
        ),
        ChannelItem(
            id = "ch-ng-bcs-starcross",
            name = "BCS StarCross TV Nigeria",
            logoUrl = "https://images.unsplash.com/photo-1585829365295-ab7cd400c167?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_001/Stream/playlist.m3u8",
            category = "Culture",
            country = "Nigeria 🇳🇬",
            currentProgram = "Cross River & Pan-African Broadcast",
            epgDescription = "Nigerian satellite television broadcasting community news, culture, and spiritual programs.",
            channelNumber = 116
        ),
        ChannelItem(
            id = "ch-ng-don-de-dieu",
            name = "Don de Dieu TV (1080p)",
            logoUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://live.aloreisdigilab.com/master.m3u8",
            category = "Entertainment",
            country = "Nigeria 🇳🇬",
            currentProgram = "West African Lifestyle & Music",
            epgDescription = "High-definition West African lifestyle, music, and community television.",
            channelNumber = 117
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
            channelNumber = 118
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
            channelNumber = 119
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
            channelNumber = 120
        ),
        ChannelItem(
            id = "ch-ng-acnn",
            name = "ACNN TV Nigeria",
            logoUrl = "https://i.imgur.com/91JLpxr.png",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_014/Stream/playlist.m3u8",
            category = "Religious",
            country = "Nigeria 🇳🇬",
            currentProgram = "Anglican Worldwide Service & Choral Praise",
            epgDescription = "Anglican Cable Network Nigeria broadcasting spiritual guidance, faith, and uplifting music.",
            channelNumber = 121
        ),
        ChannelItem(
            id = "ch-ng-coza-tv",
            name = "COZA TV Abuja",
            logoUrl = "https://images.unsplash.com/photo-1514539079130-25950c84af65?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_019/Stream/playlist.m3u8",
            category = "Religious",
            country = "Nigeria 🇳🇬",
            currentProgram = "Abuja Live Worship & Word",
            epgDescription = "24/7 faith, worship, and inspirational broadcasts from Abuja, Nigeria.",
            channelNumber = 122
        ),
        ChannelItem(
            id = "ch-ng-salvation-tv",
            name = "Salvation TV Nigeria",
            logoUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://viewmedia7219.bozztv.com/wmedia/viewmedia100/web_017/Stream/playlist.m3u8",
            category = "Religious",
            country = "Nigeria 🇳🇬",
            currentProgram = "Gospel & Family Inspirations",
            epgDescription = "Nigerian gospel television featuring sermons, choral music, and family programs.",
            channelNumber = 123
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
            channelNumber = 124
        ),
        ChannelItem(
            id = "ch-as3-sports",
            name = "AS3 Sport TV (1080p)",
            logoUrl = "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?auto=format&fit=crop&w=128&q=80",
            streamUrl = "https://streamtv.as3sport.online:3394/hybrid/play.m3u8",
            category = "Sports",
            country = "Sports ⚽",
            currentProgram = "Live Football, Athletics & Sports Highlights",
            epgDescription = "24/7 HD sports broadcasting covering football, combat sports, and athletic events.",
            channelNumber = 125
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
