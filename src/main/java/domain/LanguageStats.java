package domain;

public class LanguageStats {
    private String language;
    private long count;
    private double percentage;

    public LanguageStats(String language, long count, double percentage) {
        this.language = language;
        this.count = count;
        this.percentage = percentage;
    }

    public String getLanguage() {
        return language;
    }

    public long getCount() {
        return count;
    }

    public double getPercentage() {
        return percentage;
    }

    @Override
    public String toString() {
        return language + " (" + String.format("%.1f", percentage) + "%)";
    }
}
