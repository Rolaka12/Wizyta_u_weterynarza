package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView wiek, komunikat;
    private ListView listaGatunkow;
    private EditText daneWlasciciela, celWizyty, czasWizyty;
    private SeekBar suwak;
    private Button przycisk;
    private String[] gatunkiZwierzat = {"Pies", "Kot", "Świnka morska"};
    private String elementWybrany;
    private int wiekZwierzecia;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        wiek = findViewById(R.id.wiek);
        komunikat = findViewById(R.id.komunikat);
        listaGatunkow = findViewById(R.id.lista_gatunkow);
        daneWlasciciela = findViewById(R.id.dane_wlasciciela);
        celWizyty = findViewById(R.id.cel_wizyty);
        czasWizyty = findViewById(R.id.czas_wizyty);
        suwak = findViewById(R.id.suwak);
        przycisk = findViewById(R.id.przycisk);

        //dodanie zwierzat do listy
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, gatunkiZwierzat);
        listaGatunkow.setAdapter(adapter);

        listaGatunkow.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                elementWybrany = listaGatunkow.getItemAtPosition(position).toString();
                if(elementWybrany.equals("Pies")){
                    suwak.setMax(18);
                }else if(elementWybrany.equals("Kot")){
                    suwak.setMax(20);
                }else if(elementWybrany.equals("Świnka morska")){
                    suwak.setMax(9);
                }
            }
        });
        suwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                wiek.setText("Ile ma lat? " + progress);
                wiekZwierzecia = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        przycisk.setOnClickListener(v -> {
            komunikat.setText("Imie i Nazwisko właściciela: " + daneWlasciciela.getText() + ", gatunek zwierzecia: " + elementWybrany + ", wiek zwierzecia: " + wiekZwierzecia + ", cel wizyty: " + celWizyty.getText() + ", czas wizyty: " + czasWizyty.getText());
        });
    }
}