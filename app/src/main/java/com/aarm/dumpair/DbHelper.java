package com.aarm.dumpair;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "dumpair.db";
    private static final int DB_VERSION = 1;

    public DbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE appliances (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, category TEXT, brand TEXT, purchase_date TEXT, purchase_price REAL, replacement_price REAL, expected_life INTEGER)");
        db.execSQL("CREATE TABLE repairs (id INTEGER PRIMARY KEY AUTOINCREMENT, appliance_id INTEGER, date TEXT, description TEXT, cost REAL)");
        seed(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS repairs");
        db.execSQL("DROP TABLE IF EXISTS appliances");
        onCreate(db);
    }

    private void seed(SQLiteDatabase db) {
        ContentValues fan = new ContentValues();
        fan.put("name", "Bedroom Ceiling Fan");
        fan.put("category", "Ceiling Fan");
        fan.put("brand", "Pak Fan");
        fan.put("purchase_date", "2022-01-15");
        fan.put("purchase_price", 8500);
        fan.put("replacement_price", 12500);
        fan.put("expected_life", 10);
        db.insert("appliances", null, fan);

        ContentValues washer = new ContentValues();
        washer.put("name", "Family Washing Machine");
        washer.put("category", "Washing Machine");
        washer.put("brand", "Haier");
        washer.put("purchase_date", "2020-06-01");
        washer.put("purchase_price", 48000);
        washer.put("replacement_price", 60000);
        washer.put("expected_life", 10);
        db.insert("appliances", null, washer);

        ContentValues repair = new ContentValues();
        repair.put("appliance_id", 1);
        repair.put("date", "2025-10-10");
        repair.put("description", "Capacitor replacement");
        repair.put("cost", 1500);
        db.insert("repairs", null, repair);
    }

    public long addAppliance(String name, String category, String brand, String purchaseDate,
                             double purchasePrice, double replacementPrice, int expectedLife) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("category", category);
        values.put("brand", brand);
        values.put("purchase_date", purchaseDate);
        values.put("purchase_price", purchasePrice);
        values.put("replacement_price", replacementPrice);
        values.put("expected_life", expectedLife);
        return db.insert("appliances", null, values);
    }

    public List<Appliance> getAppliances() {
        List<Appliance> result = new ArrayList<>();
        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT id,name,category,brand,purchase_date,purchase_price,replacement_price,expected_life FROM appliances ORDER BY id DESC", null);
        while (cursor.moveToNext()) {
            result.add(new Appliance(
                    cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                    cursor.getString(3), cursor.getString(4), cursor.getDouble(5),
                    cursor.getDouble(6), cursor.getInt(7)));
        }
        cursor.close();
        return result;
    }

    public Appliance getAppliance(int id) {
        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT id,name,category,brand,purchase_date,purchase_price,replacement_price,expected_life FROM appliances WHERE id=?",
                new String[]{String.valueOf(id)});
        if (!cursor.moveToFirst()) {
            cursor.close();
            return null;
        }
        Appliance appliance = new Appliance(
                cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                cursor.getString(3), cursor.getString(4), cursor.getDouble(5),
                cursor.getDouble(6), cursor.getInt(7));
        cursor.close();
        return appliance;
    }

    public double getRepairCost(int applianceId) {
        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT COALESCE(SUM(cost),0) FROM repairs WHERE appliance_id=?", new String[]{String.valueOf(applianceId)});
        cursor.moveToFirst();
        double total = cursor.getDouble(0);
        cursor.close();
        return total;
    }
}
