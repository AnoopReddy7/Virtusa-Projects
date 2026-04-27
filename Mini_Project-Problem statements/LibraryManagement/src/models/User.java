package models;

public class User {
    private int id;
    private String name;
    private String contactInfo;

    public User(int id, String name, String contactInfo) {
        this.id = id;
        this.name = name;
        this.contactInfo = contactInfo;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getContactInfo() { return contactInfo; }

    public String toCSV() {
        return id + "," + name + "," + contactInfo;
    }

    public static User fromCSV(String csv) {
        String[] parts = csv.split(",");
        return new User(Integer.parseInt(parts[0]), parts[1], parts[2]);
    }
}
