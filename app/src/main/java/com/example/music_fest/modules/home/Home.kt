package com.example.music_fest.modules.home

import androidx.compose.runtime.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.music_fest.modules.client.ApiClient
import com.example.music_fest.modules.ui.ListMusic
import com.example.music_fest.modules.ui.actions.Music
import com.example.music_fest.ui.theme.White


@Composable
fun Home(modifier: Modifier) {

    var music by remember { mutableStateOf<List<Music>>(emptyList()) }

    LaunchedEffect(Unit) {
        try {
            val response = ApiClient.apiService.searchMusic("bbno$")
            music = response.data.items
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }



    Column {

        Box(
            modifier = modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
                .padding(top = 0.dp)

        )
        {
            TitleAndImage(Modifier)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(top = 10.dp)
        ) {
            ListMusic(music)
        }
    }
}

@Composable
fun TitleAndImage(modifier: Modifier) {

    val shape = RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp)

    Box(
        modifier = modifier
            .fillMaxSize()
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.8f)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = shape
                )
                .shadow(
                    elevation = 2.dp,
                    shape,
                    clip = false
                )
        ) {
            Text(
                text = "Hola, bienvenido.",
                fontSize = 30.sp,
                fontWeight = FontWeight.SemiBold,
                color = White,
                modifier = Modifier.padding(16.dp, vertical = 20.dp)
            )
        }

        AsyncImage(
            model = "https://res.cloudinary.com/dqjicshv9/image/upload/v1763793914/music-fest/1900x1900-000000-80-0-0_riggxv.jpg",
            contentDescription = "playlist",
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(16.dp)), // si quieres redondear la imagen
            contentScale = ContentScale.Crop
        )
    }
}
