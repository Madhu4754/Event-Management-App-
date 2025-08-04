package com.event.management.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.event.management.R
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = FirebaseDatabase.getInstance().reference

        // Example write to database
        val attendeeId = database.push().key ?: return
        val attendee = hashMapOf(
            "id" to attendeeId,
            "name" to "Sample User",
            "email" to "sample@email.com"
        )
        database.child("attendees").child(attendeeId).setValue(attendee)
            .addOnSuccessListener {
                Toast.makeText(this, "Attendee registered!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error registering attendee.", Toast.LENGTH_SHORT).show()
            }
    }
}
