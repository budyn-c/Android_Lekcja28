package com.example.autocompletetextview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteCountry;
    private AutoCompleteTextView autoCompleteName;
    private MultiAutoCompleteTextView multiAutoComplete;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteCountry = findViewById(R.id.autoCompleteCountry);
        autoCompleteName = findViewById(R.id.autoCompleteName);
        multiAutoComplete = findViewById(R.id.multiAutoComplete);
        btnConfirm = findViewById(R.id.btnConfirm);

        // Zadanie 1 – lista w kodzie
        String[] countries = {
                "Polska", "Niemcy", "Czechy", "Słowacja",
                "Francja", "Hiszpania", "Włochy", "Wielka Brytania"
        };
        ArrayAdapter<String> adapterCountries = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                countries
        );

        autoCompleteCountry.setAdapter(adapterCountries);

        // Zadanie 5 – reakcja na kliknięcie podpowiedzi
        autoCompleteCountry.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano z listy: " + selected,
                        Toast.LENGTH_SHORT).show();
            }
        });
        // Zadanie 3 – imiona z strings.xml
        String[] names = getResources().getStringArray(R.array.names_array);

        ArrayAdapter<String> adapterNames = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                names
        );

        autoCompleteName.setAdapter(adapterNames);

        // Zadanie 4– MultiAutoCompleteTextView
        ArrayAdapter<String> adapterMulti = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                countries
        );


        multiAutoComplete.setAdapter(adapterMulti);
        multiAutoComplete.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());
        // Przycisk potwierdzający wybór kraju
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedCountry = autoCompleteCountry.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedCountry,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
};
