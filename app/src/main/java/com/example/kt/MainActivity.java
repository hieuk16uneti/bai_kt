package com.example.kt;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText edtSearch;
    FloatingActionButton btnAdd;
    ContactAdapter adapter;
    List<Contact> contacts = new ArrayList<>();
    List<Contact> filtered = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewContacts);
        edtSearch = findViewById(R.id.edtSearch);
        btnAdd = findViewById(R.id.btnAdd);

        contacts = ContactStorage.loadContacts(this);
        filtered.addAll(contacts);

        adapter = new ContactAdapter(this, filtered);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtered.clear();
                for (Contact c : contacts) {
                    if (c.getName().toLowerCase().contains(s.toString().toLowerCase()))
                        filtered.add(c);
                }
                adapter.notifyDataSetChanged();
            }
        });

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddContactActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        contacts = ContactStorage.loadContacts(this);
        filtered.clear();
        filtered.addAll(contacts);
        adapter.notifyDataSetChanged();
    }
}