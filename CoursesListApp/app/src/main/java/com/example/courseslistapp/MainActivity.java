package com.example.courseslistapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Topic> topics = new ArrayList<>();
        topics.add(new Topic("Architecture", 45, R.drawable.ic_course_architecture));
        topics.add(new Topic("Programming", 120, R.drawable.ic_course_programming));
        topics.add(new Topic("Design", 85, R.drawable.ic_course_design));
        topics.add(new Topic("Photography", 64, R.drawable.ic_course_photography));
        topics.add(new Topic("Business", 72, R.drawable.ic_course_business));
        topics.add(new Topic("Music", 53, R.drawable.ic_course_music));
        topics.add(new Topic("Culinary", 90, R.drawable.ic_course_culinary));
        topics.add(new Topic("Film", 110, R.drawable.ic_course_film));
        topics.add(new Topic("Science", 88, R.drawable.ic_course_science));
        topics.add(new Topic("Crafts", 40, R.drawable.ic_course_crafts));
        topics.add(new Topic("Gaming", 60, R.drawable.ic_course_gaming));
        topics.add(new Topic("Languages", 95, R.drawable.ic_course_languages));

        TopicAdapter adapter = new TopicAdapter(topics);
        recyclerView.setAdapter(adapter);
    }
}
