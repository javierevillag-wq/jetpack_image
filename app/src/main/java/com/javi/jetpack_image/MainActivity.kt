package com.javi.jetpack_image

import android.graphics.Color
import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import com.javi.jetpack_image.ui.theme.Jetpack_imageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            imagen()
        }
    }
    @Composable
    fun imagen(){
        Box( modifier = Modifier.fillMaxSize().padding(0.dp)){
            androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.foto),
                contentDescription = "imagen",
                modifier = Modifier.fillMaxSize()
            )
            Text(text = "texto sobre imagen", modifier = Modifier.align(Alignment.Center),
                color = androidx.compose.ui.graphics.Color.Magenta,
                fontSize = 30.sp,
                fontFamily = FontFamily.Cursive,
                fontStyle = FontStyle.Italic)
        }
    }
    @Preview
    @Composable
    fun GreetingPreview() {
        imagen()
    }
}
