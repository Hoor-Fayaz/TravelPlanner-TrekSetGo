package graph;

public class Route {
    private City from;
    private City to;
    private double distance; // in kilometers
    private double duration; // in minutes

    public Route(City from, City to, double distance, double duration) {
        this.from = from;
        this.to = to;
        this.distance = distance;
        this.duration = duration;
    }

    public City getFrom() {
        return from;
    }

    public City getTo() {
        return to;
    }

    public double getDistance() {
        return distance;
    }

    public double getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return from.getName() + " → " + to.getName() + " (" + distance + " km, " + duration + " min)";
    }
}
