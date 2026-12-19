package com.example.affirmationsapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Affirmation> myDataset = new ArrayList<>();
        myDataset.add(new Affirmation(R.string.affirmation_1, R.drawable.affirmation_1));
        myDataset.add(new Affirmation(R.string.affirmation_2, R.drawable.affirmation_2));
        myDataset.add(new Affirmation(R.string.affirmation_3, R.drawable.affirmation_3));
        myDataset.add(new Affirmation(R.string.affirmation_4, R.drawable.affirmation_4));
        myDataset.add(new Affirmation(R.string.affirmation_5, R.drawable.affirmation_5));
        myDataset.add(new Affirmation(R.string.affirmation_6, R.drawable.affirmation_6));
        myDataset.add(new Affirmation(R.string.affirmation_7, R.drawable.affirmation_7));
        myDataset.add(new Affirmation(R.string.affirmation_8, R.drawable.affirmation_8));
        myDataset.add(new Affirmation(R.string.affirmation_9, R.drawable.affirmation_9));
        myDataset.add(new Affirmation(R.string.affirmation_10, R.drawable.affirmation_10));

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AffirmationAdapter(this, myDataset));
        recyclerView.setHasFixedSize(true);
    }
}
