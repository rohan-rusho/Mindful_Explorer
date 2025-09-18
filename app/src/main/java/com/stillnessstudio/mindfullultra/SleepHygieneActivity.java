package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class SleepHygieneActivity extends AppCompatActivity {

    private AppCompatButton btnShareSleep;
    private AppCompatButton btnCheckKnowledgeSleep;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_sleep);

        btnShareSleep = findViewById(R.id.btnShareSleep);
        btnCheckKnowledgeSleep = findViewById(R.id.btnCheckKnowledgeSleep);

        if (btnShareSleep != null) {
            btnShareSleep.setOnClickListener(v -> shareSleepInfo());
        }
        if (btnCheckKnowledgeSleep != null) {
            btnCheckKnowledgeSleep.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareSleepInfo() {
        String shareText =
                "Sleep Hygiene 😴\n\n" +
                        "Definition:\n" +
                        "Healthy habits and practices that help you get quality, restful sleep and maintain well-being.\n\n" +
                        "Healthy Sleep Tips:\n" +
                        "• Keep a consistent sleep schedule\n" +
                        "• Create a restful environment\n" +
                        "• Limit screens before bed\n" +
                        "• Avoid caffeine late in the day\n" +
                        "• Relax before bedtime\n\n" +
                        "Benefits:\n" +
                        "More energy, better focus, improved mood, stronger immunity, lower stress.\n\n" +
                        "Why Sleep Well?:\n" +
                        "Good sleep is the foundation for health, productivity, and happiness.\n\n" +
                        "Fun Facts:\n" +
                        "• Most adults need 7-9 hours of sleep.\n" +
                        "• Sleep quality is as important as sleep quantity.\n" +
                        "• Your brain processes memories while you sleep.";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Sleep Hygiene"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "sleep");
        startActivity(intent);
    }
}