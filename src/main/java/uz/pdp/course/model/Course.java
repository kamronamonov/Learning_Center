package uz.pdp.course.model;

public class Course {
    private Integer id;
    private String name;
    private String level; // BEGINNER, INTERMEDIATE, ADVANCED
    private Double price;
    private Integer durationMonths;
    private String image;

    public Course() {
    }

    //kursni tez qoshish uchun konstruktor
    public Course(Integer id, String name, String level, Double price, Integer durationMonths, String image) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.price = price;
        this.durationMonths = durationMonths;
        this.image = image;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getDurationMonths() { return durationMonths; }
    public void setDurationMonths(Integer durationMonths) { this.durationMonths = durationMonths; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
