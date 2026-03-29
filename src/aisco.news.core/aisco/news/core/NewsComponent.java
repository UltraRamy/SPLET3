package aisco.news.core;

public abstract class NewsComponent implements News {

    protected int id;
    protected String title;
    protected String content;
    protected String date;
    protected String programName;
    protected String author;

    public NewsComponent() {}

    public NewsComponent(int id, String title, String content, String date, String programName, String author) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.date = date;
        this.programName = programName;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getDate() { return date; }
    public String getProgramName() { return programName; }
    public String getAuthor() { return author; }
}
