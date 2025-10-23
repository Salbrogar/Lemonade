package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                LemonadeApp()
            }
        }
    }
}

@Composable
fun LemonadeApp() {

    var step by remember { mutableStateOf(1) }

    var squeezeCount by remember { mutableStateOf(0) }

    var currentSqueeze by remember { mutableStateOf(0) }

    val textTitle = "Lemonade"

    val (imageRes, textLabel) = when (step) {
        1 -> Pair(
            R.drawable.lemon_tree, stringResource(id = R.string.lemon_tree_content_description)
        )

        2 -> Pair(
            R.drawable.lemon_squeeze, stringResource(id = R.string.lemon_content_description)
        )

        3 -> Pair(
            R.drawable.lemon_drink, stringResource(id = R.string.lemonade_content_description)
        )

        else -> Pair(
            R.drawable.lemon_restart, stringResource(id = R.string.gass_content_description)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(color = Color(0xFFFFF176)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = textTitle,
                fontSize = 24.sp,
                color = Color.Black,
                style = MaterialTheme.typography.titleLarge
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .height(230.dp)
                    .width(235.dp)
                    .clickable
                    {
                        when (step) {
                            1 -> {
                                step = 2
                                squeezeCount = Random.nextInt(2, 5)
                                currentSqueeze = 0
                            }

                            2 -> {
                                currentSqueeze++
                                if (currentSqueeze >= squeezeCount) {
                                    step = 3
                                }
                            }

                            3 -> step = 4
                            4 -> step = 1
                        }
                    }
                    .clip(RoundedCornerShape(56.dp))
                    .background(color = Color(0xC3B7F5D3))
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = textLabel,
                fontSize = 20.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadeAppPreview() {
    LemonadeApp()

}