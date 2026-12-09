# MC – Practical 7

**Aim:** Android program to perform CRUD operations using Firebase Realtime Database.

## Step 1: Connect BlueStacks 5 to ADB

Open BlueStacks 5 and a command prompt, then run:

```cmd
cd %LOCALAPPDATA%\Android\Sdk\platform-tools
adb connect 127.0.0.1:5555
```

## Step 2: Create the project

Start Android Studio and click **New project**.

1. Select **Empty Views Activity** and click **Next**.
2. Project Name: `FirebaseCrud`
3. Language: **Java**
4. Build configuration language: **Groovy DSL**
5. Click **Finish**.

## Step 3: Set up Firebase

1. Open the [Firebase console](https://console.firebase.google.com/) and click **Add project**.
2. In the project, click **Add app → Android** and enter the package name `com.example.firebasecrud`.
3. Download `google-services.json` and place it in the `app` folder (switch to the **Project** view to see it).
4. Go to **Build → Realtime Database → Create Database**, choose a location and start in **test mode**.

> **Note:** Test mode allows anyone to read and write. Use it only for practice.

## Step 4: Configure Gradle and permissions

### `build.gradle` (Project level)

Add the Google services plugin:

```groovy
plugins {
    id 'com.google.gms.google-services' version '4.4.2' apply false
}
```

### `build.gradle` (Module: app)

Apply the plugin and add the dependency, then click **Sync Now**:

```groovy
plugins {
    id 'com.android.application'
    id 'com.google.gms.google-services'
}

dependencies {
    implementation 'com.google.firebase:firebase-database:21.0.0'
}
```

### `AndroidManifest.xml`

Add this above the `<application>` tag:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

## Step 5: Code

### `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".MainActivity">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="25dp">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginBottom="20dp"
            android:text="Firebase CRUD"
            android:textSize="28sp"
            android:textStyle="bold" />

        <EditText
            android:id="@+id/edtId"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Enter ID"
            android:inputType="text" />

        <EditText
            android:id="@+id/edtName"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Enter Name"
            android:inputType="text" />

        <EditText
            android:id="@+id/edtCourse"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Enter Course"
            android:inputType="text" />

        <Button
            android:id="@+id/btnAdd"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Add" />

        <Button
            android:id="@+id/btnView"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="View All" />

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

        <TextView
            android:id="@+id/txtResult"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:padding="15dp"
            android:textSize="18sp" />

    </LinearLayout>
</ScrollView>
```

### `Student.java`

Right-click your package, then **New → Java Class**, and name it `Student`.

```java
package com.example.firebasecrud;

public class Student {

    public String id;
    public String name;
    public String course;

    // Empty constructor is required by Firebase
    public Student() {
    }

    public Student(String id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }
}
```

### `MainActivity.java`

```java
package com.example.firebasecrud;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    EditText edtId, edtName, edtCourse;
    Button btnAdd, btnView, btnUpdate, btnDelete;
    TextView txtResult;
    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtCourse = findViewById(R.id.edtCourse);
        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        txtResult = findViewById(R.id.txtResult);

        // Root node "students" in the Realtime Database
        ref = FirebaseDatabase.getInstance().getReference("students");

        // CREATE
        btnAdd.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String course = edtCourse.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Enter ID", Toast.LENGTH_SHORT).show();
                return;
            }

            ref.child(id).setValue(new Student(id, name, course))
                    .addOnSuccessListener(a ->
                            Toast.makeText(this, "Record Added", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        // READ
        btnView.setOnClickListener(v -> {
            ref.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    StringBuilder sb = new StringBuilder();

                    for (DataSnapshot ds : snapshot.getChildren()) {
                        Student s = ds.getValue(Student.class);
                        if (s != null) {
                            sb.append("ID: ").append(s.id)
                                    .append("\nName: ").append(s.name)
                                    .append("\nCourse: ").append(s.course)
                                    .append("\n\n");
                        }
                    }

                    txtResult.setText(sb.length() == 0 ? "No records found" : sb.toString());
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    txtResult.setText("Error: " + error.getMessage());
                }
            });
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String course = edtCourse.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Enter ID", Toast.LENGTH_SHORT).show();
                return;
            }

            ref.child(id).setValue(new Student(id, name, course))
                    .addOnSuccessListener(a ->
                            Toast.makeText(this, "Record Updated", Toast.LENGTH_SHORT).show());
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Enter ID", Toast.LENGTH_SHORT).show();
                return;
            }

            ref.child(id).removeValue()
                    .addOnSuccessListener(a ->
                            Toast.makeText(this, "Record Deleted", Toast.LENGTH_SHORT).show());
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```

## Step 6: Run

Click **Run app** or press `Shift + F10`. Open the Realtime Database tab in the Firebase console to watch the records change.
