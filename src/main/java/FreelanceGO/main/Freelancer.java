package FreelanceGO.main;

public class Freelancer {
    private String name;
    private String lastName;
    private String email;
    private String id;
    private String cin;
    private boolean verify;
    public Freelancer() {}
    public Freelancer(String name, String lastName, String email, String id, String cin, boolean verify) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.id = id;
        this.cin = cin;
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

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public boolean isVerify() { return verify; }
    public void setVerify(boolean verify) { this.verify = verify; }
}
