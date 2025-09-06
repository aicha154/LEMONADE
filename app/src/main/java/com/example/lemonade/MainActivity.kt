package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonadeApp()
            }
        }
    }
}

@Composable
fun LemonPhase(
    text: String,
    image: Int,
    contentDescription: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onClick,
            shape = RoundedCornerShape(40.dp),
            modifier = Modifier.padding(10.dp),
            contentPadding = PaddingValues(0.dp)
        ) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF90EE90))
                    .padding(30.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(image),
                    contentDescription = contentDescription,
                    modifier = Modifier.size(200.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = text,
            fontSize = 25.sp,
            textAlign = TextAlign.Center
        )
    }
}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun LemonadeApp() {
    var activeStep by remember { mutableIntStateOf(1) }
    var pressCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFFF99))
                .padding(30.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.app_name),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            when (activeStep) {
                1 -> LemonPhase(
                    text = stringResource(R.string.description1),
                    image = R.drawable.lemon_tree,
                    contentDescription = stringResource(R.string.lemon_tree),
                    onClick = {
                        activeStep = 2
                        pressCount = (2..4).random()
                    }
                )

                2 -> LemonPhase(
                    text = stringResource(R.string.description2),
                    image = R.drawable.lemon_squeeze,
                    contentDescription = stringResource(R.string.lemon),
                    onClick = {
                        pressCount--
                        if (pressCount == 0) activeStep = 3
                    }
                )

                3 -> LemonPhase(
                    text = stringResource(R.string.description3),
                    image = R.drawable.lemon_drink,
                    contentDescription = stringResource(R.string.glass_lemon),
                    onClick = { activeStep = 4 }
                )

                4 -> LemonPhase(
                    text = stringResource(R.string.description4),
                    image = R.drawable.lemon_restart,
                    contentDescription = stringResource(R.string.empty_glass),
                    onClick = { activeStep = 1 }
                )
            }
        }
    }
}
