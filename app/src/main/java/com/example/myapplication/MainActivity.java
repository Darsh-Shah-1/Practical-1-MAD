package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvResult = findViewById(R.id.tvResult);
        EditText etString1 = findViewById(R.id.etString1);
        EditText etString2 = findViewById(R.id.etString2);
        EditText etNewText = findViewById(R.id.etNewText);
        Button btnCompare = findViewById(R.id.btnCompare);
        Button btnChange = findViewById(R.id.btnChange);

        btnCompare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = etString1.getText().toString();
                String s2 = etString2.getText().toString();
                if (s1.equals(s2))
                    tvResult.setText("Equal");
                else
                    tvResult.setText("Not Equal");
            }
        });

        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvResult.setText(etNewText.getText().toString());
            }
        });
    }
}
