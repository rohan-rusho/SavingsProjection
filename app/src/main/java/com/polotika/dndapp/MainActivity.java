package com.polotika.dndapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editMonthlySaving, editMonths;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editMonthlySaving = findViewById(R.id.editMonthlySaving);
        editMonths = findViewById(R.id.editMonths);
        textResult = findViewById(R.id.textSavingsResult);
        btnCopy = findViewById(R.id.btnCopySavings);
        btnShare = findViewById(R.id.btnShareSavings);

        findViewById(R.id.btnCalculateSavings).setOnClickListener(v -> calculateSavings());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetSavings).setOnClickListener(v -> reset());
    }

    private void calculateSavings() {
        String savingStr = editMonthlySaving.getText().toString().trim();
        String monthsStr = editMonths.getText().toString().trim();

        if (savingStr.isEmpty() || monthsStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double monthlySaving = Double.parseDouble(savingStr);
        int months = Integer.parseInt(monthsStr);

        if (monthlySaving <= 0 || months <= 0) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalSavings = monthlySaving * months;
        double avgPerMonth = totalSavings / months;
        double avgPerDay = totalSavings / (months * 30.0);

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Total savings: " + df.format(totalSavings) + "\n" +
                        "Average per month: " + df.format(avgPerMonth) + "\n" +
                        "Average per day: " + df.format(avgPerDay);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("SavingsProjection", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editMonthlySaving.setText("");
        editMonths.setText("");
        textResult.setText("Savings result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
