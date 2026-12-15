package com.example.cognifyztask5;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView studentListView;
    ArrayList<String> students;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        studentListView = findViewById(R.id.studentListView);

        // Predefined student data
        students = new ArrayList<>();

        students.add("Aman Raj");
        students.add("Rahul Kumar");
        students.add("Rohit Sharma");
        students.add("Priya Singh");
        students.add("Ankit Verma");
        students.add("Neha Kumari");
        students.add("Vikas Kumar");
        students.add("Pooja Singh");

        // Adapter to display data
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        students
                );

        studentListView.setAdapter(adapter);

        // Handle item click
        studentListView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    String selectedStudent = students.get(position);

                    Toast.makeText(
                            MainActivity.this,
                            "Selected: " + selectedStudent,
                            Toast.LENGTH_SHORT
                    ).show();
                });
    }
}