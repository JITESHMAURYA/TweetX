package com.example.twitterclone

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.twitterclone.ui.theme.TwitterBorder
import com.example.twitterclone.ui.theme.TwitterRed
import com.example.twitterclone.ui.theme.TwitterSecondaryText

@Composable
fun TweetCard(tweet: Tweet, isLiked: Boolean, onLikeClick: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text("@${tweet.username}", color = TwitterSecondaryText)

        Spacer(modifier = Modifier.height(4.dp))

        Text(tweet.content, color = Color.White)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isLiked==true) "❤️ ${tweet.likeCount} " else "🤍 ${tweet.likeCount}",
            color = if (isLiked) Color.Red else Color.Gray,
            modifier = Modifier.clickable { onLikeClick() }
        )
    }

    HorizontalDivider(color = TwitterBorder)
}