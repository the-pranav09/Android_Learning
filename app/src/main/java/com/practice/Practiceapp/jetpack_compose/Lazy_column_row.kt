package com.practice.Practiceapp.jetpack_compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Lazy column use when we need vertically scrolling.
// Lazy row use when we need horizontal scrolling.
// we use lazy column and row for smooth experience and less load on app.
// lazy column_row vahi data show karta hai jitna need hai instead of loading all data at a time.
// lazy column_row handle the dynamic data also.


data class ContactList(
    val name: String,
    val num: String
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ScrollTest() {


    val contact = remember { listOf(
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),
        ContactList(
            name = "Rohit Sharma",
            num = "4545454545"
        ),


    ) }

// Lazy Column.
//    LazyColumn(modifier = Modifier.fillMaxSize()) {
//
//        items(contact){ContactList ->
//
//            Card(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
//                Column (modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 12.dp, bottom = 12.dp)) {
//                    Text(text = ContactList.name,
//                        color = Color.Red,
//                        fontSize = 22.sp,
//                        fontWeight = FontWeight.Bold,
//                        fontFamily = FontFamily.Monospace
//                    )
//                    Text(text = ContactList.num,
//                        fontSize = 20.sp,
//                        fontWeight = FontWeight.Bold,
//                        fontFamily = FontFamily.Monospace
//                    )
//                }
//            }
//        }
//    }


// Lazy Row.
    LazyRow(modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center) {

        items(contact){ContactList ->

            Card(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                Row (modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 12.dp, bottom = 12.dp)) {
                    Text(text = ContactList.name,
                        color = Color.Red,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(text = ContactList.num,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }


}
