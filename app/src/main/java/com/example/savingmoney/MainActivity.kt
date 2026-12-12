package com.example.savingmoney

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                SavingMoneyApp()
            }
        }
    }
}

data class Tip(
    val day: Int,
    val title: String,
    val summary: String,
    val description: String,
    val image: Int
)

@Composable
fun SavingMoneyApp() {

    val tips = listOf(

        Tip(
            1,
            "Set a Savings Goal",
            "Decide what you want to save money for",
            "Choose a clear savings goal such as buying something important or keeping money for emergencies. Decide how much you need and set a target to help you stay motivated",
            R.drawable.tip1
        ),

        Tip(
            2,
            "Track Your Spending",
            "Keep track of where your money goes",
            "Write down everything you spend during the day. This helps you understand your spending habits and identify things you can reduce or avoid",
            R.drawable.tip2
        ),

        Tip(
            3,
            "Create a Budget",
            "Plan how you will use your money",
            "Make a simple budget by dividing your money between essential needs, personal wants and savings. A budget helps you avoid spending more than you can afford",
            R.drawable.tip3
        ),

        Tip(
            4,
            "Avoid Impulse Buying",
            "Think before buying something",
            "Before purchasing an item, ask yourself whether you really need it. Give yourself time to think instead of buying immediately. This can help prevent unnecessary spending",
            R.drawable.tip4
        ),

        Tip(
            5,
            "Save Before Spending",
            "Put some money aside first",
            "Whenever you receive money, try to save a portion of it before spending on other things. Saving regularly with even small amounts, can help you build good habits",
            R.drawable.tip5
        ),

        Tip(
            6,
            "Compare Prices",
            "Look for the best value before buying",
            "Check prices at different shops or websites before making a purchase. Comparing prices can help you find a suitable option and avoid paying more than necessary",
            R.drawable.tip6
        ),

        Tip(
            7,
            "Review Your Savings",
            "Check your progress at the end of the week",
            "Look at how much you managed to save during the week. Think about what worked well and what you could improve. Set a new goal for the following week",
            R.drawable.tip7
        )
    )

    var completedDays by remember {
        mutableStateOf(setOf<Int>())
    }

    var challengeFinished by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7F1))
    ) {

        if (challengeFinished) {



            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "🎉",
                    fontSize = 65.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Congratulations!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF245C42)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "You completed all 7 days of saving money!",
                    fontSize = 18.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Keep building good saving habits and continue working towards your financial goals!",
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {
                        completedDays = emptySet()
                        challengeFinished = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF245C42)
                    )
                ) {
                    Text(
                        text = "Start Again",
                        color = Color.White
                    )
                }
            }

        } else {



            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF245C42))
                    .padding(20.dp)
            ) {

                Text(
                    text = "7 Days of Saving Money",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Small steps today, better savings tomorrow!",
                    fontSize = 15.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Your progress: ${completedDays.size}/7 days completed",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFFE8A3)
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                items(tips) { tip ->

                    TipCard(
                        tip = tip,
                        isCompleted = completedDays.contains(tip.day),

                        onComplete = {

                            completedDays =
                                if (completedDays.contains(tip.day)) {
                                    completedDays - tip.day
                                } else {
                                    completedDays + tip.day
                                }

                            if (completedDays.size == 7) {
                                challengeFinished = true
                            }
                        }
                    )
                }

                item {
                    Text(
                        text = "Keep saving and stay consistent!",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF245C42)
                    )
                }
            }
        }
    }
}

@Composable
fun TipCard(
    tip: Tip,
    isCompleted: Boolean,
    onComplete: () -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    val cardColor by animateColorAsState(
        targetValue = if (isCompleted) {
            Color(0xFFDCEFE1)
        } else {
            Color.White
        },
        label = "card colour"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "DAY ${tip.day}",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF39845D)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = tip.title,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF245C42)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(id = tip.image),
                contentDescription = tip.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = tip.summary,
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            AnimatedVisibility(
                visible = expanded
            ) {

                Text(
                    text = tip.description,
                    modifier = Modifier.padding(top = 12.dp),
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    lineHeight = 21.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Button(
                    onClick = {
                        expanded = !expanded
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF39845D)
                    )
                ) {
                    Text(
                        text = if (expanded) {
                            "Show Less"
                        } else {
                            "Read More"
                        }
                    )
                }

                Button(
                    onClick = onComplete,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCompleted) {
                            Color(0xFF777777)
                        } else {
                            Color(0xFF245C42)
                        }
                    )
                ) {
                    Text(
                        text = if (isCompleted) {
                            "Completed ✓"
                        } else {
                            "Complete"
                        }
                    )
                }
            }
        }
    }
}