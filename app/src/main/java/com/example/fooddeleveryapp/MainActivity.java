package com.example.fooddeleveryapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    EditText username,useremail,userphonenumber,userpassword,userconfurmpassword;
    Button signupbtn;
    FirebaseFirestore userdata;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        FirebaseApp.initializeApp(this);
        userdata = FirebaseFirestore.getInstance();

        username = findViewById(R.id.uname);
        useremail = findViewById(R.id.uemail);
        userphonenumber = findViewById(R.id.unumber);
        userpassword = findViewById(R.id.upassword);
        userconfurmpassword = findViewById(R.id.uconfurmpassword);
        signupbtn = findViewById(R.id.signup);



        signupbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputuname = username.getText().toString().trim();
                String inputuemail = useremail.getText().toString().trim();
                String inputunumber = userphonenumber.getText().toString().trim();
                String inputupassword = userpassword.getText().toString().trim();
                String inputconfurmpassword = userconfurmpassword.getText().toString().trim();

                if (inputuname.isEmpty() || inputuemail.isEmpty() || inputunumber.isEmpty() || inputupassword.isEmpty() || inputconfurmpassword.isEmpty()){
                    Toast.makeText(MainActivity.this, "pleas all value filed", Toast.LENGTH_SHORT).show();
                }
                Map<String,Object> submitdata = new HashMap<>();
                submitdata.put("username",inputuname);
                submitdata.put("useremail", inputuemail);
                submitdata.put("userphonenumber",inputunumber);
                submitdata.put("userpassword",inputupassword);
                submitdata.put("userconfurmpassword",inputconfurmpassword);
                userdata.collection("submitdata")
                        .add(submitdata)
                        .addOnSuccessListener(DocumentReference->{
                            Toast.makeText(MainActivity.this, "Signup Sucessfully", Toast.LENGTH_SHORT).show();
                        })
                        .addOnFailureListener(e->{
                            Toast.makeText(MainActivity.this, "some error", Toast.LENGTH_SHORT).show();
                        });
                cleardata();

                Intent intent = new Intent(MainActivity.this,FDtwoActivity.class);
                startActivity(intent);

            }
            private void cleardata(){
                username.setText("");
                useremail.setText("");
                userphonenumber.setText("");
                userpassword.setText("");
                userconfurmpassword.setText("");

            }


        });


    }
}