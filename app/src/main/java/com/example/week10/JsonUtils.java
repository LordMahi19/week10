package com.example.week10;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JsonUtils {
    private static final String TAG = "JsonUtils";

    public static List<Movie> loadMoviesFromJson(Context context) throws RuntimeException {
        List<Movie> movieList = new ArrayList<>();
        String jsonString;
        
        try {
            // 1. Read file from assets
            InputStream is = context.getAssets().open("movies.json");
            Scanner s = new Scanner(is).useDelimiter("\\A");
            jsonString = s.hasNext() ? s.next() : "";
            is.close();
        } catch (IOException e) {
            throw new RuntimeException("Movie database file not found (movies.json).");
        }

        try {
            // 2. Parse JSON Array
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    String title = obj.has("title") && !obj.isNull("title") ? obj.getString("title") : null;
                    String genre = obj.has("genre") && !obj.isNull("genre") ? obj.getString("genre") : null;
                    String poster = obj.has("poster") && !obj.isNull("poster") ? obj.getString("poster") : null;

                    Integer year = null;
                    if (obj.has("year") && !obj.isNull("year")) {
                        try {
                            double rawYear = obj.getDouble("year");
                            year = (int) rawYear;
                        } catch (JSONException e) {
                            handleJsonException(new Exception("Invalid year format for movie: " + (title != null ? title : "Unknown")));
                        }
                    }

                    // Skip completely empty JSON objects {} or objects with no title
                    if (title == null && year == null && genre == null && poster == null) {
                        continue;
                    }

                    movieList.add(new Movie(title, year, genre, poster));

                } catch (JSONException e) {
                    // Log individual movie errors but continue parsing the rest
                    handleJsonException(e);
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException("Invalid movie database format.");
        }
        
        return movieList;
    }

    private static void handleJsonException(Exception e) {
        // Log the error for debugging
        Log.e(TAG, "Data parsing error: " + e.getMessage());
    }
}