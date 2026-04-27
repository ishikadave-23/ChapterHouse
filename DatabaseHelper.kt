package com.example.pro

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_USER_TABLE)
        insertSampleData(db)
        Log.d(TAG, "Database created")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    // Add new user
    fun addUser(email: String, password: String, fullName: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_EMAIL, email)
            put(COLUMN_PASSWORD, password)
            put(COLUMN_FULL_NAME, fullName)
        }
        val result = db.insert(TABLE_USERS, null, values)
        db.close()
        return result != -1L
    }

    // Check if email and password match (for login)
    fun checkUser(email: String, password: String): Boolean {
        readableDatabase.use { db ->
            db.query(
                TABLE_USERS,
                arrayOf(COLUMN_ID),
                "$COLUMN_EMAIL = ? AND $COLUMN_PASSWORD = ?",
                arrayOf(email, password),
                null, null, null
            ).use { cursor ->
                return cursor.count > 0
            }
        }
    }

    // Check if email already exists (for registration)
    fun checkEmailExists(email: String): Boolean {
        readableDatabase.use { db ->
            db.query(
                TABLE_USERS,
                arrayOf(COLUMN_ID),
                "$COLUMN_EMAIL = ?",
                arrayOf(email),
                null, null, null
            ).use { cursor ->
                return cursor.count > 0
            }
        }
    }

    // Get full name by email
    fun getUserFullName(email: String): String {
        readableDatabase.use { db ->
            db.query(
                TABLE_USERS,
                arrayOf(COLUMN_FULL_NAME),
                "$COLUMN_EMAIL = ?",
                arrayOf(email),
                null, null, null
            ).use { cursor ->
                return if (cursor.moveToFirst()) {
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FULL_NAME))
                } else {
                    ""
                }
            }
        }
    }

    // Update password
    fun updatePassword(email: String, newPassword: String): Boolean {
        writableDatabase.use { db ->
            val values = ContentValues().apply { put(COLUMN_PASSWORD, newPassword) }
            val rows = db.update(TABLE_USERS, values, "$COLUMN_EMAIL = ?", arrayOf(email))
            return rows > 0
        }
    }

    // Optional: Insert sample user
    private fun insertSampleData(db: SQLiteDatabase) {
        val user = ContentValues().apply {
            put(COLUMN_EMAIL, "user1@example.com")
            put(COLUMN_PASSWORD, "password123")
            put(COLUMN_FULL_NAME, "John Doe")
        }
        db.insert(TABLE_USERS, null, user)
    }

    companion object {
        private const val DATABASE_NAME = "IshikaBookStore.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_USERS = "users"
        private const val COLUMN_ID = "id"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_PASSWORD = "password"
        private const val COLUMN_FULL_NAME = "full_name"

        private const val CREATE_USER_TABLE =
            "CREATE TABLE $TABLE_USERS (" +
                    "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "$COLUMN_EMAIL TEXT UNIQUE," +
                    "$COLUMN_PASSWORD TEXT," +
                    "$COLUMN_FULL_NAME TEXT)"

        private const val TAG = "DatabaseHelper"
    }
}
