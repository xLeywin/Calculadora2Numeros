package com.example.aula2;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText firstNumber, secondNumber;
    private TextView resultText;

    private Button plusButton, lessButton, timesButton, divideButton, resultButton;

    private Button lastSelectedButton = null;

    private String currentOperatorId = "none", currentOperatorValue = "none"; // Starts with no operator

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        firstNumber = findViewById(R.id.FirstNumberInput);
        secondNumber = findViewById(R.id.SecondNumberInput);

        resultText = findViewById(R.id.ResultLabel);

        plusButton = findViewById(R.id.PlusButton);
        lessButton = findViewById(R.id.LessButton);
        timesButton = findViewById(R.id.TimesButton);
        divideButton = findViewById(R.id.DivideButton);
        resultButton = findViewById(R.id.ResultButton);

        // Add listener to operator buttons
        plusButton.setOnClickListener(this);
        lessButton.setOnClickListener(this);
        timesButton.setOnClickListener(this);
        divideButton.setOnClickListener(this);
    }

    @SuppressLint("DefaultLocale")
    public void CalculateResult(View view){
        try{
            double firstNumberValue = Double.parseDouble(firstNumber.getText().toString());
            double secondNumberValue = Double.parseDouble(secondNumber.getText().toString());

            double calculus = 0;

            if(Objects.equals(currentOperatorId, "PlusButton")){
                calculus = firstNumberValue + secondNumberValue;
            } else if (Objects.equals(currentOperatorId, "LessButton")){
                calculus = firstNumberValue - secondNumberValue;
            } else if (Objects.equals(currentOperatorId, "DivideButton")){
                calculus = firstNumberValue / secondNumberValue;
            } else {
                calculus = firstNumberValue * secondNumberValue;
            }

            if(Objects.equals(currentOperatorId, "none")){
                resultText.setTextColor(Color.parseColor("#FFC90E"));
                resultText.setText("Selecione um operador.");
            }else {
                resultText.setTextColor(Color.parseColor("#000000"));
                resultText.setText(String.format("%.2f %s %.2f = %.2f", firstNumberValue, currentOperatorValue,secondNumberValue, calculus));
            }
        }
        catch (NumberFormatException e){
            resultText.setTextColor(Color.parseColor("#FF0000"));
            resultText.setText("Número inválido.");
        }
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();
        currentOperatorId = view.getResources().getResourceEntryName(id); // Id by default (from R) is an int so it need to be transformed into String

        // Reset last button color
        if (lastSelectedButton != null) {
            lastSelectedButton.setTextColor(Color.WHITE);
        }

        // Focus clicked button
        Button clickedButton = (Button) view;
        clickedButton.setTextColor(Color.parseColor("#2A0335"));
        lastSelectedButton = clickedButton;

        setOperatorValue(view);
    }

    public void setOperatorValue(View view) {
        Button button = (Button) view;
        currentOperatorValue = button.getText().toString();
    }
}