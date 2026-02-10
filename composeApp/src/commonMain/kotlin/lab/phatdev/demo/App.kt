package lab.phatdev.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DiceFace(number: Int) {
    Column(
        modifier = Modifier
            .size(160.dp)
            .background(Color.White, RoundedCornerShape(24.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        for (row in 0..2) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (col in 0..2) {
                    val isVisible = isDotVisible(number, row, col)
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(
                                color = if (isVisible) Color.Black else Color.Transparent,
                                shape = CircleShape
                            )
                    )
                }
            }
        }
    }
}

fun isDotVisible(number: Int, row: Int, col: Int): Boolean {
    return when (number) {
        1 -> row == 1 && col == 1
        2 -> (row == 0 && col == 2) || (row == 2 && col == 0)
        3 -> (row == 0 && col == 2) || (row == 1 && col == 1) || (row == 2 && col == 0)
        4 -> (row == 0 || row == 2) && (col == 0 || col == 2)
        5 -> (row == 0 || row == 2) && (col == 0 || col == 2) || (row == 1 && col == 1)
        6 -> (col == 0 || col == 2)
        else -> false
    }
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var diceValue by remember { mutableStateOf(1) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF0F0F0)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Phatdev Roll Dice",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )

            Spacer(modifier = Modifier.height(40.dp))
            DiceFace(number = diceValue)
            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { diceValue = (1..6).random() },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(50.dp).width(150.dp)
            ) {
                Text("Roll", fontSize = 18.sp)
            }
        }
    }
}