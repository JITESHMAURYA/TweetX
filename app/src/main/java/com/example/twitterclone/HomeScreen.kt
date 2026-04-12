package com.example.twitterclone

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.twitterclone.ui.theme.TwitterBlack
import com.example.twitterclone.ui.theme.TwitterBlue
import com.example.twitterclone.ui.theme.TwitterBorder
import com.example.twitterclone.ui.theme.TwitterSecondaryText

@Composable
fun MainScreen() {

    var username by remember { mutableStateOf("") }
    var isLoggedIn by remember { mutableStateOf(false) }
    var tweets by remember { mutableStateOf(listOf<Tweet>()) }
    var newTweet by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var likedTweetIds by remember { mutableStateOf(setOf<String>()) }
    var selectedFilter by remember { mutableStateOf(FilterType.ALL) }

    fun loadTweets() {
        isLoading = true
        FirebaseUtils.getTweets { result ->
            tweets = result
            isLoading = false
        }
    }

    if(isLoggedIn==false)
    {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(TwitterBlack)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        )
        {
            Text("𝕏", color = Color.White, style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Enter username") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = TwitterBlue,
                    focusedLabelColor = TwitterBlue
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    isLoggedIn = true
                },
                enabled = username.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = TwitterBlue)
            ) {
                Text("Get Started")
            }
        }


    }
    else
    {
        LaunchedEffect(Unit) {
            loadTweets()
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(TwitterBlack)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Home", color = Color.White,
                    style = MaterialTheme.typography.titleLarge)

            }
            HorizontalDivider(color = TwitterBorder)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = { selectedFilter = FilterType.ALL },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedFilter == FilterType.ALL) TwitterBlue else Color.DarkGray
                    )
                ) {
                    Text("All")
                }

                Button(
                    onClick = { selectedFilter = FilterType.MY_TWEETS },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedFilter == FilterType.MY_TWEETS) TwitterBlue else Color.DarkGray
                    )
                ) {
                    Text("My Tweets")
                }

                Button(
                    onClick = { selectedFilter = FilterType.LIKED },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedFilter == FilterType.LIKED) TwitterBlue else Color.DarkGray
                    )
                ) {
                    Text("Liked")
                }
            }

            // Tweet input area
            Column(modifier = Modifier.padding(16.dp)) {

                OutlinedTextField(
                    value = newTweet,
                    onValueChange = { newTweet = it },
                    placeholder = { Text("What's happening?", color = TwitterSecondaryText) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = TwitterBlue
                    )
                )

                Button(
                    onClick = {
                        FirebaseUtils.addTweet(username, newTweet) {
                            newTweet = ""
                            loadTweets()
                        }
                    },
                    enabled = newTweet.isNotBlank(),
                    modifier = Modifier.align(Alignment.End),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = TwitterBlue)
                ) {
                    Text("Tweet")
                }

            }

            HorizontalDivider(color = TwitterBorder)

            // Tweet feed
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = TwitterBlue)
                }
            } else {
                val filteredTweets = when (selectedFilter) {
                    FilterType.ALL -> tweets
                    FilterType.MY_TWEETS -> tweets.filter { it.username == username }
                    FilterType.LIKED -> tweets.filter { it.id in likedTweetIds }
                }
                LazyColumn {
                    items(filteredTweets) { tweet ->
                        TweetCard(
                            tweet = tweet,
                            isLiked = tweet.id in likedTweetIds,
                            onLikeClick = {
                                if (tweet.id in likedTweetIds) {
                                    likedTweetIds = likedTweetIds - tweet.id
                                    FirebaseUtils.unlikeTweet(tweet.id) { loadTweets() }
                                } else {
                                    likedTweetIds = likedTweetIds + tweet.id
                                    FirebaseUtils.likeTweet(tweet.id) { loadTweets() }
                                }
                            }
                        )
                    }
                }
            }

        }
    }


} 
