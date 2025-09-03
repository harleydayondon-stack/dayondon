package com.example.mycalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvInput;
    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInput = findViewById(R.id.tvInput);
    }


    public void onNumberClick(View view) {
        Button button = (Button) view;
        String number = button.getText().toString();

        if (isNewOperation) {
            tvInput.setText(number);
            isNewOperation = false;
        } else {
            tvInput.append(number);
        }
    }


    public void onOperatorClick(View view) {
        Button button = (Button) view;
        operator = button.getText().toString();
        firstNumber = Double.parseDouble(tvInput.getText().toString());
        isNewOperation = true;
    }


    public void onEqualClick(View view) {
        double secondNumber = Double.parseDouble(tvInput.getText().toString());
        double result = 0;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "-": result = firstNumber - secondNumber; break;
            case "*": result = firstNumber * secondNumber; break;
            case "/":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    tvInput.setText("Error");
                    return;
                }
                break;
        }
        if (result == (int) result) {
            tvInput.setText(String.valueOf((int) result));
        } else {
            tvInput.setText(String.valueOf(result));
        }

        isNewOperation = true;
    }
    }


