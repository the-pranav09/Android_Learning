package com.practice.Practiceapp.jetpack_compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


//State define current situation of the app.
//ex:- when you click on counter "+" then increase the number.
//State use to change the current state(situation) and also automatically render on the screen.
//when state change in jetpack compose then ui automatically render.

@Preview(showBackground = true)
@Composable

fun ChangeState(){

    var count by remember { mutableStateOf(0)} //"remember" hold and remember the value & "mutableStateOf" help to change the value.

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Tap Count :- $count", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Red)

        Button(onClick = {

            count++

        }) {
            Text(text = "Tap Faster", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White,)

        }
    }
}