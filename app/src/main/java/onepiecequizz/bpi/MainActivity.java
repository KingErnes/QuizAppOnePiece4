package onepiecequizz.bpi;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView Question;
    TextView Answer;
    Button AnsA, AnsB, AnsC, AnsD;
    Button SubM;

    int score = 0;
    int currentQuestionIndex = 0;
    String selectedAnswer = "";
    int totalQuestions = QuestionAnswer.questions.length;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Question = findViewById(R.id.Question);
        Answer = findViewById(R.id.Answer);
        AnsA = findViewById(R.id.AnsA);
        AnsB = findViewById(R.id.AnsB);
        AnsC = findViewById(R.id.AnsC);
        AnsD = findViewById(R.id.AnsD);
        SubM = findViewById(R.id.subM);

        AnsA.setOnClickListener(this);
        AnsB.setOnClickListener(this);
        AnsC.setOnClickListener(this);
        AnsD.setOnClickListener(this);
        SubM.setOnClickListener(this);

        loadNewQuestion();
    }

    @Override
    public void onClick(View view) {
        Button clickedButton = (Button) view;

        if (clickedButton.getId() == R.id.subM) {
            // Block submission if nothing is selected
            if (selectedAnswer.isEmpty()) {
                Toast.makeText(this, "Please select an answer first!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check if correct
            if (selectedAnswer.equals(QuestionAnswer.correctAnswers[currentQuestionIndex])) {
                score++;
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Incorrect!", Toast.LENGTH_SHORT).show();
            }

            // Move to next question after a 1-second delay
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    currentQuestionIndex++;
                    loadNewQuestion();
                }
            }, 1000);

        } else {

            resetButtonBackgrounds();


            clickedButton.setBackgroundColor(Color.LTGRAY);


            selectedAnswer = clickedButton.getText().toString();
        }
    }

    void loadNewQuestion() {
        if (currentQuestionIndex == totalQuestions) {
            finishQuiz();
            return;
        }


        resetButtonBackgrounds();

        Question.setText(QuestionAnswer.questions[currentQuestionIndex]);
        AnsA.setText(QuestionAnswer.choices[currentQuestionIndex][0]);
        AnsB.setText(QuestionAnswer.choices[currentQuestionIndex][1]);
        AnsC.setText(QuestionAnswer.choices[currentQuestionIndex][2]);
        AnsD.setText(QuestionAnswer.choices[currentQuestionIndex][3]);

        selectedAnswer = "";
    }


    void resetButtonBackgrounds() {
        AnsA.setBackgroundColor(Color.WHITE);
        AnsB.setBackgroundColor(Color.WHITE);
        AnsC.setBackgroundColor(Color.WHITE);
        AnsD.setBackgroundColor(Color.WHITE);
    }

    void finishQuiz() {
        Intent intent = new Intent(MainActivity.this, ScoreActivity.class);
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL", totalQuestions);
        startActivity(intent);
        finish();
    }

    void restartQuiz() {
        score = 0;
        currentQuestionIndex = 0;
        loadNewQuestion();
    }
}