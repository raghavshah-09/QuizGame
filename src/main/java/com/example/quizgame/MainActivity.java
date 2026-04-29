package com.example.quizgame;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    TextView questionText;
    RadioGroup radioGroup;
    RadioButton option1, option2, option3, option4;
    Button nextButton;

    String[][] questions = {
            {"1. Which language is used for Android App Development?", "Java", "Python", "C++", "HTML"},
            {"2. Which company developed Java?", "Microsoft", "Sun Microsystems", "Google", "Apple"},
            {"3. What does JVM stand for?", "Java Virtual Machine", "Java Variable Method", "Joint Virtual Machine", "Java Verified Machine"},
            {"4. Which symbol ends a statement in Java?", ".", ":", ";", ","},
            {"5. Which keyword is used to inherit a class in Java?", "this", "super", "extends", "implements"}
    };

    int[] answers = {1, 2, 1, 3, 3};

    int currentQuestion = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        radioGroup = findViewById(R.id.radioGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextButton = findViewById(R.id.nextButton);

        loadQuestion();

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer();
            }
        });
    }

    void loadQuestion() {
        if (currentQuestion < questions.length) {
            questionText.setText(questions[currentQuestion][0]);
            option1.setText(questions[currentQuestion][1]);
            option2.setText(questions[currentQuestion][2]);
            option3.setText(questions[currentQuestion][3]);
            option4.setText(questions[currentQuestion][4]);
            radioGroup.clearCheck();
        } else {
            showResult();
        }
    }

    void checkAnswer() {
        int selectedId = radioGroup.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedAnswer = 0;

        if (selectedId == R.id.option1) selectedAnswer = 1;
        if (selectedId == R.id.option2) selectedAnswer = 2;
        if (selectedId == R.id.option3) selectedAnswer = 3;
        if (selectedId == R.id.option4) selectedAnswer = 4;

        if (selectedAnswer == answers[currentQuestion]) {
            score++;
        }

        currentQuestion++;
        loadQuestion();
    }

    void showResult() {
        new AlertDialog.Builder(this)
                .setTitle("Quiz Finished")
                .setMessage("Your Score: " + score + "/" + questions.length)
                .setCancelable(false)
                .setPositiveButton("Exit", (dialogInterface, i) -> finish())
                .show();
    }
}