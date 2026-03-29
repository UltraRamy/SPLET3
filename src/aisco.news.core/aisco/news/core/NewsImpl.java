package aisco.news.core;

public class NewsImpl extends NewsComponent {

    public NewsImpl(int id, String title, String content, String date, String programName, String author) {
        super(id, title, content, date, programName, author);
    }

    public String toString() {
        return "\n[News #" + id + "] " + title +
               "\n  Date    : " + date +
               "\n  Program : " + programName +
               "\n  Author  : " + author +
               "\n  Content : " + content;
    }
}
