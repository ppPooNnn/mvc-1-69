package model;

public class Contestant {
    private String id;
    private String name;
    private String performance;
    private Status status;

    public Contestant(String id, String name, String performance, Status status) {
        this.id = id;
        this.name = name;
        this.performance = performance;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPerformance() {
        return performance;
    }

    public Status getStatus() {
        return status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPerformance(String performance) {
        this.performance = performance;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
