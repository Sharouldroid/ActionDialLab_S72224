package com.example.actiondiallab;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial, btnPolice, btnAmbulance, btnFire;


    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        //new button add
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);

        btnDial.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String phoneNumber = etPhone.getText().toString().trim();

                //task 1 modification
                //check if empty, then set default to 999
                if (phoneNumber.isEmpty()){
                    phoneNumber = "999";
                    //Toast. makeText(MainActivity.this,"Please enter a phone number",Toast.LENGTH_SHORT).show();

                    Toast. makeText(MainActivity.this,"No Number entered. Dialing 999...",Toast.LENGTH_SHORT).show();
                    //return;
                }//task 2 check for '0' prefix
                else if(phoneNumber.startsWith("0")){
                    //remove the leading '0' (index 0) and add '+60'
                    phoneNumber = "+60" + phoneNumber.substring(1);
                }
                Intent dialIntent = new Intent(Intent.ACTION_DIAL);
                dialIntent.setData(Uri.parse("tel:" + phoneNumber));

                startActivity(dialIntent);
            }
        });
        // 2. Logic for Emergency Buttons
        btnPolice.setOnClickListener(v -> dialNumber("999"));
        btnAmbulance.setOnClickListener(v -> dialNumber("991"));
        btnFire.setOnClickListener(v -> dialNumber("994"));
    }
    private void dialNumber(String number) {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse("tel:" + number));
        startActivity(dialIntent);
    }
}