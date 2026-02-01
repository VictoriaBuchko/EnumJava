package enums;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
        Human h1 = new Human("Віка", "Бучко", LocalDate.of(2005, 6, 27));
        Human h2 = new Human("Іван", "Петренко", LocalDate.of(2000, 7, 7));
        Human h3 = new Human("Марія", "Петренко", LocalDate.of(1995, 3, 15));

        Article a1 = new Article(h1, "Природа", 10);
        Article a2 = new Article(h2, "Котики", 25);
        Article a3 = new Article(h3, "Собачки", 30);
        Article a4 = new Article(h1, "Тварини", 22);

        Magazine magazine = new Magazine("Природа і тварини", Frequency.MONTHLY, LocalDate.now(), 5000);

        Article[] articles = {a1, a2, a3, a4};
        magazine.setArticles(articles);
        magazine.printInfo();

        magazine.printTop2ArticlesByPages();
    }
}
