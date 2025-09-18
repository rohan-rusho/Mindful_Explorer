package com.stillnessstudio.mindfullultra;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class VisualizationActivity extends AppCompatActivity {

    private AppCompatButton btnShareVisualization;
    private AppCompatButton btnCheckKnowledgeVisualization;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_visualization);

        btnShareVisualization = findViewById(R.id.btnShareVisualization);
        btnCheckKnowledgeVisualization = findViewById(R.id.btnCheckKnowledgeVisualization);

        if (btnShareVisualization != null) {
            btnShareVisualization.setOnClickListener(v -> shareVisualizationInfo());
        }
        if (btnCheckKnowledgeVisualization != null) {
            btnCheckKnowledgeVisualization.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareVisualizationInfo() {
        String shareText =
                "Visualization 🌈\n\n" +
                        "Definition:\n" +
                        "Imagining positive outcomes or feelings to boost motivation, confidence, and focus.\n\n" +
                        "Popular Techniques:\n" +
                        "• Guided imagery\n" +
                        "• Success visualization\n" +
                        "• Relaxation visualization\n" +
                        "• Healing visualization\n" +
                        "• Vision boards\n\n" +
                        "Benefits:\n" +
                        "Increased motivation, stress reduction, improved performance, enhanced creativity, clearer goals.\n\n" +
                        "Why Visualize?:\n" +
                        "Harness your mind to create positive change and reach your goals.\n\n" +
                        "Fun Facts:\n" +
                        "• Athletes and performers use visualization.\n" +
                        "• Vision boards are a creative way to visualize dreams.\n" +
                        "• Visualization can help reduce performance anxiety.";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Visualization"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "visualization");
        startActivity(intent);
    }
}