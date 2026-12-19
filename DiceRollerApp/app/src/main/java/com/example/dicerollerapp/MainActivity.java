package com.example.dicerollerapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImageView;
    private TextView resultTextView;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImageView = findViewById(R.id.diceImageView);
        resultTextView = findViewById(R.id.resultTextView);
        MaterialButton rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int randomNumber = random.nextInt(6) + 1;
        int drawableResId;
        switch (randomNumber) {
            case 1:
                drawableResId = R.drawable.dice_1;
                break;
            case 2:
                drawableResId = R.drawable.dice_2;
                break;
            case 3:
                drawableResId = R.drawable.dice_3;
                break;
            case 4:
                drawableResId = R.drawable.dice_4;
                break;
            case 5:
                drawableResId = R.drawable.dice_5;
                break;
            case 6:
            default:
                drawableResId = R.drawable.dice_6;
                break;
        }
        diceImageView.setImageResource(drawableResId);
        diceImageView.setContentDescription(getString(R.string.dice_image_description, randomNumber));
        resultTextView.setText(getString(R.string.rolled_text, randomNumber));
    }
}
