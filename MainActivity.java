package com.example.komunikacja;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_CUSTOMER_NAME = "KLUCZ_NAZWA_KLIENTA";
    public static final String EXTRA_PIZZA_SIZE = "KLUCZ_ROZMIAR_PIZZY";
    public static final String EXTRA_EXTRA_CHEESE = "KLUCZ_DODATKOWY_SER";
    private EditText EditText;
    private RadioGroup Size;
    private CheckBox Cheese;
    private Button butt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText = findViewById(R.id.EditText);
        Size = findViewById(R.id.Size);
        Cheese = findViewById(R.id.Cheese);
        butt = findViewById(R.id.butt);

        butt.setOnClickListener(v -> {
            String customerName = EditText.getText().toString().trim();

            if (customerName.isEmpty()) {
                EditText.setError("Nie podano nazwy Klienta");
                EditText.requestFocus();
                return;
            }

            int selectedId = Size.getCheckedRadioButtonId();
            String pizzaSize = "Mała";
            if (selectedId != -1) {
                RadioButton selectedRadioButton = findViewById(selectedId);
                pizzaSize = selectedRadioButton.getText().toString();
            }

            boolean hasExtraCheese = Cheese.isChecked();

            Intent intent = new Intent(MainActivity.this, Summ.class);
            intent.putExtra(EXTRA_CUSTOMER_NAME, customerName);
            intent.putExtra(EXTRA_PIZZA_SIZE, pizzaSize);
            intent.putExtra(EXTRA_EXTRA_CHEESE, hasExtraCheese);

            startActivity(intent);
        });
    }
}