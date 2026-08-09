package com.example.kotlinassignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlinassignment2.ui.theme.KotlinAssignment2Theme


// ==================================================
// MAIN ACTIVITY
// ==================================================
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Allows the app content to use the full screen.
        enableEdgeToEdge()

        // ==================================================
        // TESTING THE FOUR ASSIGNMENT FUNCTIONS
        // ==================================================

        // Module 1 test: Caesar Cipher
        println("Encrypted text: ${encrypt("abc xyz", 1)}")

        // Module 2 test: Anagram Checker
        println("Are anagrams: ${areAnagrams("dusty", "study")}")

        // Module 3 test: Substring Checker
        println(
            "Is substring: ${
                isSubstring(
                    "Kotlin Programming",
                    "Program"
                )
            }"
        )

        // Module 4 test: Longest Word Finder
        println(
            "Longest word: ${
                longestWord(
                    "Kotlin is a modern programming language"
                )
            }"
        )

        // ==================================================
        // USER INTERFACE
        // ==================================================

        setContent {

            KotlinAssignment2Theme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    AssignmentResults(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


// ==================================================
// MODULE 1 - CAESAR CIPHER
// ==================================================
fun encrypt(text: String, key: Int): String {

    // Variable used to store the encrypted result.
    var encryptedText = ""

    // Go through every character in the supplied text.
    for (character in text) {

        // Check if the character is a lowercase letter.
        if (character in 'a'..'z') {

            val newPosition =
                (character - 'a' + key) % 26
            val newCharacter =
                'a' + newPosition
            encryptedText += newCharacter
        }

        // Check if the character is an uppercase letter.
        else if (character in 'A'..'Z') {
            val newPosition =
                (character - 'A' + key) % 26
            val newCharacter =
                'A' + newPosition
            encryptedText += newCharacter
        }

        // Spaces, numbers and symbols stay unchanged.
        else {
            encryptedText += character
        }
    }
    // Return the encrypted result.
    return encryptedText
}

// ==================================================
// MODULE 2 - ANAGRAM CHECKER
// ==================================================

fun areAnagrams(
    word1: String,
    word2: String
): Boolean {
    val firstWord =
        word1.lowercase()
    val secondWord =
        word2.lowercase()
    if (firstWord.length != secondWord.length) {
        return false
    }
    val sortedWord1 =
        firstWord.toCharArray().sorted()
    val sortedWord2 =
        secondWord.toCharArray().sorted()
    return sortedWord1 == sortedWord2
}

// ==================================================
// MODULE 3 - SUBSTRING CHECKER
// ==================================================
fun isSubstring(
    firstString: String,
    secondString: String
): Boolean {

    if (secondString.isEmpty()) {

        return true
    }
    if (secondString.length > firstString.length) {

        return false
    }
    for (
    i in 0..firstString.length - secondString.length
    ) {
        var match = true
        for (j in secondString.indices) {

            if (
                firstString[i + j] != secondString[j]
            ) {

                match = false
                break
            }
        }

        if (match) {

            return true
        }
    }
    return false
}

// ==================================================
// MODULE 4 - LONGEST WORD FINDER
// ==================================================

fun longestWord(text: String): String {

    val words =
        text.split(" ")
    var longest = ""
    for (word in words) {
        if (word.length > longest.length) {
            longest = word
        }
    }
    return longest
}

// ==================================================
// DISPLAY RESULTS ON THE ANDROID SCREEN
// ==================================================
@Composable
fun AssignmentResults(
    modifier: Modifier = Modifier
) {
    val encryptedResult =
        encrypt("abc xyz", 1)

    val anagramResult =
        areAnagrams("dusty", "study")

    val substringResult =
        isSubstring(
            "Kotlin Programming",
            "Program"
        )

    val longestWordResult =
        longestWord(
            "Kotlin is a modern programming language"
        )
    Column(
        modifier = modifier
    ) {

        Text(
            text = "Kotlin Assignment 2"
        )

        Text(
            text = "1. Caesar Cipher: $encryptedResult"
        )

        Text(
            text = "2. Anagram: $anagramResult"
        )

        Text(
            text = "3. Substring: $substringResult"
        )

        Text(
            text = "4. Longest Word: $longestWordResult"
        )
    }
}

// ==================================================
// PREVIEW
// ==================================================
@Preview(showBackground = true)
@Composable
fun AssignmentResultsPreview() {
    KotlinAssignment2Theme {
        AssignmentResults()
    }
}