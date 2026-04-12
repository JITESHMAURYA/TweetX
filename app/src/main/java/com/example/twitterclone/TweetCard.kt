//OLD

//package com.example.twitterclone
//
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.HorizontalDivider
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.unit.dp
//import com.example.twitterclone.ui.theme.TwitterBorder
//import com.example.twitterclone.ui.theme.TwitterRed
//import com.example.twitterclone.ui.theme.TwitterSecondaryText
//
//@Composable
//fun TweetCard(tweet: Tweet, isLiked: Boolean, onLikeClick: () -> Unit) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(16.dp)
//    ) {
//
//        Text("@${tweet.username}", color = TwitterSecondaryText)
//
//        Spacer(modifier = Modifier.height(4.dp))
//
//        Text(tweet.content, color = Color.White)
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        Text(
//            text = if (isLiked==true) "❤️ ${tweet.likeCount} " else "🤍 ${tweet.likeCount}",
//            color = if (isLiked) Color.Red else Color.Gray,
//            modifier = Modifier.clickable { onLikeClick() }
//        )
//    }
//
//    HorizontalDivider(color = TwitterBorder)
//}


package com.example.twitterclone

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.twitterclone.ui.theme.*

// Maps username → a consistent gradient pair
private fun avatarGradient(username: String): List<Color> {
    val palettes = listOf(
        listOf(ElectricBlue, NeonViolet),
        listOf(CyberTeal, ElectricBlue),
        listOf(NeonViolet, CoralRed),
        listOf(AmberGold, CoralRed),
        listOf(EmeraldGreen, CyberTeal),
    )
    return palettes[(username.hashCode() and Int.MAX_VALUE) % palettes.size]
}

@Composable
fun TweetCard(tweet: Tweet, isLiked: Boolean, onLikeClick: () -> Unit) {

    val heartScale by animateFloatAsState(
        targetValue = if (isLiked) 1.35f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness    = Spring.StiffnessLow
        ),
        label = "heartScale"
    )
    val heartColor by animateColorAsState(
        targetValue = if (isLiked) CoralRed else SlateGray,
        label = "heartColor"
    )
    val heartBg by animateColorAsState(
        targetValue = if (isLiked) CoralRedDim else Color.Transparent,
        label = "heartBg"
    )

    val initial = tweet.username.firstOrNull()?.uppercaseChar()?.toString() ?: "?"
    val gradient = avatarGradient(tweet.username)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Midnight)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // ── Avatar ───────────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(gradient)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text       = initial,
                color      = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize   = 18.sp
            )
        }

        Spacer(Modifier.width(12.dp))

        // ── Body ─────────────────────────────────────────────────────────────
        Column(modifier = Modifier.weight(1f)) {

            // Name row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text       = tweet.username,
                    color      = SnowWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize   = 15.sp
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text     = "@${tweet.username.lowercase()}",
                    color    = SlateGray,
                    fontSize = 13.sp
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text     = "·",
                    color    = SlateGray,
                    fontSize = 13.sp
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text     = "now",
                    color    = SlateGray,
                    fontSize = 13.sp
                )
            }

            Spacer(Modifier.height(6.dp))

            // Content
            Text(
                text       = tweet.content,
                color      = CloudGray,
                fontSize   = 15.sp,
                lineHeight = 22.sp
            )

            Spacer(Modifier.height(12.dp))

            // ── Action bar ───────────────────────────────────────────────────
            Row(
                modifier            = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment   = Alignment.CenterVertically
            ) {
                // Like button
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(heartBg)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication        = null
                        ) { onLikeClick() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text     = if (isLiked) "♥" else "♡",
                            color    = heartColor,
                            fontSize = 16.sp,
                            modifier = Modifier.scale(heartScale)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text     = tweet.likeCount.toString(),
                            color    = heartColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(Modifier.width(4.dp))

                // Bookmark (decorative)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text("⌗", color = SlateGray, fontSize = 15.sp)
                }

                // Share (decorative)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text("↗", color = SlateGray, fontSize = 15.sp)
                }
            }
        }
    }

    // Thin hairline divider
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(0.6.dp)
            .background(IronBorder)
    )
}