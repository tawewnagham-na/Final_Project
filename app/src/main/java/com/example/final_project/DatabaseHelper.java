package com.example.final_project;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "LibaryDB";
    public static final String TABLE_USER = "users";
    public static final String COL_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_PHONE = "phone";
    public static final String COL_PASSWORD = "password";
    public static final String COL_ROLE = "role";
    public static final String COL_EMAIL = "email";
    public static final int DB_VERSION = 4;

    public static final String TABLE_BOOK = "books";
    public static final String COL_BOOK_ID = "id";
    public static final String COL_BOOK_TITLE = "title";
    public static final String COL_BOOK_AUTHOR = "author";
    public static final String COL_BOOK_CATEGORY = "category";
    public static final String COL_BOOK_DESCRIPTION = "description";
    public static final String COL_AUTHOR_ID_FOREIGN_KEY="authorID";
   public static final String COL_IS_BORROWED = "is_borrowed";//في خطا هنا

    public static final String TABLE_AUTHOR = "authors";
    public static final String COL_AUTHOR_ID = "id";
    public static final String COL_AUTHOR_NAME = "name";

    public static final String TABLE_BORROW = "borrow_table";
    public static final String COL_BORROW_ID = "id";
    public static final String COL_BORROW_STUDENT = "name";
    public static final String COL_BORROW_BOOK_TITLE = "title";
    public static final String COL_BORROW_DATE = "borrow_date";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String userTable = " CREATE TABLE IF NOT EXISTS " + TABLE_USER + "(" + COL_ID +
                " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_USERNAME + " TEXT UNIQUE," +
                COL_PHONE + " TEXT," +
                COL_PASSWORD + " TEXT," +
                COL_ROLE + " TEXT ,"+
                COL_EMAIL + " TEXT)" ;

        db.execSQL(userTable);


        String bookTable = "CREATE TABLE IF NOT EXISTS " + TABLE_BOOK + "(" + COL_BOOK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_BOOK_TITLE + " TEXT," +
                COL_BOOK_AUTHOR + " TEXT," +
                COL_BOOK_DESCRIPTION + " TEXT," +
                COL_BOOK_CATEGORY + " TEXT, "+
                COL_AUTHOR_ID_FOREIGN_KEY+" INTEGER,"+
                COL_IS_BORROWED + " INTEGER DEFAULT 0," +
                "FOREIGN KEY(" + COL_AUTHOR_ID_FOREIGN_KEY + ") REFERENCES " + TABLE_AUTHOR + "(" + COL_AUTHOR_ID + ")" +
                ")";


        db.execSQL(bookTable);

        String authorTable = "CREATE TABLE IF NOT EXISTS " + TABLE_AUTHOR + "(" + COL_AUTHOR_ID + " INTEGER PRIMARY KEY AUTOINCREMENT ," +
                COL_AUTHOR_NAME + " TEXT UNIQUE)";
        db.execSQL(authorTable);

        String borrowTable = "CREATE TABLE IF NOT EXISTS " + TABLE_BORROW + "(" + COL_BORROW_ID + " INTEGER PRIMARY KEY AUTOINCREMENT , " +
                COL_BORROW_STUDENT + " TEXT," +
                COL_BORROW_BOOK_TITLE + " TEXT," +
                COL_BORROW_DATE + " TEXT )";
        db.execSQL(borrowTable);
    }

    public boolean borrowBook(int id ,String studentName, String booktitle, String bookDate) {
        SQLiteDatabase data = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_BORROW_ID,id);
        values.put(COL_BORROW_STUDENT, studentName);
        values.put(COL_BORROW_BOOK_TITLE, booktitle);
        values.put(COL_BORROW_DATE, bookDate);

        long result = data.insert(TABLE_BORROW, null, values);

        if (result != -1) {
            ContentValues valuesUpdate = new ContentValues();
            valuesUpdate.put("is_borrowed", 1);
            data.update("books", valuesUpdate, "title = ?", new String[]{booktitle});
            return true;
        } else {
            return false;
        }
    }


    public Cursor getAllBorrowedBooks() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_BORROW, null);
        return c;
    }
    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> books = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOOK + " WHERE is_borrowed = 0", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String author = cursor.getString(cursor.getColumnIndexOrThrow("author"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));

                books.add(new Book(id, title, category, author, description));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return books;
    }


    public boolean addAuthor(String name) {
        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        long result = sqLiteDatabase.insert(TABLE_AUTHOR, null, values);
        return result != -1;
    }

    @SuppressLint("Range")
    public Long insertBook(String title, String authorName, String category, String description) {
        SQLiteDatabase database = this.getWritableDatabase();
        Cursor cursor = database.rawQuery("SELECT id FROM " + TABLE_AUTHOR + " WHERE name = ?", new String[]{authorName});
        int authorID = -1;
        if (cursor.moveToFirst()) {
            authorID = cursor.getInt(cursor.getColumnIndex("id"));
        }
        cursor.close();

        if (authorID == -1) {
            // المؤلف غير موجود
            return (long) -1;
        }
        ContentValues values = new ContentValues();
        values.put(COL_BOOK_TITLE, title);
        values.put(COL_BOOK_AUTHOR, authorName);
        values.put(COL_BOOK_CATEGORY, category);
        values.put(COL_BOOK_DESCRIPTION, description);
        values.put(COL_AUTHOR_ID_FOREIGN_KEY, authorID);

        long result = database.insert(TABLE_BOOK, null, values);
        return result;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS  " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOK);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AUTHOR);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BORROW);
        onCreate(db);
    }

    //تسجيل مستخدم جديد
    public boolean registerUser(String username, String phone, String password, String role,String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_PHONE, phone);
        values.put(COL_PASSWORD, password);
        values.put(COL_ROLE, role);
        values.put(COL_EMAIL,email);
        long result = db.insert(TABLE_USER, null, values);
        return result != -1;
    }

    //التحقق اذا الاسم مستخدم سابقا
    public boolean isUsernameTaken(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COL_USERNAME + "=?", new String[]{username});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    // التحقق من اسم المستخدم وكلمة المرور لتسجيل الدخول
    public Cursor login(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT* FROM " + TABLE_USER + " WHERE " + COL_USERNAME + "=? AND " + COL_PASSWORD + "=?", new String[]{username.toLowerCase(), password});
        return cursor;
    }

    public Cursor getUserDetails(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COL_USERNAME + "=?", new String[]{username});
        return cursor;
    }

    public boolean updateBook(int id, String title, String author, String category, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_BOOK_TITLE, title);
        values.put(COL_BOOK_AUTHOR, author);
        values.put(COL_BOOK_CATEGORY, category);
        values.put(COL_BOOK_DESCRIPTION, description);

        int result = db.update(TABLE_BOOK, values, COL_BOOK_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0; // true إذا تم التحديث
    }

    public boolean deleteBook(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_BOOK, COL_BOOK_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0; // true إذا تم الحذف
    }

    public Book getBookById(int id) {
        SQLiteDatabase data = this.getReadableDatabase();
        Book book = null;
        String query = "SELECT id, title, category, author, description FROM books WHERE id = ?";
        Cursor cursor = data.rawQuery(query, new String[]{String.valueOf(id)});

        if (cursor.moveToFirst()) {
            @SuppressLint("Range") int bookId = cursor.getInt(cursor.getColumnIndex("id"));
            @SuppressLint("Range") String title = cursor.getString(cursor.getColumnIndex("title"));
            @SuppressLint("Range") String category = cursor.getString(cursor.getColumnIndex("category"));
            @SuppressLint("Range") String author = cursor.getString(cursor.getColumnIndex("author"));
            @SuppressLint("Range") String description = cursor.getString(cursor.getColumnIndex("description"));

            book = new Book(bookId, title, category, author, description);
        }
        cursor.close();
        data.close();
        return book;
    }
    public ArrayList<Book> getAllBooks() {
        ArrayList<Book> books = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOOK, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String author = cursor.getString(cursor.getColumnIndexOrThrow("author"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));

                books.add(new Book(id, title, category, author, description));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return books;
    }

    public List<String> getAllAuthors() {

        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name FROM "+TABLE_AUTHOR, null);
        if (cursor.moveToFirst()){
            do {
                list.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}

