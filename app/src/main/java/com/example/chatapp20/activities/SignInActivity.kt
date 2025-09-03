package com.example.chatapp20.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.chatapp20.databinding.ActivitySignInBinding
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging

class SignInActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setListeners()
        getFCMToken()
    }

    private fun setListeners() {
        binding.textCreateNewAccount.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
        }
        binding.buttonSignIn.setOnClickListener {  }
    }

    private fun getFCMToken() {
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w("FCM", "Fetching FCM registration token failed", task.exception)
                    return@addOnCompleteListener
                }

                // Get new FCM registration token
                val token = task.result
                Log.d("FCM", "Current Token: $token")
            }
    }

//    private fun showText(message: String) {
//        Toast.makeText(applicationContext, message, Toast.LENGTH_SHORT).show()
//    }
//
//    private fun signUp() {
//
//    }

//    private void addDataToFirestore(){
//        FirebaseFirestore database = FirebaseFirestore.getInstance()
//        HashMap<String, Object> data = new HashMap<>()
//        data.put("first_name", "Chirag")
//        data.put("last_name", "Kachidaya")
//        database.collection("users")
//            .add(Data)
//            .addonSuccessListener(documentReference ->  {
//                Toast.makeText(applicationContext(), "Data Inspection", Toast.LENGTH_SHORT).show()
//        })
//        .addOnFailureListener(exception -> {
//            Toast.makeTest(applicationContext(), exception.getMessage(), Toast.LENGTH_SHORT)
//        })
//    }
}
