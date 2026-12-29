package com.practice.Practiceapp

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Password
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController


//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Login(navController: NavController){

    var G_Name by remember { mutableStateOf(value = "") }
    var G_Account_ID by remember { mutableStateOf( value = "") }
    var G_Password by remember { mutableStateOf(value = "") }

    val context = LocalContext.current //show current active screen or current activity konsi chal rahi hai. taaki Android system ko pata ho ki Toast kahan dikhana hai.

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "Welcome to the zone",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.Red,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = G_Name,
            onValueChange = {
                G_Name = it
            },
            label = { Text(text = "Game Name", fontSize = 22.sp)},
            placeholder = { Text(text = "Please Enter Your Fov Game.") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(imageVector = Icons.Default.Gamepad, contentDescription = "Game Controller")
            },
            singleLine = true, // show data in single line.
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        OutlinedTextField(
            value = G_Account_ID,
            onValueChange = {
                G_Account_ID = it
            },
            label = { Text(text = "Game ID", fontSize = 22.sp)},
            placeholder = { Text(text = "Please Enter Game ID.") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(imageVector = Icons.Default.AlternateEmail, contentDescription = "Game ID")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        OutlinedTextField(
            value = G_Password,
            onValueChange = {
                G_Password = it
            },
            label = { Text(text = "Game Password", fontSize = 22.sp)},
            placeholder = { Text(text = "Please Enter Game Password.") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { // Help to add the icons.
                Icon(imageVector = Icons.Default.Lock, contentDescription = "Password")
            },
            singleLine = true,
//            maxLines = 4, //multiple line option for data.
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            visualTransformation = PasswordVisualTransformation() //for hide password.
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                if(G_Name.isNotEmpty() && G_Account_ID.isNotEmpty() && G_Password.isNotEmpty()){
                    Toast.makeText(context, "Ready to Play $G_Name", Toast.LENGTH_LONG).show() // show the  toast message.

                    navController.navigate(Routs.UiScreen(
                        name = G_Name,
                        id = G_Account_ID,
                        pass = G_Password
                    )) // Rout the next screen after clicking on button.

                }else{
                    Toast.makeText(context, "Please Fill all Fields", Toast.LENGTH_LONG).show()
                }


            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red, // Button ka background color.
                contentColor = Color.White, // Text ka color.
            )
        ) {
            Text(text = "Let's Goo..",
                fontSize = 24.sp
            )

        }
    }
}