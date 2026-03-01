//// ========================
//// File: DataLoader.java
//// ========================
//package utils;
//
//import graph.*;
//import java.util.Map;
//
//public class DataLoader {
//    public static void load(Graph graph, Map<String, City> cityMap) {
//        City a = new City("Abbottabad", 34.1463, 73.2117);
//        City i = new City("Islamabad", 33.6844, 73.0479);
//        City l = new City("Lahore", 31.5204, 74.3587);
//        City k = new City("Karachi", 24.8607, 67.0011);
//
//        graph.addCity(a); cityMap.put(a.getName(), a);
//        graph.addCity(i); cityMap.put(i.getName(), i);
//        graph.addCity(l); cityMap.put(l.getName(), l);
//        graph.addCity(k); cityMap.put(k.getName(), k);
//
//        graph.addRoute(a, i, 120);
//        graph.addRoute(i, l, 270);
//        graph.addRoute(l, k, 1000);
//        graph.addRoute(a, l, 380);
//    }
//}
//


// In utils/DataLoader.java
import graph.City;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.ArrayList;

public class DataLoader {
    public static List<City> loadAllCities() throws Exception {
        List<City> cities = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                DataLoader.class.getResourceAsStream("/pakistan_cities.csv")))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                String name = cols[0];
                double lat = Double.parseDouble(cols[1]);
                double lon = Double.parseDouble(cols[2]);
                cities.add(new City(name, lat, lon));
            }
        }
        return cities;
    }
}
