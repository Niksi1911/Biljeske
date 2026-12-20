package com.example.trecizad;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.os.HandlerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EditNoteActivity extends AppCompatActivity {

    private ExecutorService executorService = Executors.newSingleThreadExecutor();
    private Handler handler = HandlerCompat.createAsync(Looper.getMainLooper());
    private AppDatabase db;
    private EditText editTextTitle, editTextContent;
    private Button buttonSave;
    private Button buttonDelete;
    private Note note;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_edit_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        db = AppDatabase.getInstance(this);
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextContent = findViewById(R.id.editTextContent);
        buttonSave = findViewById(R.id.buttonSave);
        buttonDelete = findViewById(R.id.buttonDelete);

        int noteId = getIntent().getIntExtra("note_id",-1);

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                note = db.noteDao().getById(noteId);

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        editTextTitle.setText(note.title);
                        editTextContent.setText(note.content);
                    }
                });
            }
        });

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTextTitle.getText().toString();
                String content = editTextContent.getText().toString();

                if (note == null || TextUtils.isEmpty(title) || TextUtils.isEmpty(content)){
                    Toast.makeText(EditNoteActivity.this,"Unesite naslov i sadrzaj",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                note.title = title;
                note.content = content;

                executorService.execute(new Runnable() {
                    @Override
                    public void run() {
                        db.noteDao().save(note);

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                finish();
                            }
                        });
                    }
                });
            }
        });

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (note ==null){
                    return;
                }


                new AlertDialog.Builder(EditNoteActivity.this)
                        .setTitle("Brisanje")
                        .setMessage("Zelite li izbrisati ovaj biljesku")
                        .setPositiveButton("Da", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                executorService.execute(new Runnable() {
                                    @Override
                                    public void run() {
                                        db.noteDao().delete(note);

                                        handler.post(new Runnable() {
                                            @Override
                                            public void run() {
                                                finish();
                                            }
                                        });
                                    }
                                });
                            }
                        })
                        .setNegativeButton("Ne",null)
                        .show();
            }
        });





    }
}