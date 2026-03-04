package com.example.startwithcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val fontFamily = FontFamily(
            Font(R.font.play_pentans_thai_regular, FontWeight.Normal),
            Font(R.font.play_pentans_thai_megium, FontWeight.Medium),
            Font(R.font.play_pentans_thai_semibold, FontWeight.SemiBold),
            Font(R.font.play_pentans_thai_bold, FontWeight.Bold),
            Font(R.font.play_pentans_thai_thin, FontWeight.Thin),

        )
        setContent {
            Box(modifier = Modifier.fillMaxSize()
                .background(Color(0xFF101010))){
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = Color.Cyan,
                                fontSize = 63.sp
                        )
                    ){
                            append("K")
                        }
                        append("etpack ")
                        withStyle(
                            style = SpanStyle(
                                color = Color.Cyan,
                                fontSize = 63.sp
                            )
                        ){
                            append("S")
                        }
                        append("ompose ")
                    },
                    color= Color.White,
                    fontSize = 30.sp,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center,
                    textDecoration = TextDecoration.Underline

                )
            }

        }
    }
}