package com.example.fooddeleveryapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ButtonActivityone extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_button_activityone);

        RecyclerView recyclerView = findViewById(R.id.recycleone);
        List<userdatatwo> userlist = new ArrayList<>();

        // 🔹 Restaurant 1
        List<Integer> images1 = new ArrayList<>();
        images1.add(R.drawable.pizza_1);
        images1.add(R.drawable.pizza_2);
        images1.add(R.drawable.pizza_3);
        images1.add(R.drawable.pizza_4);

        userlist.add(new userdatatwo(
                images1,
                "pizza corner",
                "4.4",
                "20-25 mins | 1.9Km",
                "Frequently Reordered",
                "Flat 50% OFF"
        ));

        // 🔹 Restaurant 2
        List<Integer> images2 = new ArrayList<>();
        images2.add(R.drawable.cake_1);
        images2.add(R.drawable.cake_2);
        images2.add(R.drawable.cake_3);
        images2.add(R.drawable.cake_4);


        userlist.add(new userdatatwo(
                images2,
                "Cake Bekari",
                "4.2",
                "15-20 mins | 2.5Km",
                "Top Rated",
                "Free Delivery"
        ));

        // 🔹 Restaurant 3
        List<Integer> images3 = new ArrayList<>();
        images3.add(R.drawable.burger_1);
        images3.add(R.drawable.burger_2);
        images3.add(R.drawable.burger_3);
        images3.add(R.drawable.burger_4);

        userlist.add(new userdatatwo(
                images3,
                "Burgar Corner",
                "4.6",
                "30-35 mins | 3.1Km",
                "Popular Choice",
                "Buy 1 Get 1 Free"
        ));

        List<Integer> images4 = new ArrayList<>();
        images4.add(R.drawable.sweets_1);
        images4.add(R.drawable.sweets_2);
        images4.add(R.drawable.sweets_3);
        images4.add(R.drawable.sweets_4);

        userlist.add(new userdatatwo(
                images4,
                "Sweets shop",
                "4.6",
                "30-35 mins | 3.1Km",
                "Popular Choice",
                "Buy 1 Get 1 Free"
        ));

        List<Integer> images5 = new ArrayList<>();
        images5.add(R.drawable.sandwich);
        images5.add(R.drawable.snadwich_1);
        images5.add(R.drawable.sandwich_3);
        images5.add(R.drawable.sandwich);

        userlist.add(new userdatatwo(
                images5,
                "sandwich Corner",
                "4.6",
                "30-35 mins | 3.1Km",
                "Popular Choice",
                "Buy 1 Get 1 Free"
        ));

        List<Integer> images6 = new ArrayList<>();
        images6.add(R.drawable.momos_1);
        images6.add(R.drawable.momos_2);
        images6.add(R.drawable.momos_3);
        images6.add(R.drawable.moos_4);

        userlist.add(new userdatatwo(
                images6,
                "momose Corner",
                "4.6",
                "30-35 mins | 3.1Km",
                "Popular Choice",
                "Buy 1 Get 1 Free"
        ));

        List<Integer> images7 = new ArrayList<>();
        images7.add(R.drawable.biryani);
        images7.add(R.drawable.biryani_2);
        images7.add(R.drawable.biryani_3);
        images7.add(R.drawable.biryani_1);

        userlist.add(new userdatatwo(
                images7,
                "biryani house",
                "4.6",
                "30-35 mins | 3.1Km",
                "Popular Choice",
                "Buy 1 Get 1 Free"
        ));






        // RecyclerView Setup
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        useradaptertwo adapter = new useradaptertwo(userlist);
        recyclerView.setAdapter(adapter);

        // EdgeToEdge UI setup
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
