package lab3;

public class Product implements java.lang.Comparable<Product> {

    private String article;
    private String name;
    private double price;

    public Product(String article, String name, double price) {
        this.article = article;
        this.name = name;
        this.price = price;
    }

    public String getArticle() {
        return article;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int compareTo(Product other) {
        return this.name.compareTo(other.name);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return java.util.Objects.equals(article, product.article);
    }

    public int hashCode() {
        return java.util.Objects.hash(article);
    }

    public String toString() {
        return article + " | " + name + " | " + price;
    }
}