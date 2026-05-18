package FreelanceGO.main;

public class Main {
    public static void main(String[] args) {
        try {
            FirebaseConfig.initFirebase();

            Freelancer developer = new Freelancer(
                    "Owais",
                    "Dev",
                    "owais.dev@email.com",
                    "freelancer_owais",
                    "09876543",
                    false
            );
            FirebaseConfig.createFreelancer(developer);

            Client_inv individualClient = new Client_inv(
                    "Youssef",
                    "Ben Ali",
                    "youssef@email.com",
                    "client_individual_01",
                    false,
                    "12345678"
            );
            FirebaseConfig.createClientInv(individualClient);

            Client_ent enterpriseClient = new Client_ent(
                    "Sami",
                    "Trabelsi",
                    "contact@innovate-tech.tn",
                    "client_enterprise_01",
                    true,
                    "1593574M"
            );
            FirebaseConfig.createClientEnt(enterpriseClient);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
