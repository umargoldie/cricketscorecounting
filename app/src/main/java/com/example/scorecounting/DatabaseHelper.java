package com.example.scorecounting;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    public DatabaseHelper(Context context) {
        super(context, "CricketDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Match history save karne ke liye table
        db.execSQL("CREATE TABLE matches (id INTEGER PRIMARY KEY AUTOINCREMENT, score TEXT, result TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS matches");
        onCreate(db);
    }

    // Data insert karne ka method
    public void insertMatch(String score, String result) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("score", score);
        values.put("result", result);
        db.insert("matches", null, values);
    }
    public ArrayList<String> getAllMatches() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM matches ORDER BY id DESC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(1) + "|" + cursor.getString(2));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}