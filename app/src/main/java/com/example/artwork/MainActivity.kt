package com.example.artwork

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artwork.ui.theme.ArtWorkTheme
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.artwork.ArtWork

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            ArtWorkTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    ArtWorkLayout()
                }
            }
        }
    }
}

@Composable
fun ArtWorkLayout(modifier: Modifier = Modifier) {
    // Estado para el índice actual del artefacto
    var currentArtworkIndex by remember { mutableStateOf(0) }
    val currentArtwork = artworksList[currentArtworkIndex]

    Column(
        modifier = modifier
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {

        val desiredAspectRatio = 3f / 4f
        // Contenedor para la imagen con marco y sombra
        Box(
            modifier = Modifier
                // 1. Sombra exterior
                .shadow(
                    elevation = 8.dp, // Elevación de la sombra
                    shape = RectangleShape, // Forma de la sombra (puede ser RoundedCornerShape si el marco es redondeado)
                    clip = false // No cortar la sombra a los límites del Box antes de aplicar el padding del marco
                )
                // 2. Fondo y padding para el "marco" blanco
                .background(Color.White) // Color del marco
                .padding(16.dp) // Grosor del marco blanco alrededor de la imagen
            // 3. (Opcional) Borde sutil para el marco blanco si lo deseas
            // .border(1.dp, Color.LightGray, RectangleShape)
        ) {
        Image(
            painter = painterResource(id = currentArtwork.imageResId),
            contentDescription = stringResource(id = currentArtwork.titleResId),
            contentScale = ContentScale.Crop,
                modifier = Modifier
                    //.fillMaxSize()
                    .aspectRatio(desiredAspectRatio)
                    .background(Color.LightGray)
                    // .clip(RectangleShape)
        )
            }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(id = currentArtwork.titleResId),
            style = MaterialTheme.typography.displaySmall,
        )

        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(stringResource(currentArtwork.artistResId))
                }
                append(" ") // Espacio entre nombre y año
                append("(")
                append(stringResource(currentArtwork.yearResId))
                append(")")
            },
            style = MaterialTheme.typography.bodyLarge
        )
        //Spacer(modifier = Modifier.height(4.dp))

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            //horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    if (currentArtworkIndex > 0) {
                        currentArtworkIndex--
                    } else {
                        currentArtworkIndex = artworksList.size - 1
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Previous")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    if (currentArtworkIndex < artworksList.size - 1) {
                        currentArtworkIndex++
                    } else {
                        currentArtworkIndex = 0
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtWorkPreview() {
    ArtWorkTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            ArtWorkLayout()
        }
    }
}

