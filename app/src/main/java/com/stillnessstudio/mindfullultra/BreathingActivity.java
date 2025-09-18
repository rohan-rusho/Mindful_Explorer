package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class BreathingActivity extends AppCompatActivity {

    private AppCompatButton btnShareBreathing;
    private AppCompatButton btnCheckKnowledgeBreathing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_breathing);

        btnShareBreathing = findViewById(R.id.btnShareBreathing);
        btnCheckKnowledgeBreathing = findViewById(R.id.btnCheckKnowledgeBreathing);

        if (btnShareBreathing != null) {
            btnShareBreathing.setOnClickListener(v -> shareBreathingInfo());
        }
        if (btnCheckKnowledgeBreathing != null) {
            btnCheckKnowledgeBreathing.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareBreathingInfo() {
        String shareText =
                "Breathing 🌬️\n\n" +
                        "Definition:\n" +
                        "Intentional techniques for controlling your breath to calm the mind, reduce stress, and improve well-being.\n\n" +
                        "Popular Techniques:\n" +
                        "• Box Breathing\n" +
                        "• Diaphragmatic Breathing\n" +
                        "• 4-7-8 Breathing\n" +
                        "• Alternate Nostril Breathing\n" +
                        "• Resonant Breathing\n\n" +
                        "Benefits:\n" +
                        "Relaxation, stress relief, improved concentration, better sleep, enhanced lung function.\n\n" +
                        "Why Practice?:\n" +
                        "Breathing exercises are simple, effective tools to calm your body and mind.\n\n" +
                        "Fun Facts:\n" +
                        "• Slow, deep breaths can lower blood pressure.\n" +
                        "• Controlled breathing is used by athletes and performers.\n" +
                        "• Babies naturally breathe with their bellies.";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Breathing"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "breathing");
        startActivity(intent);
    }
}