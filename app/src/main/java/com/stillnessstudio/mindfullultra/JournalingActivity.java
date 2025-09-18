package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class JournalingActivity extends AppCompatActivity {

    private AppCompatButton btnShareJournaling;
    private AppCompatButton btnCheckKnowledgeJournaling;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_journaling);

        btnShareJournaling = findViewById(R.id.btnShareJournaling);
        btnCheckKnowledgeJournaling = findViewById(R.id.btnCheckKnowledgeJournaling);

        if (btnShareJournaling != null) {
            btnShareJournaling.setOnClickListener(v -> shareJournalingInfo());
        }
        if (btnCheckKnowledgeJournaling != null) {
            btnCheckKnowledgeJournaling.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareJournalingInfo() {
        String shareText =
                "Journaling 📓\n\n" +
                        "Definition:\n" +
                        "Reflecting and recording thoughts, feelings, and experiences for emotional processing and self-awareness.\n\n" +
                        "Popular Methods:\n" +
                        "• Gratitude Journaling\n" +
                        "• Stream-of-Consciousness\n" +
                        "• Goal Setting\n" +
                        "• Reflection Prompts\n" +
                        "• Mood Tracking\n\n" +
                        "Benefits:\n" +
                        "Emotional clarity, reduced anxiety, personal growth, better decisions, memory boost.\n\n" +
                        "Why Journal?:\n" +
                        "Journaling helps you process life, gain perspective, and nurture creativity.\n\n" +
                        "Fun Facts:\n" +
                        "• Many famous thinkers kept journals.\n" +
                        "• Journaling can be digital or on paper.\n" +
                        "• Even quick daily notes can help.";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Journaling"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "journaling");
        startActivity(intent);
    }
}