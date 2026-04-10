package com.example.twitterclone

import com.google.firebase.Firebase
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.firestore

object FirebaseUtils {

    fun addTweet(username: String, content: String, onDone: () -> Unit) {
        val tweet = mapOf(
            "username" to username,
            "content" to content,
            "likeCount" to 0
        )

        Firebase.firestore.collection("tweets")
            .add(tweet)
            .addOnSuccessListener { onDone() }
    }

    fun getTweets(onResult: (List<Tweet>) -> Unit) {
        Firebase.firestore.collection("tweets")
            .get()
            .addOnSuccessListener { result ->
                val list = result.documents.map { doc ->
                    Tweet(
                        id = doc.id,
                        username = doc.getString("username") ?: "",
                        content = doc.getString("content") ?: "",
                        likeCount = doc.getLong("likeCount")?.toInt() ?: 0
                    )
                }
                onResult(list)
            }
    }

    fun likeTweet(tweetId: String, onDone: () -> Unit) {
        Firebase.firestore.collection("tweets")
            .document(tweetId)
            .update("likeCount", FieldValue.increment(1))
            .addOnSuccessListener { onDone() }
    }

    fun unlikeTweet(tweetId: String, onDone: () -> Unit) {
        Firebase.firestore.collection("tweets")
            .document(tweetId)
            .update("likeCount", FieldValue.increment(-1))
            .addOnSuccessListener { onDone() }
    }
}