package model;
public class Task {
    private String title;
    private String importance;
    private String detail;
    private String deadLine;
    public String getTitle() {
        return title;
    }
    public String getImportance() {
        return importance;
    }
    public String getDetail() {
        return detail;
    }
    public String getDeadline() {
        return deadLine;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setImportance(String importance) {
        this.importance = importance;
    }
    public void setDetail(String detail) {
        this.detail = detail;
    }
    public void setDeadline(String deadLine) {
        this.deadLine = deadLine;
    }
}