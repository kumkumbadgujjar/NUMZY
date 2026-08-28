package com.example.numzy.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Composable
fun GameScreen() {

    var secretNumber by remember {
        mutableStateOf(Random.nextInt(1, 101))
    }


    var userGuess by remember {
        mutableStateOf("")
    }


    var message by remember {
        mutableStateOf("I'm thinking of a number between 1 and 100 🤫")
    }


    var attempts by remember {
        mutableStateOf(0)
    }


    var gameWon by remember {
        mutableStateOf(false)
    }

    var gameOver by remember {
        mutableStateOf(false)
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🎯 Numzy",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))



        Text(
            text = "Guess the mystery number!",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))


        Text(
            text = message,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))



        OutlinedTextField(
            value = userGuess,

            onValueChange = {
                userGuess = it
            },

            label = {
                Text("Enter your guess")
            },

            singleLine = true,

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))



        Button(
            onClick = {


                val guess = userGuess.toIntOrNull()



                if (guess == null) {

                    message = "Please enter a valid number 😊"

                }


                else if (guess !in 1..100) {

                    message = "Choose a number between 1 and 100! 🎯"

                }

                else if (gameWon || gameOver) {

                    message = "Game is over! Press PLAY AGAIN 🔄"

                }

                else {


                    attempts++



                    when {

                        guess < secretNumber -> {

                            message = "Too low! 🔼 Try a bigger number."
                        }

                        guess > secretNumber -> {

                            message = "Too high! 🔽 Try a smaller number."
                        }

                        else -> {

                            message =
                                "🎉 You got it! The number was $secretNumber."

                            gameWon = true
                        }
                    }



                    if (attempts >= 5 && !gameWon) {

                        gameOver = true

                        message =
                            "💔 Game Over! The number was $secretNumber."
                    }
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "GUESS 🎯"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))



        Text(
            text = "Attempts: $attempts / 5",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))



        if (gameWon || gameOver) {

            Button(
                onClick = {


                    secretNumber = Random.nextInt(1, 101)


                    userGuess = ""


                    attempts = 0


                    gameWon = false
                    gameOver = false

                    message =
                        "I'm thinking of a new number 🤫"
                }
            ) {

                Text(
                    text = "PLAY AGAIN 🔄"
                )
            }
        }
    }
}