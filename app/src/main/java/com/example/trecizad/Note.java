package com.example.trecizad;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "note")
public class Note {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String title;
    public String content;


    public Note(String title,String content){
        this.content = content;
        this.title = title;

    }
}
