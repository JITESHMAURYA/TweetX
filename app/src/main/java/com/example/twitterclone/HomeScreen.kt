//OLD

//package com.example.twitterclone
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.unit.dp
//import com.example.twitterclone.ui.theme.TwitterBlack
//import com.example.twitterclone.ui.theme.TwitterBlue
//import com.example.twitterclone.ui.theme.TwitterBorder
//import com.example.twitterclone.ui.theme.TwitterSecondaryText
//
//@Composable
//fun MainScreen() {
//
//    var username by remember { mutableStateOf("") }
//    var isLoggedIn by remember { mutableStateOf(false) }
//    var tweets by remember { mutableStateOf(listOf<Tweet>()) }
//    var newTweet by remember { mutableStateOf("") }
//    var isLoading by remember { mutableStateOf(false) }
//    var likedTweetIds by remember { mutableStateOf(setOf<String>()) }
//    var selectedFilter by remember { mutableStateOf(FilterType.ALL) }
//
//    fun loadTweets() {
//        isLoading = true
//        FirebaseUtils.getTweets { result ->
//            tweets = result
//            isLoading = false
//        }
//    }
//
//    if(isLoggedIn==false)
//    {
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(TwitterBlack)
//                .padding(32.dp),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        )
//        {
//            Text("𝕏", color = Color.White, style = MaterialTheme.typography.headlineLarge)
//            Spacer(modifier = Modifier.height(32.dp))
//
//            OutlinedTextField(
//                value = username,
//                onValueChange = { username = it },
//                label = { Text("Enter username") },
//                modifier = Modifier.fillMaxWidth(),
//                shape = RoundedCornerShape(12.dp),
//                colors = OutlinedTextFieldDefaults.colors(
//                    focusedTextColor = Color.White,
//                    unfocusedTextColor = Color.White,
//                    focusedBorderColor = TwitterBlue,
//                    focusedLabelColor = TwitterBlue
//                )
//            )
//
//            Spacer(modifier = Modifier.height(20.dp))
//
//            Button(
//                onClick = {
//                    isLoggedIn = true
//                },
//                enabled = username.isNotBlank(),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(50.dp),
//                shape = RoundedCornerShape(50),
//                colors = ButtonDefaults.buttonColors(containerColor = TwitterBlue)
//            ) {
//                Text("Get Started")
//            }
//        }
//
//
//    }
//    else
//    {
//        LaunchedEffect(Unit) {
//            loadTweets()
//        }
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(TwitterBlack)
//        ) {
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(16.dp)
//            ) {
//                Text("Home", color = Color.White,
//                    style = MaterialTheme.typography.titleLarge)
//
//            }
//            HorizontalDivider(color = TwitterBorder)
//
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(8.dp),
//                horizontalArrangement = Arrangement.SpaceEvenly
//            ) {
//
//                Button(
//                    onClick = { selectedFilter = FilterType.ALL },
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = if (selectedFilter == FilterType.ALL) TwitterBlue else Color.DarkGray
//                    )
//                ) {
//                    Text("All")
//                }
//
//                Button(
//                    onClick = { selectedFilter = FilterType.MY_TWEETS },
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = if (selectedFilter == FilterType.MY_TWEETS) TwitterBlue else Color.DarkGray
//                    )
//                ) {
//                    Text("My Tweets")
//                }
//
//                Button(
//                    onClick = { selectedFilter = FilterType.LIKED },
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = if (selectedFilter == FilterType.LIKED) TwitterBlue else Color.DarkGray
//                    )
//                ) {
//                    Text("Liked")
//                }
//            }
//
//            // Tweet input area
//            Column(modifier = Modifier.padding(16.dp)) {
//
//                OutlinedTextField(
//                    value = newTweet,
//                    onValueChange = { newTweet = it },
//                    placeholder = { Text("What's happening?", color = TwitterSecondaryText) },
//                    modifier = Modifier.fillMaxWidth(),
//                    shape = RoundedCornerShape(12.dp),
//                    colors = OutlinedTextFieldDefaults.colors(
//                        focusedTextColor = Color.White,
//                        unfocusedTextColor = Color.White,
//                        focusedBorderColor = TwitterBlue
//                    )
//                )
//
//                Button(
//                    onClick = {
//                        FirebaseUtils.addTweet(username, newTweet) {
//                            newTweet = ""
//                            loadTweets()
//                        }
//                    },
//                    enabled = newTweet.isNotBlank(),
//                    modifier = Modifier.align(Alignment.End),
//                    shape = RoundedCornerShape(50),
//                    colors = ButtonDefaults.buttonColors(containerColor = TwitterBlue)
//                ) {
//                    Text("Tweet")
//                }
//
//            }
//
//            HorizontalDivider(color = TwitterBorder)
//
//            // Tweet feed
//            if (isLoading) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator(color = TwitterBlue)
//                }
//            } else {
//                val filteredTweets = when (selectedFilter) {
//                    FilterType.ALL -> tweets
//                    FilterType.MY_TWEETS -> tweets.filter { it.username == username }
//                    FilterType.LIKED -> tweets.filter { it.id in likedTweetIds }
//                }
//                LazyColumn {
//                    items(filteredTweets) { tweet ->
//                        TweetCard(
//                            tweet = tweet,
//                            isLiked = tweet.id in likedTweetIds,
//                            onLikeClick = {
//                                if (tweet.id in likedTweetIds) {
//                                    likedTweetIds = likedTweetIds - tweet.id
//                                    FirebaseUtils.unlikeTweet(tweet.id) { loadTweets() }
//                                } else {
//                                    likedTweetIds = likedTweetIds + tweet.id
//                                    FirebaseUtils.likeTweet(tweet.id) { loadTweets() }
//                                }
//                            }
//                        )
//                    }
//                }
//            }
//
//        }
//    }
//
//
//}
package com.example.twitterclone

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.twitterclone.ui.theme.*
import kotlin.math.sin
import kotlin.math.cos

// ─────────────────────────────────────────────────────────────────────────────
// Main entry
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun MainScreen() {
    var username        by remember { mutableStateOf("") }
    var isLoggedIn      by remember { mutableStateOf(false) }
    var tweets          by remember { mutableStateOf(listOf<Tweet>()) }
    var newTweet        by remember { mutableStateOf("") }
    var isLoading       by remember { mutableStateOf(false) }
    var likedTweetIds   by remember { mutableStateOf(setOf<String>()) }
    var selectedFilter  by remember { mutableStateOf(FilterType.ALL) }

    fun loadTweets() {
        isLoading = true
        FirebaseUtils.getTweets { result ->
            tweets    = result
            isLoading = false
        }
    }

    AnimatedContent(
        targetState = isLoggedIn,
        transitionSpec = {
            fadeIn(tween(500)) togetherWith fadeOut(tween(300))
        },
        label = "screenSwitch"
    ) { loggedIn ->
        if (!loggedIn) {
            LoginScreen(onLogin = { name ->
                username   = name
                isLoggedIn = true
            })
        } else {
            LaunchedEffect(Unit) { loadTweets() }
            HomeContent(
                username       = username,
                tweets         = tweets,
                newTweet       = newTweet,
                onNewTweetChange = { newTweet = it },
                isLoading      = isLoading,
                likedTweetIds  = likedTweetIds,
                selectedFilter = selectedFilter,
                onFilterChange = { selectedFilter = it },
                onTweet        = {
                    FirebaseUtils.addTweet(username, newTweet) {
                        newTweet = ""
                        loadTweets()
                    }
                },
                onLikeToggle   = { tweet ->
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

// ─────────────────────────────────────────────────────────────────────────────
// Login Screen
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun LoginScreen(onLogin: (String) -> Unit) {
    var username by remember { mutableStateOf("") }
    val keyboard = LocalSoftwareKeyboardController.current

    // Animated orbs
    val infiniteTransition = rememberInfiniteTransition(label = "orbs")
    val orbPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue  = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation  = tween(14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbPhase"
    )

    // Entry animation
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    val cardAlpha   by animateFloatAsState(if (visible) 1f else 0f, tween(800, 200), label = "ca")
    val cardOffsetY by animateFloatAsState(if (visible) 0f else 60f, tween(700, 150, FastOutSlowInEasing), label = "co")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Midnight),
        contentAlignment = Alignment.Center
    ) {
        // Animated orb background
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawOrbs(orbPhase, size.width, size.height)
        }

        // Card
        Column(
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .alpha(cardAlpha)
                .offset(y = cardOffsetY.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.verticalGradient(listOf(Graphite.copy(alpha = 0.95f), Obsidian.copy(alpha = 0.98f)))
                )
                .border(1.dp, IronBorder, RoundedCornerShape(28.dp))
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // X Logo with glow
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text      = "𝕏",
                    fontSize  = 52.sp,
                    color     = ElectricBlue.copy(alpha = 0.25f),
                    modifier  = Modifier.blur(20.dp)
                )
                Text(
                    text      = "𝕏",
                    fontSize  = 48.sp,
                    fontWeight = FontWeight.Black,
                    color     = SnowWhite
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text      = "What's happening?",
                color     = SnowWhite,
                fontWeight = FontWeight.Bold,
                fontSize  = 22.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text     = "Join the conversation today",
                color    = SlateGray,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(32.dp))

            // Username field
            OutlinedTextField(
                value         = username,
                onValueChange = { username = it },
                label         = { Text("Username") },
                singleLine    = true,
                modifier      = Modifier.fillMaxWidth(),
                shape         = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    if (username.isNotBlank()) {
                        keyboard?.hide()
                        onLogin(username.trim())
                    }
                }),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor      = SnowWhite,
                    unfocusedTextColor    = CloudGray,
                    focusedBorderColor    = ElectricBlue,
                    unfocusedBorderColor  = IronBorder,
                    focusedLabelColor     = ElectricBlue,
                    unfocusedLabelColor   = SlateGray,
                    cursorColor           = ElectricBlue,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                )
            )

            Spacer(Modifier.height(20.dp))

            // CTA Button
            val btnAlpha by animateFloatAsState(
                if (username.isNotBlank()) 1f else 0.45f, label = "btnA"
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .alpha(btnAlpha)
                    .clip(RoundedCornerShape(50))
                    .background(
                        if (username.isNotBlank())
                            Brush.horizontalGradient(GradientList)
                        else
                            Brush.horizontalGradient(listOf(SlateGray, DimGray))
                    )
                    .clickable(enabled = username.isNotBlank()) {
                        keyboard?.hide()
                        onLogin(username.trim())
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text       = "Get Started  →",
                    color      = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize   = 16.sp
                )
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text      = "By continuing you agree to our Terms",
                color     = DimGray,
                fontSize  = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun DrawScope.drawOrbs(phase: Float, w: Float, h: Float) {
    val orbs = listOf(
        Triple(0.15f, 0.20f, 280f) to listOf(Color(0x554A90FA), Color(0x228B5CF6)),
        Triple(0.80f, 0.15f, 220f) to listOf(Color(0x3306B6D4), Color(0x554A90FA)),
        Triple(0.75f, 0.80f, 260f) to listOf(Color(0x448B5CF6), Color(0x22F43F5E)),
        Triple(0.25f, 0.75f, 200f) to listOf(Color(0x3310B981), Color(0x2206B6D4)),
    )
    orbs.forEachIndexed { i, (pos, colors) ->
        val (xF, yF, radius) = pos
        val dx = sin(phase + i * 1.2f) * 50f
        val dy = cos(phase * 0.7f + i * 0.9f) * 40f
        drawCircle(
            brush  = Brush.radialGradient(
                colors  = colors,
                center  = Offset(w * xF + dx, h * yF + dy),
                radius  = radius
            ),
            radius = radius,
            center = Offset(w * xF + dx, h * yF + dy)
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Home Content
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun HomeContent(
    username: String,
    tweets: List<Tweet>,
    newTweet: String,
    onNewTweetChange: (String) -> Unit,
    isLoading: Boolean,
    likedTweetIds: Set<String>,
    selectedFilter: FilterType,
    onFilterChange: (FilterType) -> Unit,
    onTweet: () -> Unit,
    onLikeToggle: (Tweet) -> Unit
) {
    val listState = rememberLazyListState()
    val isScrolled by remember { derivedStateOf { listState.firstVisibleItemScrollOffset > 0 || listState.firstVisibleItemIndex > 0 } }
    val headerElevation by animateFloatAsState(if (isScrolled) 1f else 0f, label = "elev")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Midnight)
    ) {
        // ── Top Bar ──────────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Midnight.copy(alpha = 0.97f),
                            Midnight.copy(alpha = if (isScrolled) 0.93f else 1f)
                        )
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment    = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // User avatar
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(GradientList)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text       = username.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                        color      = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 15.sp
                    )
                }

                // X Logo
                Text(
                    text       = "𝕏",
                    fontSize   = 26.sp,
                    fontWeight = FontWeight.Black,
                    color      = SnowWhite
                )

                // Notification dot placeholder
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Graphite),
                    contentAlignment = Alignment.Center
                ) {
                    Text("✦", color = SlateGray, fontSize = 14.sp)
                }
            }

            // Divider with subtle glow when scrolled
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isScrolled) 1.dp else 0.5.dp)
                    .background(
                        if (isScrolled)
                            Brush.horizontalGradient(listOf(Color.Transparent, IronBorder, Color.Transparent))
                        else
                            Brush.horizontalGradient(listOf(Color.Transparent, IronBorder.copy(alpha = 0.5f), Color.Transparent))
                    )
            )
        }

        // ── Feed ─────────────────────────────────────────────────────────────
        LazyColumn(
            state   = listState,
            modifier = Modifier.fillMaxSize()
        ) {
            // Filter tabs
            item {
                FilterTabRow(
                    selected  = selectedFilter,
                    onChange  = onFilterChange
                )
            }

            // Composer
            item {
                TweetComposer(
                    username       = username,
                    value          = newTweet,
                    onValueChange  = onNewTweetChange,
                    onTweet        = onTweet
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(IronBorder)
                )
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = ElectricBlue,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            } else {
                val filteredTweets = when (selectedFilter) {
                    FilterType.ALL       -> tweets
                    FilterType.MY_TWEETS -> tweets.filter { it.username == username }
                    FilterType.LIKED     -> tweets.filter { it.id in likedTweetIds }
                }

                if (filteredTweets.isEmpty()) {
                    item { EmptyState(selectedFilter) }
                } else {
                    items(filteredTweets, key = { it.id }) { tweet ->
                        TweetCard(
                            tweet       = tweet,
                            isLiked     = tweet.id in likedTweetIds,
                            onLikeClick = { onLikeToggle(tweet) }
                        )
                    }
                }
            }

            // Bottom padding
            item { Spacer(Modifier.navigationBarsPadding().height(80.dp)) }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Filter Tabs
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun FilterTabRow(selected: FilterType, onChange: (FilterType) -> Unit) {
    val tabs = listOf(
        FilterType.ALL       to "For You",
        FilterType.MY_TWEETS to "My Posts",
        FilterType.LIKED     to "Liked",
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Midnight)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tabs.forEach { (type, label) ->
            val isSelected = selected == type
            val bgColor by animateColorAsState(
                targetValue = if (isSelected) AccentGlow else Graphite,
                animationSpec = tween(250),
                label = "tabBg"
            )
            val textColor by animateColorAsState(
                targetValue = if (isSelected) ElectricBlue else SlateGray,
                animationSpec = tween(250),
                label = "tabText"
            )
            val borderColor by animateColorAsState(
                targetValue = if (isSelected) ElectricBlue.copy(alpha = 0.5f) else Color.Transparent,
                label = "tabBorder"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(bgColor)
                    .border(1.dp, borderColor, RoundedCornerShape(50))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication        = null
                    ) { onChange(type) }
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text       = label,
                    color      = textColor,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    fontSize   = 14.sp
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Tweet Composer
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun TweetComposer(
    username: String,
    value: String,
    onValueChange: (String) -> Unit,
    onTweet: () -> Unit
) {
    val maxChars    = 280
    val remaining   = maxChars - value.length
    val isOverLimit = remaining < 0
    val canTweet    = value.isNotBlank() && !isOverLimit

    val progressColor = when {
        isOverLimit           -> CoralRed
        remaining < 20        -> AmberGold
        else                  -> ElectricBlue
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Midnight)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Avatar
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(GradientList)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text       = username.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                color      = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize   = 16.sp
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            BasicTextField(
                value            = value,
                onValueChange    = { if (it.length <= maxChars + 20) onValueChange(it) },
                modifier         = Modifier.fillMaxWidth(),
                textStyle        = LocalTextStyle.current.copy(
                    color    = SnowWhite,
                    fontSize = 16.sp,
                    lineHeight = 23.sp
                ),
                decorationBox    = { inner ->
                    Box {
                        if (value.isEmpty()) {
                            Text(
                                text  = "What's happening?",
                                color = SlateGray,
                                fontSize = 16.sp
                            )
                        }
                        inner()
                    }
                }
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🖼", fontSize = 18.sp, modifier = Modifier.alpha(0.45f))
                    Spacer(Modifier.width(16.dp))
                    Text("😀", fontSize = 18.sp, modifier = Modifier.alpha(0.45f))
                    Spacer(Modifier.width(16.dp))
                    Text("📍", fontSize = 18.sp, modifier = Modifier.alpha(0.45f))
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (value.isNotEmpty()) {
                        Text(
                            text     = "$remaining",
                            color    = progressColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(Modifier.width(12.dp))
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(20.dp)
                                .background(IronBorder)
                        )
                        Spacer(Modifier.width(12.dp))
                    }

                    val btnAlpha by animateFloatAsState(if (canTweet) 1f else 0.4f, label = "ba")
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .alpha(btnAlpha)
                            .background(
                                if (canTweet)
                                    Brush.horizontalGradient(GradientList)
                                else
                                    Brush.horizontalGradient(listOf(Graphite, Graphite))
                            )
                            .clickable(enabled = canTweet) { onTweet() }
                            .padding(horizontal = 20.dp, vertical = 9.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text       = "Post",
                            color      = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize   = 14.sp
                        )
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Empty State
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun EmptyState(filter: FilterType) {
    val (emoji, title, subtitle) = when (filter) {
        FilterType.MY_TWEETS -> Triple("✏️", "No posts yet", "Share what's on your mind")
        FilterType.LIKED     -> Triple("♡", "No likes yet", "Heart posts you enjoy")
        FilterType.ALL       -> Triple("🌐", "No posts yet", "Be the first to post something")
    }

    Column(
        modifier              = Modifier
            .fillMaxWidth()
            .padding(vertical = 64.dp, horizontal = 32.dp),
        horizontalAlignment   = Alignment.CenterHorizontally,
        verticalArrangement   = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Graphite),
            contentAlignment = Alignment.Center
        ) {
            Text(emoji, fontSize = 32.sp)
        }
        Spacer(Modifier.height(20.dp))
        Text(title, color = SnowWhite, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = SlateGray, fontSize = 14.sp, textAlign = TextAlign.Center)
    }
}

// BasicTextField import shim
@Composable
private fun BasicTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    textStyle: androidx.compose.ui.text.TextStyle = androidx.compose.ui.text.TextStyle.Default,
    decorationBox: @Composable (innerTextField: @Composable () -> Unit) -> Unit = { it() }
) {
    androidx.compose.foundation.text.BasicTextField(
        value          = value,
        onValueChange  = onValueChange,
        modifier       = modifier,
        textStyle      = textStyle,
        decorationBox  = decorationBox,
        cursorBrush    = Brush.verticalGradient(GradientList)
    )
}