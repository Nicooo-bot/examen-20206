package com.example.campofresco;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

// Base de datos SQLite de Campo Fresco
public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "campofresco.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla de productos
        db.execSQL("CREATE TABLE productos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "precio REAL NOT NULL," +
                "precio_oferta REAL NOT NULL," +
                "imagen INTEGER NOT NULL)");
        // Tabla de pedidos (incluye ubicación GPS de retiro)
        db.execSQL("CREATE TABLE pedidos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "cliente TEXT NOT NULL," +
                "producto TEXT NOT NULL," +
                "cantidad INTEGER NOT NULL," +
                "latitud REAL," +
                "longitud REAL," +
                "fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");

        // Datos iniciales de ejemplo
        insertarProducto(db, "Tomate", 1500, 1200, android.R.drawable.ic_menu_gallery);
        insertarProducto(db, "Lechuga", 1000, 800, android.R.drawable.ic_menu_gallery);
        insertarProducto(db, "Papa", 900, 700, android.R.drawable.ic_menu_gallery);
        insertarProducto(db, "Zanahoria", 1100, 900, android.R.drawable.ic_menu_gallery);
        insertarProducto(db, "Palta", 2500, 2000, android.R.drawable.ic_menu_gallery);
        insertarProducto(db, "Manzana", 1800, 1500, android.R.drawable.ic_menu_gallery);
    }

    private void insertarProducto(SQLiteDatabase db, String nombre, double precio,
                                  double oferta, int imagen) {
        ContentValues v = new ContentValues();
        v.put("nombre", nombre);
        v.put("precio", precio);
        v.put("precio_oferta", oferta);
        v.put("imagen", imagen);
        db.insert("productos", null, v);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS pedidos");
        db.execSQL("DROP TABLE IF EXISTS productos");
        onCreate(db);
    }

    public List<Producto> obtenerProductos() {
        List<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, nombre, precio, precio_oferta, imagen FROM productos", null);
        while (c.moveToNext()) {
            lista.add(new Producto(
                    c.getInt(0), c.getString(1),
                    c.getDouble(2), c.getDouble(3), c.getInt(4)));
        }
        c.close();
        return lista;
    }

    public long guardarPedido(String cliente, String producto, int cantidad,
                              double lat, double lng) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("cliente", cliente);
        v.put("producto", producto);
        v.put("cantidad", cantidad);
        v.put("latitud", lat);
        v.put("longitud", lng);
        return db.insert("pedidos", null, v);
    }

    public Cursor obtenerPedidos() {
        return this.getReadableDatabase().rawQuery(
                "SELECT id, cliente, producto, cantidad, fecha FROM pedidos ORDER BY id DESC", null);
    }
}
