import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public class Article {
    private String id;
    private String title;
    private String author;

    @JsonFormat(pattern = "yyyy-MM-dd") // Formater la date
    private String date;

    private String content;
    private List<String> tags;

    // Getters et Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "Article{id='" + id + "', title='" + title + "', author='" + author + "', date='" + date + "', content='" + content + "', tags=" + tags + "}";
    }
}
