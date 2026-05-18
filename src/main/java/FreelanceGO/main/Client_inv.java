package FreelanceGO.main;

public class Client_inv extends Client {
    private String cin;
    public Client_inv() {
        super();
    }
    public Client_inv(String name, String lastName, String email, String id, boolean verify, String cin) {
        super(name, lastName, email, id, verify);
        this.cin = cin;
    }
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
}
