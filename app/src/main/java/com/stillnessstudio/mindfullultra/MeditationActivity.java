package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MeditationActivity extends AppCompatActivity {

    private AppCompatButton btnShareMeditation;
    private AppCompatButton btnCheckKnowledgeMeditation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_meditation);

        btnShareMeditation = findViewById(R.id.btnShareMeditation);
        btnCheckKnowledgeMeditation = findViewById(R.id.btnCheckKnowledgeMeditation);

        if (btnShareMeditation != null) {
            btnShareMeditation.setOnClickListener(v -> shareMeditationInfo());
        }
        if (btnCheckKnowledgeMeditation != null) {
            btnCheckKnowledgeMeditation.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareMeditationInfo() {
        String shareText =
                "Meditation 🧘‍♂️\n\n" +
                        "Definition:\n" +
                        "A practice using mindfulness, focus, or breathing to train attention and awareness for mental clarity and calm.\n\n" +
                        "Popular Techniques:\n" +
                        "• Mindfulness Meditation\n" +
                        "• Loving-Kindness Meditation\n" +
                        "• Body Scan\n" +
                        "• Mantra Meditation\n" +
                        "• Guided Meditation\n\n" +
                        "Benefits:\n" +
                        "Reduced stress, improved focus, emotional resilience, better sleep, increased self-awareness.\n\n" +
                        "Why Meditate?:\n" +
                        "Cultivate a calmer mind, improved health, and perspective on life’s challenges.\n\n" +
                        "Fun Facts:\n" +
                        "• Practiced for thousands of years.\n" +
                        "• Even a few minutes daily can help.\n" +
                        "• Anyone can meditate!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Meditation"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "meditation");
        startActivity(intent);
    }
}