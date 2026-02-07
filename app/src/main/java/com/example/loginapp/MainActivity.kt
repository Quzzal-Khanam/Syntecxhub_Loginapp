package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser

        // Check if user is already signed in
        if (currentUser != null) {
            // User is logged in, go to Profile
            startActivity(Intent(this, ProfileActivity::class.java))
        } else {
            // No user, go to Login
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // Close MainActivity so it's not in the backstack
        finish()
    }
}