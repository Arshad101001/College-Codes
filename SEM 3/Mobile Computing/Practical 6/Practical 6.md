# MC – Practical 6

**Aim:** Android program to perform CRUD operations using SQLite.

## Step 1: Connect BlueStacks 5 to ADB

Open BlueStacks 5 and a command prompt, then run:

```cmd
cd %LOCALAPPDATA%\Android\Sdk\platform-tools
adb connect 127.0.0.1:5555
```

## Step 2: Create the project

Start Android Studio and click **New project**.

1. Select **Empty Views Activity** and click **Next**.
2. Project Name: `Crud`
3. Language: **Java**
4. Build configuration language: **Groovy DSL**
5. Click **Finish**.

## Step 3: Code

### `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="20dp"
    tools:context=".MainActivity">
    <EditText
        android:id="@+id/edtId"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:ems="10"
        android:inputType="number"
        android:hint="Enter ID"/>
    <EditText
        android:id="@+id/edtName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:ems="10"
        android:inputType="text"
        android:hint="Enter Name" />
    <EditText
        android:id="@+id/edtMarks"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:ems="10"
        android:inputType="numberDecimal"
        android:hint="Enter Marks" />
    <Button
        android:id="@+id/btnInsert"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Insert" />
    <Button
        android:id="@+id/btnView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="View" />
    <Button
        android:id="@+id/btnUpdate"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Update" />
    <Button
        android:id="@+id/btnDelete"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Delete" />
</LinearLayout>
```

### `MainActivity.java`

```java
package com.example.sharedpreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    EditText edtId, edtName, edtMarks;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    DBHelper dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtMarks = findViewById(R.id.edtMarks);
        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        dbHelper = new DBHelper(this);
// INSERT
        btnInsert.setOnClickListener(v -> {
            boolean result = dbHelper.insertData(
                    edtId.getText().toString(),
                    edtName.getText().toString(),
                    edtMarks.getText().toString()
            );
            if (result)
                Toast.makeText(this, "Data Inserted",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "Insertion Failed",
                        Toast.LENGTH_SHORT).show();
        });
// READ
        btnView.setOnClickListener(v -> {
            Cursor cursor = dbHelper.getData();
            if (cursor.getCount() == 0) {
                Toast.makeText(this, "No Data Found",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            StringBuilder data = new StringBuilder();
            while (cursor.moveToNext()) {
                data.append("ID: ")
                        .append(cursor.getString(0))
                        .append("\n");
                data.append("Name: ")
                        .append(cursor.getString(1))
                        .append("\n");
                data.append("Marks: ")
                        .append(cursor.getString(2))
                        .append("\n\n");
            }
            cursor.close();
            Toast.makeText(this, data.toString(),
                    Toast.LENGTH_LONG).show();
        });
// UPDATE
        btnUpdate.setOnClickListener(v -> {
            boolean result = dbHelper.updateData(
                    edtId.getText().toString(),
                    edtName.getText().toString(),
                    edtMarks.getText().toString()
            );
            if (result)
                Toast.makeText(this, "Data Updated",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "Update Failed",
                        Toast.LENGTH_SHORT).show();
        });
// DELETE
        btnDelete.setOnClickListener(v -> {
            boolean result = dbHelper.deleteData(
                    edtId.getText().toString()
            );
            if (result)
                Toast.makeText(this, "Data Deleted",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "Delete Failed",
                        Toast.LENGTH_SHORT).show();
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars =
                    insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```

### `DBHelper.java`

```java
Create DBHelper class - steps:
Files > New > Java class > Name it -> DBHelper
package com.example.sharedpreferences;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "StudentDB";
    private static final int DATABASE_VERSION = 1;
    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE student (" +
                "id INTEGER PRIMARY KEY, " +
                "name TEXT, " +
                "marks REAL)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion,
                          int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS student");
        onCreate(db);
    }
    // INSERT
    public boolean insertData(String id, String name, String
            marks) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id", id);
        values.put("name", name);
        values.put("marks", marks);
        long result = db.insert("student", null, values);
        return result != -1;
    }
    // READ
    public Cursor getData() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM student", null);
    }
    // UPDATE
    public boolean updateData(String id, String name, String
            marks) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("marks", marks);
        int result = db.update(
                "student",
                values,
                "id=?",
                new String[]{id}
        );
        return result > 0;
    }
    // DELETE
    public boolean deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(
                "student",
                "id=?",
                new String[]{id}
        );
        return result > 0;
    }
}
```
