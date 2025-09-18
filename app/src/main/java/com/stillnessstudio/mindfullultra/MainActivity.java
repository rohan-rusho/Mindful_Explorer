package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // CardView click listeners
        findViewById(R.id.cardMeditation).setOnClickListener(v ->
                startActivity(new Intent(this, MeditationActivity.class))
        );
        findViewById(R.id.cardBreathing).setOnClickListener(v ->
                startActivity(new Intent(this, BreathingActivity.class))
        );
        findViewById(R.id.cardJournaling).setOnClickListener(v ->
                startActivity(new Intent(this, JournalingActivity.class))
        );
        findViewById(R.id.cardGratitude).setOnClickListener(v ->
                startActivity(new Intent(this, GratitudeActivity.class))
        );
        findViewById(R.id.cardVisualization).setOnClickListener(v ->
                startActivity(new Intent(this, VisualizationActivity.class))
        );
        findViewById(R.id.cardSleep).setOnClickListener(v ->
                startActivity(new Intent(this, SleepHygieneActivity.class))
        );
        findViewById(R.id.cardQuiz).setOnClickListener(v ->
                startActivity(new Intent(this, QuizActivity.class))
        );

        // (Optional) Also allow clicking the TextView inside each card
        findViewById(R.id.btnMeditation).setOnClickListener(v ->
                startActivity(new Intent(this, MeditationActivity.class))
        );
        findViewById(R.id.btnBreathing).setOnClickListener(v ->
                startActivity(new Intent(this, BreathingActivity.class))
        );
        findViewById(R.id.btnJournaling).setOnClickListener(v ->
                startActivity(new Intent(this, JournalingActivity.class))
        );
        findViewById(R.id.btnGratitude).setOnClickListener(v ->
                startActivity(new Intent(this, GratitudeActivity.class))
        );
        findViewById(R.id.btnVisualization).setOnClickListener(v ->
                startActivity(new Intent(this, VisualizationActivity.class))
        );
        findViewById(R.id.btnSleep).setOnClickListener(v ->
                startActivity(new Intent(this, SleepHygieneActivity.class))
        );
        findViewById(R.id.btnQuiz).setOnClickListener(v ->
                startActivity(new Intent(this, QuizActivity.class))
        );
    }
}