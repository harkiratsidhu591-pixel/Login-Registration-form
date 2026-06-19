package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "UserDatabase"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "users"
        private const val COL_ID = "id"
        private const val COL_NAME = "name"
        private const val COL_EMAIL = "email"
        private const val COL_NUMBER = "number"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE $TABLE_NAME (" +
                "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "$COL_NAME TEXT," +
                "$COL_EMAIL TEXT," +
                "$COL_NUMBER TEXT)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // CREATE: Insert data
    fun insertData(name: String, email: String, number: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(COL_NAME, name)
            put(COL_EMAIL, email)
            put(COL_NUMBER, number)
        }
        val result = db.insert(TABLE_NAME, null, contentValues)
        return result != -1L
    }

    // READ: Get all data
    fun getAllData(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM $TABLE_NAME", null)
    }

    // UPDATE: Update data by name
    fun updateData(name: String, email: String, number: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(COL_EMAIL, email)
            put(COL_NUMBER, number)
        }
        val result = db.update(TABLE_NAME, contentValues, "$COL_NAME = ?", arrayOf(name))
        return result > 0
    }

    // DELETE: Delete data by name
    fun deleteData(name: String): Int {
        val db = this.writableDatabase
        return db.delete(TABLE_NAME, "$COL_NAME = ?", arrayOf(name))
    }
}
