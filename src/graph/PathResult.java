// ========================
// File: PathResult.java
// ========================
package graph;

import java.util.List;

public class PathResult {
    private List<City> path;
    private double totalDistance;

    public PathResult(List<City> path, double totalDistance) {
        this.path = path;
        this.totalDistance = totalDistance;
    }

    public List<City> getPath() { return path; }
    public double getTotalDistance() { return totalDistance; }
}
