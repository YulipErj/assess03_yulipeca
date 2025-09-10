package com.example.assess03_yulipeca;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    TextView tvGreeting, tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreeting = findViewById(R.id.tvGreeting);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        String name = getIntent().getStringExtra("name");
        String birthdate = getIntent().getStringExtra("birthdate");
        String gender = getIntent().getStringExtra("gender");

        String prefix = "";
        if (gender != null) {
            if (gender.equalsIgnoreCase("male")) {
                prefix = "Mr.";
            } else if (gender.equalsIgnoreCase("female")) {
                prefix = "Ms.";
            }
        }

        if (name == null) name = "";
        tvGreeting.setText("Hi " + prefix + " " + name);

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date dob = sdf.parse(birthdate);
            if (dob == null) {
                tvAge.setText("Invalid birthdate (use MM/dd/yyyy)");
            } else {
                Calendar dobCal = Calendar.getInstance();
                dobCal.setTime(dob);
                Calendar today = Calendar.getInstance();
                int age = today.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR);
                if (today.get(Calendar.DAY_OF_YEAR) < dobCal.get(Calendar.DAY_OF_YEAR)) {
                    age--;
                }
                tvAge.setText("Your Age is: " + age);
            }
        } catch (ParseException e) {
            tvAge.setText("Invalid birthdate (use MM/dd/yyyy)");
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
