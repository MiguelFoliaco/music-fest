package com.example.music_fest.modules.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import com.example.music_fest.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.music_fest.modules.ui.actions.Music
import com.example.music_fest.ui.theme.White20
import com.example.music_fest.ui.theme.White50

@Composable
fun ListMusic(musics: List<Music>) {
    Column {
        Text(
            text = "Sugerencias",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(start = 30.dp, bottom = 10.dp)

        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(White20)
                .padding(bottom = 5.dp)
        ) {}
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(horizontal = 16.dp)
        ) {
            items(musics.size) { index ->
                ListItemMusic(musics[index])

            }
        }
    }
}

@Composable
fun ListItemMusic(music: Music) {

    val artist = music.artists.joinToString { artist -> artist.name }
    fun onClick() {
        println("Hola mundo $music")
    }

    Row(
        modifier = Modifier
            .clickable { onClick() }
            .padding(all = 16.dp)
            .fillMaxWidth()
    ) {
        AsyncImage(
            model = music.thumbnail.contents[0].url,
            contentDescription = "playlist-item-$music.id",
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(16.dp)), // si quieres redondear la imagen
            contentScale = ContentScale.Crop,
            fallback = painterResource(id = R.drawable.default_image)

        )

        Column(
            modifier = Modifier
                .padding(start = 10.dp)
                .align(Alignment.CenterVertically)

        ) {
            Text(
                text = music.title,
                fontSize = 19.sp,
                color = White50
            )

            Text(
                text = artist,
                fontSize = 15.sp,
                color = White20
            )

        }

        Spacer(modifier = Modifier.weight(1f))
        //al final de todo

        Column(
            modifier = Modifier
                .padding(start = 10.dp)
                .align(Alignment.CenterVertically)
        ) {

            Text(
                text = "03:00",
                fontSize = 15.sp,
                color = White50
            )

        }

    }
}