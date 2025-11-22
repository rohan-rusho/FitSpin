package com.picklesfox.thumbnailmaker;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory;
    private AppCompatButton btnSpin, btnCopyChallenge, btnShareChallenge, btnResetChallenge;
    private CardView resultCardFitSpin;
    private TextView textChallengeResult;
    private String challengeResult = "";

    private final String[] categories = {"Abs", "Arms", "Legs"};
    private final String[][] challenges = {
            { // Abs
                    "Do 20 sit-ups",
                    "Hold a 30s plank",
                    "Perform 15 V-ups",
                    "Do 20 Russian twists",
                    "Hold a 15s hollow hold",
                    "Complete 10 leg raises"
            },
            { // Arms
                    "Do 15 push-ups",
                    "Complete 20 tricep dips",
                    "Do 30 seconds of arm circles",
                    "Perform 10 diamond push-ups",
                    "Do 20 chair dips",
                    "Hold a plank for 30s"
            },
            { // Legs
                    "Do 20 squats",
                    "Lunge 15 times per leg",
                    "Do 15 jump squats",
                    "Hold a wall sit for 45 seconds",
                    "Perform 20 calf raises",
                    "Do 10 burpees"
            }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSpin = findViewById(R.id.btnSpin);
        btnCopyChallenge = findViewById(R.id.btnCopyChallenge);
        btnShareChallenge = findViewById(R.id.btnShareChallenge);
        btnResetChallenge = findViewById(R.id.btnResetChallenge);
        resultCardFitSpin = findViewById(R.id.resultCardFitSpin);
        textChallengeResult = findViewById(R.id.textChallengeResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        btnSpin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinChallenge();
            }
        });

        btnCopyChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyChallenge();
            }
        });

        btnShareChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareChallenge();
            }
        });

        btnResetChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetChallenge();
            }
        });
    }

    private void spinChallenge() {
        int category = spinnerCategory.getSelectedItemPosition();
        Random random = new Random();
        String challenge = challenges[category][random.nextInt(challenges[category].length)];
        challengeResult = challenge;
        textChallengeResult.setText(challenge);
        resultCardFitSpin.setVisibility(View.VISIBLE);
    }

    private void copyChallenge() {
        if (challengeResult.isEmpty()) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FitSpin Challenge", challengeResult);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareChallenge() {
        if (challengeResult.isEmpty()) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, challengeResult + " (via FitSpin!)");
        startActivity(Intent.createChooser(shareIntent, "Share FitSpin Challenge"));
    }

    private void resetChallenge() {
        spinnerCategory.setSelection(0);
        challengeResult = "";
        textChallengeResult.setText("Your challenge will appear here!");
        resultCardFitSpin.setVisibility(View.GONE);
    }
}