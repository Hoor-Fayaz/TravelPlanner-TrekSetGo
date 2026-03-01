//package utils;
//
//import java.io.*;
//import java.net.*;
//
//public class ChatbotClient {
//    public static String sendMessageToChatbot(String userMessage) throws IOException {
//        String apiUrl = "http://localhost:5000/chat"; // Flask API URL
//        URL url = new URL(apiUrl);
//        HttpURLConnection con = (HttpURLConnection) url.openConnection();
//        con.setRequestMethod("POST");
//        con.setRequestProperty("Content-Type", "application/json; utf-8");
//        con.setDoOutput(true);
//
//        // Corrected JSON payload key
//        String jsonInputString = "{\"input\": \"" + userMessage + "\"}";
//
//        try(OutputStream os = con.getOutputStream()) {
//            byte[] input = jsonInputString.getBytes("utf-8");
//            os.write(input, 0, input.length);           
//        }
//
//        // Read response
//        try(BufferedReader br = new BufferedReader(
//          new InputStreamReader(con.getInputStream(), "utf-8"))) {
//            StringBuilder response = new StringBuilder();
//            String responseLine = null;
//            while ((responseLine = br.readLine()) != null) {
//                response.append(responseLine.trim());
//            }
//            return response.toString();
//        }
//    }
//}
////
//


package utils;

import java.io.*;
import java.net.*;

public class ChatbotClient {
    public static String sendMessageToChatbot(String userMessage) throws IOException {
        String apiUrl = "http://localhost:5000/chat"; // Flask API URL
        URL url = new URL(apiUrl);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json; utf-8");
        con.setDoOutput(true);

        // Corrected JSON payload key
        String jsonInputString = "{\"input\": \"" + userMessage + "\"}";

        try(OutputStream os = con.getOutputStream()) {
            byte[] input = jsonInputString.getBytes("utf-8");
            os.write(input, 0, input.length);           
        }

        // Read response
        try(BufferedReader br = new BufferedReader(
          new InputStreamReader(con.getInputStream(), "utf-8"))) {
            StringBuilder response = new StringBuilder();
            String responseLine = null;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
            return response.toString();
        }
    }
}