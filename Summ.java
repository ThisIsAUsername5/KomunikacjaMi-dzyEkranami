package com.example.komunikacja;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Summ extends AppCompatActivity {

    private TextView CusName;
    private TextView SizeSumm;
    private TextView CheeseSumm;
    private Button buttSumm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summ);

        CusName = findViewById(R.id.CusName);
        SizeSumm = findViewById(R.id.SizeSumm);
        CheeseSumm = findViewById(R.id.CheeseSumm);
        buttSumm = findViewById(R.id.buttSumm);

        Intent intent = getIntent();
        if (intent != null) {
            String customerName = intent.hasExtra(MainActivity.EXTRA_CUSTOMER_NAME)
                    ? intent.getStringExtra(MainActivity.EXTRA_CUSTOMER_NAME)
                    : "Nie podano";

            String pizzaSize = intent.hasExtra(MainActivity.EXTRA_PIZZA_SIZE)
                    ? intent.getStringExtra(MainActivity.EXTRA_PIZZA_SIZE)
                    : "Nie podano";

            boolean hasExtraCheese = intent.hasExtra(MainActivity.EXTRA_EXTRA_CHEESE)
                    && intent.getBooleanExtra(MainActivity.EXTRA_EXTRA_CHEESE, false);

            CusName.setText("Klient: " + customerName);
            SizeSumm.setText("Rozmiar pizzy: " + pizzaSize);
            CheeseSumm.setText("Dodatkowy ser: " + (hasExtraCheese ? "Tak" : "Nie"));
        }

        buttSumm.setOnClickListener(v -> finish());
    }
}