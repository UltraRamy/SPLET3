package aisco.news.core;

public abstract class NewsDecorator extends NewsComponent {

    protected NewsComponent record;

    public NewsDecorator(NewsComponent record) {
        this.record = record;
    }

    public int getId() { return record.getId(); }
    public String getTitle() { return record.getTitle(); }
    public String getContent() { return record.getContent(); }
    public String getDate() { return record.getDate(); }
    public String getProgramName() { return record.getProgramName(); }
    public String getAuthor() { return record.getAuthor(); }
}
