package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tipcalculatorapp.databinding.ActivityMainBinding;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        binding.etBillAmount.addTextChangedListener(textWatcher);
        binding.etTipPercent.addTextChangedListener(textWatcher);

        binding.switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        // Initial calculation
        calculateTip();
    }

    private void calculateTip() {
        String billString = binding.etBillAmount.getText().toString();
        String percentString = binding.etTipPercent.getText().toString();

        double billAmount = 0.0;
        try {
            if (!billString.isEmpty()) {
                billAmount = Double.parseDouble(billString);
            }
        } catch (NumberFormatException e) {
            billAmount = 0.0;
        }

        double tipPercent = 15.0;
        try {
            if (!percentString.isEmpty()) {
                tipPercent = Double.parseDouble(percentString);
            }
        } catch (NumberFormatException e) {
            tipPercent = 0.0;
        }

        double tip = billAmount * (tipPercent / 100.0);

        if (binding.switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
        String formattedTip = currencyFormat.format(tip);

        binding.tvTipAmount.setText(getString(R.string.tip_amount_format, formattedTip));
    }
}
