public class Client {
    private int id;
    private int userId;
    private String name;
    private int age;
    private String gender;
    private String phone;

    public Client(int id, int userId, String name, int age, String gender, String phone) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }
    // геттеры и сеттеры
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhone(String phone) { this.phone = phone; }
}