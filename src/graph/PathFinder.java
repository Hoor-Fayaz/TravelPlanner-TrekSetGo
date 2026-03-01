//
//// ========================
//// File: PathFinder.java
//// ========================
//package graph;
//
//import java.util.*;
//
//public class PathFinder {
//    private final Graph graph;
//
//    public PathFinder(Graph graph) {
//        this.graph = graph;
//    }
//
//    public PathResult findShortestPath(City start, City end) {
//        Map<City, Double> dist = new HashMap<>();
//        Map<City, City> prev = new HashMap<>();
//        Set<City> visited = new HashSet<>();
//        PriorityQueue<City> pq = new PriorityQueue<>(Comparator.comparingDouble(dist::get));
//
//        for (City city : graph.getAdjList().keySet()) {
//            dist.put(city, Double.MAX_VALUE);
//        }
//        dist.put(start, 0.0);
//        pq.add(start);
//
//        while (!pq.isEmpty()) {
//            City current = pq.poll();
//            if (!visited.add(current)) continue;
//
//            if (current.equals(end)) break;
//
//            for (Route route : graph.getAdjList().get(current)) {
//                City neighbor = route.getDestination();
//                double newDist = dist.get(current) + route.getDistance();
//                if (newDist < dist.get(neighbor)) {
//                    dist.put(neighbor, newDist);
//                    prev.put(neighbor, current);
//                    pq.add(neighbor);
//                }
//            }
//        }
//
//        List<City> path = new ArrayList<>();
//        for (City at = end; at != null; at = prev.get(at)) {
//            path.add(at);
//        }
//        Collections.reverse(path);
//        return new PathResult(path, dist.get(end));
//    }
//}
