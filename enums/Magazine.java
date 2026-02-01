package enums;

import java.time.LocalDate;
import java.util.Arrays;

public class Magazine {
    private String name;
    private Frequency frequency;
    private LocalDate releaseDate;
    private int circulation;
    private Article[] articles;

    public Magazine() {
        this.name = "";
        this.frequency = null;
        this.releaseDate = null;
        this.circulation = 0;
        this.articles = new Article[0];
    }
    public Magazine(String name, Frequency frequency, LocalDate releaseDate, int circulation) {
        this.name = name;
        this.frequency = frequency;
        this.releaseDate = releaseDate;
        this.circulation = circulation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Frequency getFrequency() {
        return frequency;
    }

    public void setFrequency(Frequency frequency) {
        this.frequency = frequency;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getCirculation() {
        return circulation;
    }

    public void setCirculation(int circulation) {
        this.circulation = circulation;
    }

    public Article[] getArticles() {
        return articles;
    }

    public void setArticles(Article[] articles) {
        this.articles = articles;
    }

    public void printInfo() {
        System.out.println("Журнал: " + name);
        System.out.println("Періодичність: " + frequency.getName());
        System.out.println("Дата виходу: " + releaseDate);
        System.out.println("Тираж: " + circulation);
    }


    public void printTop2ArticlesByPages() {
        if (articles == null || articles.length == 0) {
            System.out.println("У журналі немає статей");
            return;
        }

        if (articles.length == 1) {
            System.out.println("\nУ журналі тільки 1 стаття");
            articles[0].printInfo();
            return;
        }

        //сорт статті за кількістю сторінок від більшого до меншого
        Article[] sorted = Arrays.copyOf(articles, articles.length);

        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - i - 1; j++) {
                if (sorted[j].getPages() < sorted[j + 1].getPages()) {
                    Article temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        System.out.println("Топ 2 статті з мах кількістю сторінок");

        System.out.println("1 місце:");
        sorted[0].printInfo();

        System.out.println("\n2 місце:");
        sorted[1].printInfo();
    }
}