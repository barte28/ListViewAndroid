package com.example.listview;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    ArrayList<Integer> liczbyWylosowaneArrayList;
    ArrayAdapter<Integer> arrayAdapter;
    ListView listViewLiczby;
    EditText editTextNumber;
    Button button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumber = findViewById(R.id.editTextNumber);
        button = findViewById(R.id.button);
        listViewLiczby = findViewById(R.id.listView);
        liczbyWylosowaneArrayList = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            liczbyWylosowaneArrayList.add(random.nextInt(101));
        }

        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,liczbyWylosowaneArrayList);
        listViewLiczby.setAdapter(arrayAdapter);

        listViewLiczby.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                view.setBackgroundColor(Color.GRAY);
                TextView textView = (TextView) view;
                if(textView.getPaintFlags() != Paint.STRIKE_THRU_TEXT_FLAG){
                    textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                }
                else{
                    textView.setPaintFlags(Paint.ANTI_ALIAS_FLAG);
                }
            }
        });

        listViewLiczby.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                liczbyWylosowaneArrayList.remove(i);
                arrayAdapter.notifyDataSetChanged();
                return false;
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int liczba = Integer.parseInt(editTextNumber.getText().toString());
                liczbyWylosowaneArrayList.add(liczba);
                arrayAdapter.notifyDataSetChanged();
            }
        });
    }
}