package FreelanceGO.main;

public class Client {
    private String name;
    private String lastName;
    private String email;
    private String id;
    private boolean verify;
    public Client() {}
    public Client(String name, String lastName, String email, String id, boolean verify) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.id = id;
        this.verify = verify;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public boolean isVerify() { return verify; }
    public void setVerify(boolean verify) { this.verify = verify; }
}
