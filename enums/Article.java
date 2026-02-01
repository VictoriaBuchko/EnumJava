package enums;

public class Article {
    private Human author;
    private String title;
    private int pages;

    public Article() {
        this.author = null;
        this.title = "";
        this.pages = 0;
    }

    public Article(Human author, String title, int pages) {
        this.author = author;
        this.title = title;
        this.pages = pages;
    }

    public Human getAuthor() {
        return author;
    }

    public void setAuthor(Human author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void printInfo() {
        System.out.println("Стаття: " + title);
        System.out.println("Автор: " + author.name());
        System.out.println("Сторінок: " + pages);
    }
}