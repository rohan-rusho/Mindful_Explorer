package com.stillnessstudio.mindfullultra;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Knowledge Check Activity for MindfulUltra app.
 * Pass "topic" as intent extra: "sleep", "breathing", "meditation", "journaling", "gratitude", "visualization", etc.
 * Example: intent.putExtra("topic", "meditation");
 */
public class KnowledgeCheckActivity extends AppCompatActivity {
    private TextView tvKnowledgeProgress, tvKnowledgeQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextKnowledge;

    private List<Question> questions;
    private int currentQuestion = 0;
    private int correctAnswers = 0;
    private int selectedOption = -1;
    private int displayedCorrectIndex = -1;
    private String topic = "";

    public static class Question {
        String question;
        String[] options;
        int correctIndex;
        public Question(String question, String[] options, int correctIndex) {
            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_knowledge_check);

        tvKnowledgeProgress = findViewById(R.id.tvKnowledgeProgress);
        tvKnowledgeQuestion = findViewById(R.id.tvKnowledgeQuestion);

        cardOptions[0] = findViewById(R.id.cardKOption1);
        cardOptions[1] = findViewById(R.id.cardKOption2);
        cardOptions[2] = findViewById(R.id.cardKOption3);
        cardOptions[3] = findViewById(R.id.cardKOption4);

        tvOptions[0] = findViewById(R.id.tvKOption1);
        tvOptions[1] = findViewById(R.id.tvKOption2);
        tvOptions[2] = findViewById(R.id.tvKOption3);
        tvOptions[3] = findViewById(R.id.tvKOption4);

        btnNextKnowledge = findViewById(R.id.btnNextKnowledge);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) topic = "general"; // fallback topic

        questions = getQuestionsForTopic(topic);
        Collections.shuffle(questions);
        if (questions.size() > 4) questions = questions.subList(0, 4);

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            cardOptions[i].setOnClickListener(v -> selectOption(idx));
        }

        btnNextKnowledge.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) correctAnswers++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResult();
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);
        tvKnowledgeProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvKnowledgeQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) displayedCorrectIndex = i;
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00"));
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResult() {
        int percent = (int) (correctAnswers * 100.0 / questions.size());
        String topicLabel = topic.substring(0,1).toUpperCase() + topic.substring(1);
        new AlertDialog.Builder(this)
                .setTitle("Result")
                .setMessage("You scored " + correctAnswers + "/" + questions.size() + "\n"
                        + "Your knowledge is " + percent + "% on " + topicLabel + ".")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }

    // Returns a question list for each topic
    private List<Question> getQuestionsForTopic(String topic) {
        List<Question> list = new ArrayList<>();
        switch (topic.toLowerCase()) {
            case "sleep":
                list.add(new Question("How many hours of sleep do most adults need?", new String[]{"7-9 hours", "4-5 hours", "10-12 hours", "5-6 hours"}, 0));
                list.add(new Question("Which is a good sleep hygiene practice?", new String[]{"Consistent bedtime", "Caffeine at night", "Bright screens in bed", "Irregular schedule"}, 0));
                list.add(new Question("What hormone regulates sleep?", new String[]{"Melatonin", "Insulin", "Serotonin", "Adrenaline"}, 0));
                list.add(new Question("Which activity helps you relax before bed?", new String[]{"Reading a book", "Checking emails", "Intense exercise", "Video games"}, 0));
                break;
            case "breathing":
                list.add(new Question("What is 'box breathing'?", new String[]{"Inhale, hold, exhale, hold for equal counts", "Rapid shallow breaths", "Breathing through one nostril", "No breathing"}, 0));
                list.add(new Question("Breathing exercises help to:", new String[]{"Reduce stress", "Increase stress", "Raise blood pressure", "None of these"}, 0));
                list.add(new Question("Which is a common breathing exercise?", new String[]{"4-7-8 Breathing", "2-2-2 Breathing", "5-10-5 Breathing", "None"}, 0));
                list.add(new Question("Deep breathing can help:", new String[]{"Calm anxiety", "Cause insomnia", "Increase anger", "None"}, 0));
                break;
            case "meditation":
                list.add(new Question("Meditation primarily helps with:", new String[]{"Mindfulness and focus", "Sleepwalking", "Running", "Cooking"}, 0));
                list.add(new Question("Which is a meditation technique?", new String[]{"Loving-kindness", "Arm wrestling", "Binge eating", "Multitasking"}, 0));
                list.add(new Question("How long can you meditate to benefit?", new String[]{"Even a few minutes", "Only hours", "Seconds", "Never"}, 0));
                list.add(new Question("Meditation can help reduce:", new String[]{"Stress", "Height", "Foot size", "None"}, 0));
                break;
            case "journaling":
                list.add(new Question("Journaling can help with:", new String[]{"Emotional clarity", "Losing height", "Growing taller", "Forgetting memories"}, 0));
                list.add(new Question("Which is a journaling method?", new String[]{"Gratitude journaling", "Shoe collecting", "Cloud watching", "Running"}, 0));
                list.add(new Question("Journaling is typically done:", new String[]{"On paper or digital", "By shouting", "By dancing", "With your feet"}, 0));
                list.add(new Question("Journaling can reduce:", new String[]{"Anxiety", "Hunger", "Shoes", "Water"}, 0));
                break;
            case "gratitude":
                list.add(new Question("Practicing gratitude can:", new String[]{"Increase happiness", "Decrease happiness", "Cause headaches", "Make you hungry"}, 0));
                list.add(new Question("Which is a gratitude practice?", new String[]{"Thank-you notes", "Skipping meals", "Staying angry", "Ignoring people"}, 0));
                list.add(new Question("Gratitude is linked to:", new String[]{"Better health", "Bad health", "No effect", "Always sadness"}, 0));
                list.add(new Question("Which phrase expresses gratitude?", new String[]{"Thank you", "Move!", "Too bad", "Go away"}, 0));
                break;
            case "visualization":
                list.add(new Question("Visualization involves:", new String[]{"Imagining positive outcomes", "Negative thinking", "Ignoring goals", "None"}, 0));
                list.add(new Question("A vision board is used for:", new String[]{"Visualizing dreams", "Cooking", "Running", "Sleeping"}, 0));
                list.add(new Question("Who uses visualization?", new String[]{"Athletes", "Only teachers", "Only kids", "No one"}, 0));
                list.add(new Question("Visualization can help with:", new String[]{"Motivation", "Laziness", "Confusion", "None"}, 0));
                break;
            default:
                // Fallback: general questions
                list.add(new Question("Which wonder is located in Brazil?", new String[]{"Christ the Redeemer", "Great Wall of China", "Taj Mahal", "Petra"}, 0));
                list.add(new Question("What is the only Ancient Wonder of the World still largely intact?", new String[]{"Great Pyramid of Giza", "Colossus of Rhodes", "Hanging Gardens of Babylon", "Temple of Artemis"}, 0));
                list.add(new Question("Which modern wonder is found in India?", new String[]{"Taj Mahal", "Chichen Itza", "Christ the Redeemer", "Petra"}, 0));
                list.add(new Question("Which city is home to the Colosseum, a world wonder?", new String[]{"Rome", "Athens", "Istanbul", "Paris"}, 0));
        }
        return list;
    }
}