package com.aulasandroid.composelayouts

import android.R.attr.name
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.LayoutScopeMarker
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.ModifierLocalReadScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aulasandroid.composelayouts.ui.theme.ComposeLayoutsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContent {
            ComposeLayoutsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
    LayoutScreen(
        modifire = Modifier
            .padding(innerPadding)
    )
                    }
                }
            }
        }
    }


@Composable
fun LayoutScreen(modifire: Modifier = Modifier) {
    Column(
        modifire
            .background(Color.Red)
            .fillMaxWidth()
            .height(400.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Texto 1")
        Text("Texto 2")
        Text("Texto 3")
        Row(
            modifier = Modifier.background(Color.Cyan)
        ) {
            Text("Texto 4")
            Text("Texto 5")
            Text("Texto 6")
        }

        Column(
            modifier = Modifier.background(Color.Green)
        ) {
            Text("texto 7")
            Text("texto 8")
            Text("texto 9")
        }
    }

}
@Preview(showSystemUi = true, showBackground = true)
@Composable
private  fun LayoutScreenPreview(){
    LayoutScreen()
}