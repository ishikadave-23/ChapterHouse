package com.example.pro

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BookDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_TABLE_CART)
        db.execSQL(CREATE_TABLE_WISHLIST)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CART")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_WISHLIST")
        onCreate(db)
    }

    // ✅ Insert item into Cart
    fun insertCartItem(title: String, author: String, price: Double, imageRes: Int) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TITLE, title)
            put(COLUMN_AUTHOR, author)
            put(COLUMN_PRICE, price)
            put(COLUMN_IMAGE, imageRes)
        }
        db.insert(TABLE_CART, null, values)
        db.close()
    }

    // ✅ Insert item into Wishlist
    fun insertWishlistItem(title: String, author: String, price: Double, imageRes: Int) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TITLE, title)
            put(COLUMN_AUTHOR, author)
            put(COLUMN_PRICE, price)
            put(COLUMN_IMAGE, imageRes)
        }
        db.insert(TABLE_WISHLIST, null, values)
        db.close()
    }

    // ✅ Retrieve all Cart items
    fun getAllCartItems(): Cursor {
        val db = readableDatabase
        return db.rawQuery("SELECT * FROM $TABLE_CART", null)
    }

    // ✅ Retrieve all Wishlist items
    fun getAllWishlistItems(): Cursor {
        val db = readableDatabase
        return db.rawQuery("SELECT * FROM $TABLE_WISHLIST", null)
    }

    // ✅ Clear Cart table
    fun clearCart() {
        val db = writableDatabase
        db.delete(TABLE_CART, null, null)
        db.close()
    }

    // ✅ Clear Wishlist table
    fun clearWishlist() {
        val db = writableDatabase
        db.delete(TABLE_WISHLIST, null, null)
        db.close()
    }

    // ✅ Clear any table
    fun clearTable(tableName: String) {
        val db = writableDatabase
        db.delete(tableName, null, null)
        db.close()
    }

    // ✅ Delete a single item by title
    fun deleteItem(tableName: String, title: String) {
        val db = writableDatabase
        db.delete(tableName, "$COLUMN_TITLE=?", arrayOf(title))
        db.close()
    }

    // ✅ Get total item count
    fun getItemCount(tableName: String): Int {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT COUNT(*) FROM $tableName", null)
        val count = if (cursor.moveToFirst()) cursor.getInt(0) else 0
        cursor.close()
        db.close()
        return count
    }

    // ✅ Calculate total cart price
    fun getCartTotal(): Double {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT SUM($COLUMN_PRICE) FROM $TABLE_CART",
            null
        )
        val total = if (cursor.moveToFirst()) cursor.getDouble(0) else 0.0
        cursor.close()
        db.close()
        return total
    }

    // ✅ Get all items from any table
    fun getAll(tableName: String): Cursor {
        val db = readableDatabase
        return db.rawQuery("SELECT * FROM $tableName", null)
    }

    // ✅ Check if book exists in Wishlist
    fun isBookInWishlist(title: String): Boolean {
        val db = readableDatabase
        val cursor = db.query(
            TABLE_WISHLIST,
            arrayOf(COLUMN_ID),
            "$COLUMN_TITLE=?",
            arrayOf(title),
            null,
            null,
            null
        )
        val exists = cursor.moveToFirst()
        cursor.close()
        db.close()
        return exists
    }

    companion object {
        private const val DATABASE_NAME = "BookStore.db"
        private const val DATABASE_VERSION = 1

        // Table names
        const val TABLE_CART = "cart"
        const val TABLE_WISHLIST = "wishlist"

        // Columns
        const val COLUMN_ID = "id"
        const val COLUMN_TITLE = "title"
        const val COLUMN_AUTHOR = "author"
        const val COLUMN_PRICE = "price"
        const val COLUMN_IMAGE = "image"

        // Create table queries
        private const val CREATE_TABLE_CART =
            "CREATE TABLE $TABLE_CART (" +
                    "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "$COLUMN_TITLE TEXT, " +
                    "$COLUMN_AUTHOR TEXT, " +
                    "$COLUMN_PRICE REAL, " +
                    "$COLUMN_IMAGE INTEGER)"

        private const val CREATE_TABLE_WISHLIST =
            "CREATE TABLE $TABLE_WISHLIST (" +
                    "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "$COLUMN_TITLE TEXT, " +
                    "$COLUMN_AUTHOR TEXT, " +
                    "$COLUMN_PRICE REAL, " +
                    "$COLUMN_IMAGE INTEGER)"
    }
}
