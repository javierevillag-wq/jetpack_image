package com.javi.jetpack_image

import android.R.attr.text
import android.annotation.SuppressLint
import androidx.compose.ui.graphics.Color
import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat
import com.javi.jetpack_image.ui.theme.Jetpack_imageTheme
import kotlin.uuid.Uuid.Companion.random

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            imagen()
            imagenInteractiva()

        }
    }
    @SuppressLint("RememberReturnType")
    @Composable
    fun imagen(){
        val colorSaver = Saver<Color, Int>(
            save = {it.toArgb()},
            restore = {Color(it)}
        )
        val offsetSaver = listSaver<Offset, Float>(
            save = {listOf(it.x, it.y)},
            restore = {Offset(it[0], it[1])}
        )

        var colorFondo by rememberSaveable(stateSaver = colorSaver) {mutableStateOf(Color.White) }
        var posicionTexto by rememberSaveable(stateSaver = offsetSaver) {mutableStateOf(Offset(0f, 0f)) }

            //var colorFondo by remember { mutableStateOf(Color.White)}
        //var posicionTexto by remember { mutableStateOf(Offset(0f, 0f))}
        var anchoPantalla by remember { mutableStateOf(0f)}
        var altoPantalla by remember { mutableStateOf(0f)}
        var anchoTexto by remember { mutableStateOf(0f)}
        var altoTexto by remember { mutableStateOf(0f)}


        Box( modifier = Modifier.fillMaxSize().padding(0.dp).background(colorFondo)
            .onGloballyPositioned{coordinates ->
                anchoPantalla = coordinates.size.width.toFloat()
                altoPantalla = coordinates.size.height.toFloat()

                if (posicionTexto == Offset(0f, 0f) && anchoTexto > 0f){
                    posicionTexto = Offset((anchoPantalla - anchoTexto) / 2, (altoPantalla - altoTexto) / 2)
                }
            }
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    posicionTexto = Offset(
                        posicionTexto.x + dragAmount.x,
                        posicionTexto.y + dragAmount.y
                    )
                }
            }
        ){
            Button(
                onClick = {colorFondo = colorAleatorio() },
                modifier = Modifier.align(Alignment.TopEnd).padding(top = 45.dp)
            ) {
                Text(text = "Cambiar color fondo",
                    color = Color.White)
            }
            /*androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.foto),
                contentDescription = "imagen",
                modifier = Modifier.fillMaxSize()
            )*/
            Text(
                text = "texto sobre imagen",
                modifier = Modifier
                    .offset { IntOffset(posicionTexto.x.toInt(), posicionTexto.y.toInt()) }
                    .onGloballyPositioned { coordinates ->
                        anchoTexto = coordinates.size.width.toFloat()
                        altoTexto = coordinates.size.height.toFloat()
                        if (posicionTexto == Offset(0f, 0f)) {
                            posicionTexto = Offset((anchoPantalla - anchoTexto) / 2, (altoPantalla - altoTexto) / 2)
                        }
                    },
                color = Color.Magenta,
                fontSize = 30.sp,
                fontFamily = FontFamily.Cursive,
                fontStyle = FontStyle.Italic
            )

        }

    }
    fun colorAleatorio(): Color{
        val random = java.util.Random()
        val red = random.nextFloat()
        val green = random.nextFloat()
        val blue = random.nextFloat()
        return Color(red, green, blue)
    }
    @Composable
    fun imagenInteractiva(){
        //creamos variable para la escala de la imagen
        var escala by remember {mutableStateOf(1f)}
        var posicion by remember {mutableStateOf(Offset.Zero)}
        var rotacion by remember {mutableStateOf(0f)}
        Box(modifier = Modifier.fillMaxSize().pointerInput(Unit){
            detectTransformGestures { _, pan, zoom, rotationAngulo ->
                escala *= zoom //aplicar zoom
                posicion += pan //aplicar desplazamiento
                rotacion += rotationAngulo //aplicar rotación

            }
        }
            , contentAlignment = Alignment.Center){
            androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.foto),
                contentDescription = "imagen",
                modifier = Modifier.graphicsLayer(
                    scaleX = escala.coerceIn(0.5f,5f),
                    scaleY = escala.coerceIn(0.5f,5f),
                    translationX = posicion.x,
                    translationY = posicion.y,
                    rotationZ = rotacion

                ))
        }

    }
    @Preview
    @Composable
    fun GreetingPreview() {
        imagen()
        imagenInteractiva()

    }
}
