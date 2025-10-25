package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()

        }
    }
}





@Composable
fun MainScreen() {
    var numeroStringUno by remember {mutableStateOf("")}
    var numeroStringDos by remember {mutableStateOf("")}
    var numeroAction by remember {mutableStateOf("")}
    var numeroUnoInt = numeroStringUno.toIntOrNull() ?: 0
    var numeroDosInt = numeroStringDos.toIntOrNull() ?: 0
    var finaleAnswerInt by remember {mutableStateOf(0)}

    var equation: Int = 0


    fun numberAdd (number: String) {
        if (numeroAction == "") {
        numeroStringUno = numeroStringUno + number}
        else numeroStringDos = numeroStringDos + number

    }



    fun actionAdd (action: String) {
        if (numeroStringUno != "" && numeroAction == "") {numeroAction = numeroAction + action}
        else null

    }

    fun finale() {

        if (numeroDosInt != 0) {
            when (numeroAction) {
                "x" -> finaleAnswerInt = numeroUnoInt * numeroDosInt
                "-" -> finaleAnswerInt = numeroUnoInt - numeroDosInt
                "+" -> finaleAnswerInt = numeroUnoInt + numeroDosInt
                "/" -> finaleAnswerInt = numeroUnoInt / numeroDosInt
            }
        }
        if (finaleAnswerInt != 0) {
            numeroStringUno = "" ; numeroStringDos = "" ; numeroAction = ""

        }

        }







    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(horizontal = 50.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
           Text(text = numeroStringUno, color = Color.White, style = MaterialTheme.typography.displayLarge)
            Text(text = numeroAction, color = Color.White, style = MaterialTheme.typography.displayLarge)
            Text(text = numeroStringDos, color = Color.White, style = MaterialTheme.typography.displayLarge)

            if (finaleAnswerInt != 0) {
            Text(text = finaleAnswerInt.toString(), color = Color.White, style = MaterialTheme.typography.displayLarge)}
        }

        Spacer(Modifier.height(70.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            CircleButton("C", {numeroStringUno = ""; numeroAction = ""; numeroStringDos = "" ; finaleAnswerInt = 0}, Color.Blue)
            CircleButton("()", {})
            CircleButton("%", {})
            CircleButton("/", {actionAdd("/")}, Color.LightGray, Color.Black)
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            CircleButton("7", {numberAdd("7")})
            CircleButton("8", {numberAdd("8")})
            CircleButton("9", {numberAdd("9")})
            CircleButton("x", {actionAdd("x")}, Color.LightGray, Color.Black)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            CircleButton("4", {numberAdd("4")})
            CircleButton("5", {numberAdd("5")})
            CircleButton("6", {numberAdd("6")})
            CircleButton("-", {actionAdd("-")}, Color.LightGray, Color.Black)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            CircleButton("1", {numberAdd("1")})
            CircleButton("2", {numberAdd("2")})
            CircleButton("3", {numberAdd("3")})
            CircleButton("+", {actionAdd("+")}, Color.LightGray, Color.Black)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            CircleButton("+/-", {})
            CircleButton("0", {})
            CircleButton(".", {})
            CircleButton("=", {finale()}, Color.Blue, Color.White)
        }

    }

}


@Composable
fun CircleButton(text: String, clickAction: () -> Unit, color: Color = Color.DarkGray, textColor: Color = Color.White) {
    Surface(
        shape = CircleShape,
        modifier = Modifier
            .size(72.dp)
            .clickable(onClick = clickAction)
            .padding(2.dp),
        color = color



    ) {
        Box (
            contentAlignment = Alignment.Center

        ) {
        Text(text = text,
            style = MaterialTheme.typography.titleLarge,
            color = textColor






        )

    }
}}






@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MainScreen()

}