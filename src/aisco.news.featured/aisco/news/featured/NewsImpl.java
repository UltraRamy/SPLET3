package aisco.news.featured;

import aisco.news.core.NewsComponent;
import aisco.news.core.NewsDecorator;

public class NewsImpl extends NewsDecorator {

    private boolean isFeatured;

    public NewsImpl(NewsComponent record, boolean isFeatured) {
        super(record);
        this.isFeatured = isFeatured;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public String toString() {
        String featuredTag = isFeatured ? " [FEATURED]" : "";
        return "\n[News #" + record.getId() + "]" + featuredTag + " " + record.getTitle() +
               "\n  Date    : " + record.getDate() +
               "\n  Program : " + record.getProgramName() +
               "\n  Author  : " + record.getAuthor() +
               "\n  Content : " + record.getContent() +
               "\n  Featured: " + isFeatured;
    }
}
