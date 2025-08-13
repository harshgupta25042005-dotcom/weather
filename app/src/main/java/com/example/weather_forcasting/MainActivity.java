package com.example.weather_forcasting;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText cityName;
    Button searchBtn;
    TextView weatherDetails, tempDetails;

    // Replace with your actual OpenWeatherMap API key
    String apiKey = "cd7b9ec9199a56121c9c184cc7e8de32";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityName = findViewById(R.id.cityName);
        searchBtn = findViewById(R.id.search);
        weatherDetails = findViewById(R.id.text2);
        tempDetails = findViewById(R.id.temp);

        searchBtn.setOnClickListener(v -> {
            String city = cityName.getText().toString().trim();
            if (!city.isEmpty()) {
                getWeather(city);
            } else {
                Toast.makeText(MainActivity.this, "Please enter city name", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getWeather(String city) {
        String url = "http://api.weatherstack.com/current ? access_key = e4d5a24b697feffe66ce2a73989990d7 & query = New York";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest jsonRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        JSONObject mainObj = response.getJSONObject("main");
                        JSONArray weatherArray = response.getJSONArray("weather");
                        JSONObject weatherObj = weatherArray.getJSONObject(0);

                        String temperature = mainObj.getString("temp") + "°C";
                        String description = weatherObj.getString("description");

                        tempDetails.setText(temperature + ", " + description);
                        weatherDetails.setText("Weather in " + city);

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(MainActivity.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                    }
                }, error -> Toast.makeText(MainActivity.this, "City not found", Toast.LENGTH_SHORT).show());

        queue.add(jsonRequest);
    }
}
