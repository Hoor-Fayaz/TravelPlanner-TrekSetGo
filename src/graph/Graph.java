package graph;

import java.util.*;

public class Graph {
    private Map<String, City> cities;
    private Map<City, List<Route>> adjList;

    public Graph() {
        cities = new HashMap<>();
        adjList = new HashMap<>();
    }

    public void addCity(City city) {
        cities.put(city.getName(), city);
        adjList.putIfAbsent(city, new ArrayList<>());
    }

    public void addRoute(String city1, String city2, double distance, double duration) {
        City from = cities.get(city1);
        City to = cities.get(city2);
        if (from == null || to == null) return;

        Route route = new Route(from, to, distance, duration);
        adjList.get(from).add(route);

        // Undirected graph: add reverse too
        Route reverse = new Route(to, from, distance, duration);
        adjList.get(to).add(reverse);
    }

    public City getCity(String name) {
        return cities.get(name);
    }

    public Set<String> getAllCityNames() {
        return cities.keySet();
    }

    public List<Route> getNeighbors(City city) {
        return adjList.getOrDefault(city, new ArrayList<>());
    }
    
    public class PathResult {
    public List<City> path;
    public double totalDistance;
    public double totalDuration;

    public PathResult(List<City> path, double totalDistance, double totalDuration) {
        this.path = path;
        this.totalDistance = totalDistance;
        this.totalDuration = totalDuration;
    }
}
    
    
   public PathResult getShortestPath(String startName, String endName) {
    City start = cities.get(startName);
    City end = cities.get(endName);
    if (start == null || end == null) return null;

    Map<City, Double> dist = new HashMap<>();
    Map<City, City> prev = new HashMap<>();
    Map<City, Double> time = new HashMap<>();

    for (City c : cities.values()) {
        dist.put(c, Double.MAX_VALUE);
        time.put(c, Double.MAX_VALUE);
    }
    dist.put(start, 0.0);
    time.put(start, 0.0);

    // Priority queue with pairs (City, distance)
    PriorityQueue<Map.Entry<City, Double>> queue =
        new PriorityQueue<>(Comparator.comparingDouble(Map.Entry::getValue));
    queue.add(new AbstractMap.SimpleEntry<>(start, 0.0));

    while (!queue.isEmpty()) {
        Map.Entry<City, Double> entry = queue.poll();
        City u = entry.getKey();
        double currentDist = entry.getValue();

        // Ignore if this distance is not up to date
        if (currentDist > dist.get(u)) continue;

        if (u.equals(end)) break;

        for (Route route : getNeighbors(u)) {
            City v = route.getTo();
            double altDist = dist.get(u) + route.getDistance();
            if (altDist < dist.get(v)) {
                dist.put(v, altDist);
                time.put(v, time.get(u) + route.getDuration());
                prev.put(v, u);
                queue.add(new AbstractMap.SimpleEntry<>(v, altDist));
            }
        }
    }

    if (!prev.containsKey(end) && !start.equals(end)) {
        return null;
    }

    List<City> path = new ArrayList<>();
    for (City at = end; at != null; at = prev.get(at)) {
        path.add(at);
    }
    Collections.reverse(path);

    return new PathResult(path, dist.get(end), time.get(end));
}



}
