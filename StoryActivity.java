package com.example.mintychat;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class StoryActivity extends AppCompatActivity {

    private StoryAdapter storyAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_story);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView rvStoryList = findViewById(R.id.rvStoryList);

        List<StoryItem> storyList = new ArrayList<>();
        storyList.add(new StoryItem("My story", "", "", true));
        storyList.add(new StoryItem("Dipsy", "🖼️", "Capture the moment", false));
        storyList.add(new StoryItem("Lala", "🎥", "Record every moment", false));

        storyAdapter = new StoryAdapter(storyList, (item, position) -> {
            if (item.isAdalahMyStory()) {
                EditText inputStatus = new EditText(this);
                inputStatus.setHint("Tulis status story kamu...");
                new AlertDialog.Builder(this)
                        .setTitle("Tambah Story")
                        .setView(inputStatus)
                        .setPositiveButton("Posting", (dialog, which) -> {
                            String teks = inputStatus.getText().toString().trim();
                            if (!teks.isEmpty()) {
                                storyAdapter.updateCaptionStory(position, teks);
                                Toast.makeText(this, "Story diperbarui!", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Batal", null)
                        .show();
            } else {
                new AlertDialog.Builder(this)
                        .setTitle(item.getNama())
                        .setMessage(item.getIkon() + "  " + item.getCaption())
                        .setPositiveButton("Tutup", null)
                        .show();
            }
        });

        rvStoryList.setLayoutManager(new LinearLayoutManager(this));
        rvStoryList.setAdapter(storyAdapter);

        findViewById(R.id.navChat).setOnClickListener(v -> finish());
        findViewById(R.id.btnCariStory).setOnClickListener(v ->
                Toast.makeText(this, "Cari story", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnOpsiStory).setOnClickListener(v ->
                Toast.makeText(this, "Opsi story", Toast.LENGTH_SHORT).show());
    }
}
