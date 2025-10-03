package com.example.fooddeleveryapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class FDtwoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fdtwo);

        BottomNavigationView botam = findViewById(R.id.botamnavigation);

        // 🔹 Default fragment set (DeliveryFragment)
        if (savedInstanceState == null) {   // ताकि rotation पर बार-बार replace ना हो
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.frame, new DeliveryFragment())
                    .commit();
            botam.setSelectedItemId(R.id.delevery); // default bottom nav item select
        }

        botam.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            int id = item.getItemId();

            if (id == R.id.delevery) {
                selected = new DeliveryFragment();
            } else if (id == R.id.Dining) {
                selected = new DiningFragment();
            }

            if (selected != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.frame, selected)
                        .commit();
            }
            return true;
        });
    }
}
