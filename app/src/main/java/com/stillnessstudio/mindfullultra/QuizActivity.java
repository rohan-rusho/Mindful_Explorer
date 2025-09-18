package com.stillnessstudio.mindfullultra;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * General-purpose Quiz Activity for Wonder Atlas topics.
 * Pass "topic" as intent extra: "sleep", "breathing", "meditation", "journaling", "gratitude", "visualization", etc.
 */
public class QuizActivity extends AppCompatActivity {

    private TextView tvQuizProgress, tvQuizQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextQuiz;
    private LinearLayout layoutQuizOptions;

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

    private List<Question> questions;
    private int currentQuestion = 0;
    private int selectedOption = -1;
    private int score = 0;
    private int displayedCorrectIndex = -1;

    private String topic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuizProgress = findViewById(R.id.tvQuizProgress);
        tvQuizQuestion = findViewById(R.id.tvQuizQuestion);
        layoutQuizOptions = findViewById(R.id.layoutQuizOptions);
        btnNextQuiz = findViewById(R.id.btnNextQuiz);

        cardOptions[0] = findViewById(R.id.cardOption1);
        cardOptions[1] = findViewById(R.id.cardOption2);
        cardOptions[2] = findViewById(R.id.cardOption3);
        cardOptions[3] = findViewById(R.id.cardOption4);

        tvOptions[0] = findViewById(R.id.tvOption1);
        tvOptions[1] = findViewById(R.id.tvOption2);
        tvOptions[2] = findViewById(R.id.tvOption3);
        tvOptions[3] = findViewById(R.id.tvOption4);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) topic = "general";

        startNewQuiz();

        for (int i = 0; i < 4; i++) {
            final int index = i;
            cardOptions[i].setOnClickListener(v -> selectOption(index));
        }

        btnNextQuiz.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) score++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResultDialog();
            }
        });

        showQuestion();
    }

    private void startNewQuiz() {
        List<Question> pool = getQuestionsForTopic(topic);
        Collections.shuffle(pool);
        questions = pool.subList(0, Math.min(pool.size(), 5));
        Collections.shuffle(questions);
        currentQuestion = 0;
        selectedOption = -1;
        score = 0;
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);

        tvQuizProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvQuizQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) {
                displayedCorrectIndex = i;
            }
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00")); // highlight selected
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResultDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Quiz Completed!")
                .setMessage("You scored " + score + " out of " + questions.size() + "!")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> {
                    startNewQuiz();
                    showQuestion();
                })
                .setNegativeButton("Cancel", (dialog, which) -> finish())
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
                list.add(new Question("What can disrupt your sleep?", new String[]{"Blue light from screens", "Cool, dark room", "Relaxing music", "Bedtime routine"}, 0));
                break;
            case "breathing":
                list.add(new Question("What is 'box breathing'?", new String[]{"Inhale, hold, exhale, hold for equal counts", "Rapid shallow breaths", "Breathing through one nostril", "No breathing"}, 0));
                list.add(new Question("Breathing exercises help to:", new String[]{"Reduce stress", "Increase stress", "Raise blood pressure", "None of these"}, 0));
                list.add(new Question("Which is a common breathing exercise?", new String[]{"4-7-8 Breathing", "2-2-2 Breathing", "5-10-5 Breathing", "None"}, 0));
                list.add(new Question("Deep breathing can help:", new String[]{"Calm anxiety", "Cause insomnia", "Increase anger", "None"}, 0));
                list.add(new Question("Babies naturally breathe with:", new String[]{"Their bellies", "Their chest", "Holding breath", "One nostril"}, 0));
                break;
            case "meditation":
                list.add(new Question("Meditation primarily helps with:", new String[]{"Mindfulness and focus", "Sleepwalking", "Running", "Cooking"}, 0));
                list.add(new Question("Which is a meditation technique?", new String[]{"Loving-kindness", "Arm wrestling", "Binge eating", "Multitasking"}, 0));
                list.add(new Question("How long can you meditate to benefit?", new String[]{"Even a few minutes", "Only hours", "Seconds", "Never"}, 0));
                list.add(new Question("Meditation can help reduce:", new String[]{"Stress", "Height", "Foot size", "None"}, 0));
                list.add(new Question("Which activity is NOT meditation?", new String[]{"Watching TV", "Mindfulness", "Body scan", "Guided meditation"}, 0));
                break;
            case "journaling":
                list.add(new Question("Journaling can help with:", new String[]{"Emotional clarity", "Losing height", "Growing taller", "Forgetting memories"}, 0));
                list.add(new Question("Which is a journaling method?", new String[]{"Gratitude journaling", "Shoe collecting", "Cloud watching", "Running"}, 0));
                list.add(new Question("Journaling is typically done:", new String[]{"On paper or digital", "By shouting", "By dancing", "With your feet"}, 0));
                list.add(new Question("Journaling can reduce:", new String[]{"Anxiety", "Hunger", "Shoes", "Water"}, 0));
                list.add(new Question("Famous thinkers who journaled include:", new String[]{"Da Vinci", "Spiderman", "Superman", "Hulk"}, 0));
                break;
            case "gratitude":
                list.add(new Question("Practicing gratitude can:", new String[]{"Increase happiness", "Decrease happiness", "Cause headaches", "Make you hungry"}, 0));
                list.add(new Question("Which is a gratitude practice?", new String[]{"Thank-you notes", "Skipping meals", "Staying angry", "Ignoring people"}, 0));
                list.add(new Question("Gratitude is linked to:", new String[]{"Better health", "Bad health", "No effect", "Always sadness"}, 0));
                list.add(new Question("Which phrase expresses gratitude?", new String[]{"Thank you", "Move!", "Too bad", "Go away"}, 0));
                list.add(new Question("Sharing gratitude can:", new String[]{"Be contagious", "Be harmful", "Be boring", "Be illegal"}, 0));
                break;
            case "visualization":
                list.add(new Question("Visualization involves:", new String[]{"Imagining positive outcomes", "Negative thinking", "Ignoring goals", "None"}, 0));
                list.add(new Question("A vision board is used for:", new String[]{"Visualizing dreams", "Cooking", "Running", "Sleeping"}, 0));
                list.add(new Question("Who uses visualization?", new String[]{"Athletes", "Only teachers", "Only kids", "No one"}, 0));
                list.add(new Question("Visualization can help with:", new String[]{"Motivation", "Laziness", "Confusion", "None"}, 0));
                list.add(new Question("Visualization is also called:", new String[]{"Guided imagery", "Guided running", "Guided eating", "Guided sleeping"}, 0));
                break;
            default:
                // World Wonders default
                list.add(new Question("Which wonder is located in Brazil?", new String[]{"Christ the Redeemer", "Great Wall of China", "Taj Mahal", "Petra"}, 0));
                list.add(new Question("What is the only Ancient Wonder of the World still largely intact?", new String[]{"Great Pyramid of Giza", "Colossus of Rhodes", "Hanging Gardens of Babylon", "Temple of Artemis"}, 0));
                list.add(new Question("Which modern wonder is found in India?", new String[]{"Taj Mahal", "Chichen Itza", "Christ the Redeemer", "Petra"}, 0));
                list.add(new Question("Which city is home to the Colosseum, a world wonder?", new String[]{"Rome", "Athens", "Istanbul", "Paris"}, 0));
                list.add(new Question("Where is Machu Picchu located?", new String[]{"Peru", "Mexico", "Brazil", "Egypt"}, 0));
                // Add more if needed
        }
        return list;
    }
}