package FreelanceGO.main;

public class Client_ent extends Client {
    private String rne;
    public Client_ent() {
        super();
    }
    public Client_ent(String name, String lastName, String email, String id, boolean verify, String rne) {
        super(name, lastName, email, id, verify);
        this.rne = rne;
    }
    public String getRne() { return rne; }
    public void setRne(String rne) { this.rne = rne; }
}
