package com.example.currencyconverter;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerCountry;
    Spinner spinnertoCountry;
    EditText editTextAmount;
    TextView textViewConvertedCurrency;
    Button buttonConvert;

    HashMap<String, Double> conversionRates;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCountry = findViewById(R.id.spinner_country);
        spinnertoCountry = findViewById(R.id.spinner_toCountry);
        editTextAmount = findViewById(R.id.editTextAmount);
        textViewConvertedCurrency = findViewById(R.id.editTextText2);
        buttonConvert = findViewById(R.id.button);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.Country, android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCountry.setAdapter(adapter);

        ArrayAdapter<CharSequence> adapter1 = ArrayAdapter.createFromResource(
                this, R.array.toCountry, android.R.layout.simple_spinner_item
        );
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnertoCountry.setAdapter(adapter1);

        conversionRates = new HashMap<>();
        conversionRates.put("USD(USA)", 1.0);
        conversionRates.put("INR(INDIA)", 83.13);
        conversionRates.put("AUD(AUSTRALIA)", 1.49);
        conversionRates.put("BRL(BRAZIL)", 5.26);
        conversionRates.put("BGL(BULGARIA)", 1.79);
        conversionRates.put("CAD(CANADA)", 1.35);
        conversionRates.put("CNY(CHINA)", 7.31);
        conversionRates.put("HRK(CROATIA)", 7.10);
        conversionRates.put("EUR(EUROZONE)", 0.92);
        conversionRates.put("JPY(JAPAN)", 146.15);

        buttonConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String amountStr = editTextAmount.getText().toString().trim();

                if (amountStr.isEmpty()) {
                    textViewConvertedCurrency.setText("Invalid Amount");
                    return;
                }

                try {
                    amountStr = amountStr.replace(",", ".");
                    double amount = Double.parseDouble(amountStr);

                    String fromCurrency = spinnerCountry.getSelectedItem().toString();
                    String toCurrency = spinnertoCountry.getSelectedItem().toString();

                    Log.d("MainActivity", "From Currency: " + fromCurrency);
                    Log.d("MainActivity", "To Currency: " + toCurrency);
                    Log.d("MainActivity", "Amount: " + amount);

                    if (conversionRates.containsKey(fromCurrency) && conversionRates.containsKey(toCurrency)) {
                        double fromRate = conversionRates.get(fromCurrency);
                        double toRate = conversionRates.get(toCurrency);

                        double convertedAmount = (amount / fromRate) * toRate;
                        String result = String.format("Converted Currency: %.2f %s", convertedAmount, toCurrency.substring(0, 3));
                        textViewConvertedCurrency.setText(result);
                    } else {
                        textViewConvertedCurrency.setText("Conversion Error");
                    }
                } catch (NumberFormatException e) {
                    textViewConvertedCurrency.setText("Invalid Amount");
                }
            }
        });
    }
}
