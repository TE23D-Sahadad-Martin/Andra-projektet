public class Magazine extends Media {

    private int issueNumber;
    private String category;
    private int publishedYear;

    public Magazine(String id, String title, int issueNumber, String category, int publishedYear, boolean isAvailable) {
        super(id, title, isAvailable);
        this.issueNumber = issueNumber;
        this.category = category;
        this.publishedYear = publishedYear;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getCategory() {
        return category;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    @Override
    public String toString() {
        return "TIDNING | ID: " + getId()
             + " | Titel: " + getTitle()
             + " | Nummer: " + issueNumber
             + " | Kategori: " + category
             + " | År: " + publishedYear
             + " | Tillgänglig: " + (isAvailable() ? "Ja" : "Nej");
    }
}