package com.example.weplay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Green
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.Color.Companion.Yellow
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.weplay.ui.theme.WePlayTheme
import kotlinx.coroutines.delay
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WePlayTheme {
                LudoGame()
            }
        }
    }
}

@Composable
fun LudoGame() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(7.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        /*Text(text = "Ludo Game", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))*/

        // Ludo Board
        //LudoBoard()
        LudoBoardd()

    }
}

@Composable
fun LudoBoardd() {
    var diceValue by remember { mutableStateOf(1) }
    var tokenPosition by remember { mutableStateOf(0) }
    var tokenCount by remember { mutableStateOf(1) }
    var columnColor by remember { mutableStateOf(Color.Red) }

    var isRedActive by remember { mutableStateOf(false) }
    var isYellowActive by remember { mutableStateOf(false) }
    var isBlueActive by remember { mutableStateOf(true) }
    var isGreenActive by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val crimsonRed = Color(ContextCompat.getColor(context, R.color.crimson_red))
    val red = Color(ContextCompat.getColor(context, R.color.red))
    val yellow = Color(ContextCompat.getColor(context, R.color.yellow))
    val maizeYellow = Color(ContextCompat.getColor(context, R.color.maize_yellow))
    val forestGreen = Color(ContextCompat.getColor(context, R.color.forest_green))
    val islamicGreen = Color(ContextCompat.getColor(context, R.color.islamic_green))
    val royalBlue = Color(ContextCompat.getColor(context, R.color.royal_blue))
    val crayolaBlue = Color(ContextCompat.getColor(context, R.color.crayola_blue))

    // This effect will toggle between two colors at random intervals
    LaunchedEffect(Unit) {
        while (true) {

            if (isRedActive){
                columnColor = if (columnColor == crimsonRed) red else crimsonRed
            } else if (isYellowActive){
                columnColor = if (columnColor == yellow) maizeYellow else yellow
            } else if (isBlueActive){
                columnColor = if (columnColor == royalBlue) crayolaBlue else royalBlue
            } else if (isGreenActive){
                columnColor = if (columnColor == forestGreen) islamicGreen else forestGreen
            }
            delay(500) // Wait for 500 milliseconds before switching color
        }
    }



    val configuration = LocalConfiguration.current

    val sHeight = configuration.screenHeightDp.dp
    val sWidth = configuration.screenWidthDp.dp

    val sizeMain = if (sHeight>sWidth)
        sWidth - 7.dp
    else
        sHeight - 7.dp

    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center) {
        Row(modifier = Modifier.height(sizeMain/2)) {
            Column(
                Modifier
                    .fillMaxHeight()
                    .weight(1f),
                Arrangement.Center,
                Alignment.CenterHorizontally
            ) {

            }
        }
        Row(modifier = Modifier.height(sizeMain)) {
            Column(modifier = Modifier
                .fillMaxSize()
                .weight(4f)) {
                Row(
                    Modifier
                        .fillMaxHeight()
                        .weight(2f),
                    Arrangement.Center,
                ){
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .weight(2f, true)
                            .background(let { if (isRedActive) columnColor else crimsonRed }),
                        Arrangement.Center,
                    ){
                        Column(
                            Modifier
                                .fillMaxSize()
                                .padding(25.dp)
                                .background(White),
                            Arrangement.Center,
                            Alignment.CenterHorizontally
                        ){
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isRedActive) columnColor else crimsonRed }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                        painter = painterResource(id = R.drawable.icons_red_pawn_96),
                                        contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isRedActive) columnColor else crimsonRed }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_red_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isRedActive) columnColor else crimsonRed }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_red_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isRedActive) columnColor else crimsonRed }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_red_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .weight(1f, true)
                            .background(White),
                        Arrangement.Center,
                    ){
                        //Text(text = "Player 2", color = Color.Black)
                    }
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .weight(2f, true)
                            .background(let { if (isYellowActive) columnColor else yellow }),
                        Arrangement.Center,
                    ) {
                        Column(
                            Modifier
                                .fillMaxSize()
                                .padding(25.dp)
                                .background(White),
                            Arrangement.Center,
                            Alignment.CenterHorizontally
                        ){
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isYellowActive) columnColor else yellow }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_yellow_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isYellowActive) columnColor else yellow }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_yellow_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isYellowActive) columnColor else yellow }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_yellow_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isYellowActive) columnColor else yellow }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_yellow_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Column(
                    Modifier
                        .fillMaxWidth()
                        .weight(1f, true)
                        .background(White),
                    Arrangement.Center,
                ){
                    //Text(text = "Player 2", color = Color.Black)
                }
                Row(
                    Modifier
                        .fillMaxHeight()
                        .weight(2f),
                    Arrangement.Center,
                ){
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .weight(2f, true)
                            .background(let { if (isBlueActive) columnColor else royalBlue }),
                        Arrangement.Center,
                    ){
                        Column(
                            Modifier
                                .fillMaxSize()
                                .padding(25.dp)
                                .background(White),
                            Arrangement.Center,
                            Alignment.CenterHorizontally
                        ){
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isBlueActive) columnColor else royalBlue }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_blue_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isBlueActive) columnColor else royalBlue }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_blue_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isBlueActive) columnColor else royalBlue }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_blue_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isBlueActive) columnColor else royalBlue }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_blue_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .weight(1f, true)
                            .background(White),
                        Arrangement.Center,
                    ){
                        //Text(text = "Player 2", color = Color.Black)
                    }
                    Column(
                        Modifier
                            .fillMaxHeight()
                            .weight(2f, true)
                            .background(let { if (isGreenActive) columnColor else forestGreen }),
                        Arrangement.Center,
                    ) {
                        Column(
                            Modifier
                                .fillMaxSize()
                                .padding(25.dp)
                                .background(White),
                            Arrangement.Center,
                            Alignment.CenterHorizontally
                        ){
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isGreenActive) columnColor else forestGreen }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_green_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, top = 3.dp)
                                        .background(let { if (isGreenActive) columnColor else forestGreen }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_green_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                            Row(
                                Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                                    .padding(5.dp)) {
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isGreenActive) columnColor else forestGreen }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_green_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                                Column(
                                    Modifier
                                        .fillMaxSize()
                                        .weight(1f)
                                        .padding(start = 3.dp, end = 3.dp, bottom = 3.dp)
                                        .background(let { if (isGreenActive) columnColor else forestGreen }),
                                    Arrangement.Center,
                                    Alignment.CenterHorizontally
                                ){
                                    Box(
                                        modifier = Modifier
                                            .height(30.dp).width(30.dp) // Set the size of the circle
                                            .background(color = White, shape = CircleShape) // Set background color and shape
                                    ){
                                        Image(
                                            painter = painterResource(id = R.drawable.icons_green_pawn_96),
                                            contentDescription = "Icon"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Row(modifier = Modifier.height(sizeMain/2)) {
            Column(
                Modifier
                    .fillMaxHeight()
                    .weight(1f),
                Arrangement.Center,
                Alignment.CenterHorizontally
            ) {

                // Dice Roll Button
                Button(onClick = { diceValue = Random.nextInt(1, 7) }) {
                    Text(text = "Roll Dice")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "Dice: $diceValue", fontSize = 20.sp)

                Spacer(modifier = Modifier.height(16.dp))

                // Move Token
                Button(onClick = {
                    tokenCount = tokenPosition + diceValue
                    if (tokenCount<=58){
                        tokenPosition += diceValue
                    }
                    if (isBlueActive){
                        columnColor = red
                        isRedActive = isBlueActive
                        isBlueActive = isGreenActive
                    }else if (isRedActive){
                        columnColor = yellow
                        isYellowActive = isRedActive
                        isRedActive = isBlueActive
                    }else if (isYellowActive){
                        columnColor = forestGreen
                        isGreenActive = isYellowActive
                        isYellowActive = isRedActive
                    }else if (isGreenActive){
                        columnColor = royalBlue
                        isBlueActive = isGreenActive
                        isGreenActive = isYellowActive
                    }

                }) {
                    Text(text = "Move Token")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "Token Position: $tokenPosition", fontSize = 20.sp)
            }
        }
    }


    /*Row(modifier = Modifier.height(50.dp)) {
        Column(
            Modifier.fillMaxHeight().weight(1f).background(Red),
            Arrangement.Center,
        ){
            Text(text = "Player 1", color = Color.White)
        }
        Column(
            Modifier.fillMaxHeight().weight(2f).background(Yellow)
        ) {
            Text(text = "Player 2")
        }
    }*/

}

@Composable
fun LudoBoard() {
    Box(
        modifier = Modifier
            .height(300.dp)
            .width(300.dp)
            .background(Color.Gray),
        contentAlignment = Alignment.Center
    ) {
        // Drawing the base Ludo board
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(color = Color.Red, size = Size(100f, 100f))
            drawRect(color = Color.Green, size = Size(100f, 100f), topLeft = Offset(200f, 0f))
            drawRect(color = Color.Yellow, size = Size(100f, 100f), topLeft = Offset(0f, 200f))
            drawRect(color = Color.Blue, size = Size(100f, 100f), topLeft = Offset(200f, 200f))

            // Middle part of the board
            drawRoundRect(
                color = Color.White,
                size = Size(100f, 100f),
                topLeft = Offset(100f, 100f),
                cornerRadius = CornerRadius(16f, 16f),
                style = Stroke(width = 5f)
            )
        }

        // Placeholder for tokens (for now static)
        Box(
            modifier = Modifier
                .height(20.dp)
                .width(20.dp)
                .background(Color.Red, shape = CircleShape)
                .align(Alignment.TopStart)
        )

        Box(
            modifier = Modifier
                .height(20.dp)
                .width(20.dp)
                .background(Color.Green, shape = CircleShape)
                .align(Alignment.TopEnd)
        )

        Box(
            modifier = Modifier
                .height(20.dp)
                .width(20.dp)
                .background(Color.Yellow, shape = CircleShape)
                .align(Alignment.BottomStart)
        )

        Box(
            modifier = Modifier
                .height(20.dp)
                .width(20.dp)
                .background(Color.Blue, shape = CircleShape)
                .align(Alignment.BottomEnd)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLudoGame() {
    LudoGame()
}