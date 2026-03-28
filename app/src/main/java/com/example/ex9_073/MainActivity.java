package com.example.ex9_073;

import android.os.Bundle;

import android.view.View;

import android.widget.Button;


import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {


    Button btnEmergency;


    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);


        btnEmergency = findViewById(R.id.btnEmergency);


        btnEmergency.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View view) {


                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

                builder.setTitle(" EMERGENCY!");

                builder.setMessage("This is an emergency alert!\nPlease take immediate action!");


                builder.setCancelable(false);


                builder.setPositiveButton("OK SURE", (dialog, which) -> {

                    dialog.dismiss();

                });


                builder.setNegativeButton("IGNORE THIS", (dialog, which) -> {

                    dialog.dismiss();

                });


                builder.show();

            }

        });

    }

}