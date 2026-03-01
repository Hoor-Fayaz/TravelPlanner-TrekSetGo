package utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ORSCaller {
    private static final String API_KEY = "5b3ce3597851110001cf6248afacebcccc73403789452a2dec86edac"; // Replace with your own key if needed

    public static String getRoutePopup(double startLat, double startLon, double endLat, double endLon) {
        try {
             System.out.println("getRoutePopup called");
            String urlStr = "https://api.openrouteservice.org/v2/directions/driving-car?api_key=" + API_KEY +
                    "&start=" + startLon + "," + startLat +
                    "&end=" + endLon + "," + endLat;
            System.out.println("ORS Request URL: " + urlStr);

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
           conn.setRequestProperty("Accept", "*/*");


            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null)
                response.append(line);
            reader.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject props = json.getJSONArray("features")
                                   .getJSONObject(0)
                                   .getJSONObject("properties");

            JSONArray segments = props.getJSONArray("segments");
            JSONObject firstSegment = segments.getJSONObject(0);

            String distance = String.format("%.1f km", firstSegment.getDouble("distance") / 1000);
            String duration = String.format("%.1f min", firstSegment.getDouble("duration") / 60);

            StringBuilder steps = new StringBuilder();
            JSONArray stepArray = firstSegment.getJSONArray("steps");
            for (int i = 0; i < stepArray.length(); i++) {
                String inst = stepArray.getJSONObject(i).getString("instruction");
                steps.append((i + 1)).append(". ").append(inst).append("\\n");
            }

            return "Distance: " + distance + "\\nTime: " + duration + "\\n\\n" + steps;

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}

