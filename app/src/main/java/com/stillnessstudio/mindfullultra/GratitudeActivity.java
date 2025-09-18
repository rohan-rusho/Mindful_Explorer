package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class GratitudeActivity extends AppCompatActivity {

    private AppCompatButton btnShareGratitude;
    private AppCompatButton btnCheckKnowledgeGratitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_gratitude);

        btnShareGratitude = findViewById(R.id.btnShareGratitude);
        btnCheckKnowledgeGratitude = findViewById(R.id.btnCheckKnowledgeGratitude);

        if (btnShareGratitude != null) {
            btnShareGratitude.setOnClickListener(v -> shareGratitudeInfo());
        }
        if (btnCheckKnowledgeGratitude != null) {
            btnCheckKnowledgeGratitude.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareGratitudeInfo() {
        String shareText =
                "Gratitude 🙏\n\n" +
                        "Definition:\n" +
                        "The quality of being thankful and showing appreciation—deliberately noticing and appreciating the positive.\n\n" +
                        "Ways to Practice:\n" +
                        "• Gratitude journaling\n" +
                        "• Thank-you notes\n" +
                        "• Gratitude meditation\n" +
                        "• Daily reflection\n" +
                        "• Sharing with others\n\n" +
                        "Benefits:\n" +
                        "Increased happiness, lower stress, stronger relationships, better sleep, greater optimism.\n\n" +
                        "Why Practice?:\n" +
                        "Gratitude helps shift your focus to abundance and fosters resilience in tough times.\n\n" +
                        "Fun Facts:\n" +
                        "• Linked to better health.\n" +
                        "• Even small acts—like saying thanks—boost well-being.\n" +
                        "• Practicing gratitude can be contagious!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Gratitude"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "gratitude");
        startActivity(intent);
    }
}