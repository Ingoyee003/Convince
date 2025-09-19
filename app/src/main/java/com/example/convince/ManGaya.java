package com.example.convince;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ManGaya extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_man_gaya);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button button = findViewById(R.id.bOK);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open Telegram chat with the given username
                openTelegramChat("InGoYee"); // Replace with the desired username
            }
        });

        // Handle window insets for system bars (navigation and status bars)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            // Get the system bar insets (padding) and apply them to the view
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Method to open a specific Telegram chat using the provided username
    private void openTelegramChat(String username) {
        try {
            // Construct the Telegram deep link URL with the username
            String telegramUrl = "https://t.me/" + username;

            // Create an intent to open Telegram
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(telegramUrl));
            intent.setPackage("org.telegram.messenger"); // Ensure only Telegram app handles the intent

            // Start the activity
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            // Optionally handle the exception if Telegram isn't installed
        }
    }
}
