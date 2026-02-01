package enums;

public enum Frequency {
    WEEKLY("щотижня"),
    MONTHLY("щомісяця"),
    YEARLY("щороку");
    private String name;

    Frequency(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
