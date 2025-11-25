package com.example.music_fest.modules.ui.actions

data class MusicResponse(
    val data: Response
)

data class Response(
    val items: List<Music>
)

data class Music(
    val title: String,
    val duration: Duration,
    val id: String,
    val artists: List<Artist>,
    val thumbnail: Thumbnail,
    val download_link: String
)

data class Duration(
    val text: String,
    val seconds: Int
)

data class Thumbnail(
    val type: String,
    val contents: List<ThumbnailContent>
)

data class ThumbnailContent(
    val url: String,
    val width: Int,
    val height: Int
)

data class Artist(
    val name: String,
    val channel_id: String,
    val endpoint: Endpoint
)

data class Endpoint(
    val type: String,
    val name: String,
    val payload: Payload,
    val metadata: Metadata,
    val command: Command
)

data class Payload(
    val browseId: String,
    val browseEndpointContextSupportedConfigs: BrowseEndpointContextSupportedConfigs
)

data class BrowseEndpointContextSupportedConfigs(
    val browseEndpointContextMusicConfig: BrowseEndpointContextMusicConfig
)

data class BrowseEndpointContextMusicConfig(
    val pageType: String
)

data class Metadata(
    val api_url: String
)

data class Command(
    val type: String
)
