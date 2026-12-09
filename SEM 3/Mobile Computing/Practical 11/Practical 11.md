# MC – Practical 11

**Aim:** Android program to work with REST API (OkHttp, Volley, Retrofit).

## Step 1: Add Internet permission

Open `AndroidManifest.xml` and add:

```xml
<uses-permission android:name="android.permission.INTERNET"/>
```

## Step 2: Add dependencies

Open the Gradle file (Module: app) and add these inside `dependencies { ... }`:

```groovy
implementation 'com.squareup.okhttp3:okhttp:4.12.0'
implementation 'com.android.volley:volley:1.2.1'
implementation 'com.squareup.retrofit2:retrofit:2.11.0'
implementation 'com.squareup.retrofit2:converter-gson:2.11.0'
```

## Step 3: Sync Gradle

After adding the dependencies, Android Studio shows a **Sync Now** prompt. Click **Sync Now** and wait for the synchronization to finish.

## Step 4: Code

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
    android:gravity="center"
    android:padding="30dp"
    tools:context=".MainActivity">

    <Button
        android:id="@+id/btnOkHttp"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Get Data - OkHttp" />

    <Button
        android:id="@+id/btnVolley"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Get Data - Volley" />

    <Button
        android:id="@+id/btnRetrofit"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Get Data - Retrofit" />

    <TextView
        android:id="@+id/txtResult"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="API Response "
        android:textSize="18sp"
        android:padding="20dp" />

</LinearLayout>
```

### `User.java`

Right-click your package, then **New → Java Class**, and name it `User`.

> **Note:** Use your own package name in the first line.

```java
package com.example.pract11restapi;

public class User {

    private int id;
    private String name;
    private String username;
    private String email;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
```

### `ApiServices.java`

Right-click your package, then **New → Java Class** (choose *Interface*), and name it `ApiServices`.

```java
package com.example.pract11restapi;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiServices {

    @GET("users/1")
    Call<User> getUser();
}
```

### `MainActivity.java`

```java
package com.example.pract11restapi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    Button btnOkHttp, btnVolley, btnRetrofit;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnOkHttp = findViewById(R.id.btnOkHttp);
        btnVolley = findViewById(R.id.btnVolley);
        btnRetrofit = findViewById(R.id.btnRetrofit);
        txtResult = findViewById(R.id.txtResult);

        // OKHTTP
        btnOkHttp.setOnClickListener(v -> {

            String url = "https://jsonplaceholder.typicode.com/users/1";

            OkHttpClient client = new OkHttpClient();
            okhttp3.Request request = new okhttp3.Request.Builder()
                    .url(url)
                    .build();

            client.newCall(request).enqueue(new okhttp3.Callback() {

                @Override
                public void onFailure(
                        okhttp3.Call call,
                        IOException e) {

                    runOnUiThread(() ->
                            txtResult.setText(
                                    "OkHttp Error: " + e.getMessage()
                            )
                    );
                }

                @Override
                public void onResponse(
                        okhttp3.Call call,
                        okhttp3.Response response)
                        throws IOException {

                    String result = response.body().string();

                    runOnUiThread(() ->
                            txtResult.setText(
                                    "OKHTTP RESPONSE\n\n" + result
                            )
                    );
                }
            });
        });

        // VOLLEY
        btnVolley.setOnClickListener(v -> {

            String url = "https://jsonplaceholder.typicode.com/users/1";

            RequestQueue queue = Volley.newRequestQueue(MainActivity.this);

            StringRequest request = new StringRequest(
                    Request.Method.GET,
                    url,

                    response -> {
                        txtResult.setText("VOLLEY RESPONSE\n\n" + response);
                    },

                    error -> {
                        txtResult.setText(
                                "Volley Error: " + error.getMessage()
                        );
                    }
            );

            queue.add(request);
        });

        // RETROFIT
        btnRetrofit.setOnClickListener(v -> {

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://jsonplaceholder.typicode.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            ApiServices apiService = retrofit.create(ApiServices.class);

            retrofit2.Call<User> call = apiService.getUser();

            call.enqueue(new retrofit2.Callback<User>() {

                @Override
                public void onResponse(
                        retrofit2.Call<User> call,
                        retrofit2.Response<User> response) {

                    if (response.isSuccessful() && response.body() != null) {

                        User user = response.body();

                        String result =
                                "RETROFIT RESPONSE\n\n" +
                                        "ID: " + user.getId() + "\n" +
                                        "Name: " + user.getName() + "\n" +
                                        "Username: " + user.getUsername() + "\n" +
                                        "Email: " + user.getEmail();

                        txtResult.setText(result);

                    } else {
                        txtResult.setText("Retrofit Error");
                    }
                }

                @Override
                public void onFailure(
                        retrofit2.Call<User> call,
                        Throwable t) {

                    txtResult.setText(
                            "Retrofit Error: " + t.getMessage()
                    );
                }
            });
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```
