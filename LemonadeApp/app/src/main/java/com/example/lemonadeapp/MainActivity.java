package com.example.lemonadeapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int currentStep = 1;
    private int squeezeCount = 0;
    private int squeezeTarget = 0;
    private final Random random = new Random();

    private ImageView ivLemon;
    private TextView tvInstruction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivLemon = findViewById(R.id.iv_lemon);
        tvInstruction = findViewById(R.id.tv_instruction);

        updateUI();

        ivLemon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clickLemonImage();
            }
        });
    }

    private void clickLemonImage() {
        switch (currentStep) {
            case 1:
                // Step 1 -> Step 2: Pick lemon, set random target between 2 and 4
                currentStep = 2;
                squeezeCount = 0;
                squeezeTarget = random.nextInt(3) + 2; // 2, 3, or 4
                break;
            case 2:
                // Step 2: Squeeze lemon until target reached
                squeezeCount++;
                if (squeezeCount >= squeezeTarget) {
                    currentStep = 3;
                }
                break;
            case 3:
                // Step 3 -> Step 4: Drink lemonade
                currentStep = 4;
                break;
            case 4:
                // Step 4 -> Step 1: Restart
                currentStep = 1;
                break;
        }
        updateUI();
    }

    private void updateUI() {
        switch (currentStep) {
            case 1:
                ivLemon.setImageResource(R.drawable.lemon_tree);
                tvInstruction.setText(R.string.instruction_tree);
                break;
            case 2:
                ivLemon.setImageResource(R.drawable.lemon_squeeze);
                tvInstruction.setText(R.string.instruction_squeeze);
                break;
            case 3:
                ivLemon.setImageResource(R.drawable.lemon_drink);
                tvInstruction.setText(R.string.instruction_drink);
                break;
            case 4:
                ivLemon.setImageResource(R.drawable.lemon_restart);
                tvInstruction.setText(R.string.instruction_restart);
                break;
        }
    }
}
