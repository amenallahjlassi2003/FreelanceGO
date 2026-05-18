package FreelanceGO.main;

import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.FileInputStream;
import java.io.IOException;

public class FirebaseConfig {
    public static void initFirebase() throws IOException {
        if (FirebaseApp.getApps().isEmpty()) {
            FileInputStream serviceAccount = new FileInputStream("serviceAccountKey.json");
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();
            FirebaseApp.initializeApp(options);
            System.out.println("[INFO] Firebase Connected Successfully.");
        }
    }
    public static void createFreelancer(Freelancer freelancer) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("freelancers").document(freelancer.getId()).set(freelancer).get();
        System.out.println("[CREATE] Saved freelancer: " + freelancer.getId());
    }
    public static Freelancer readFreelancer(String id) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        DocumentReference docRef = db.collection("freelancers").document(id);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        DocumentSnapshot document = future.get();

        if (document.exists()) {
            return document.toObject(Freelancer.class);
        } else {
            System.out.println("[READ] No freelancer found with ID: " + id);
            return null;
        }
    }

    public static void updateFreelancer(Freelancer freelancer) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("freelancers").document(freelancer.getId()).set(freelancer).get();
        System.out.println("[UPDATE] Modified freelancer data: " + freelancer.getId());
    }
    public static void deleteFreelancer(String id) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("freelancers").document(id).delete().get();
        System.out.println("[DELETE] Removed freelancer record: " + id);
    }

    public static void createClientInv(Client_inv client) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("clients").document(client.getId()).set(client).get();
        System.out.println("[CREATE] Saved individual client: " + client.getId());
    }

    public static Client_inv readClientInv(String id) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        DocumentReference docRef = db.collection("clients").document(id);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        DocumentSnapshot document = future.get();
        if (document.exists()) {
            return document.toObject(Client_inv.class);
        } else {
            System.out.println("[READ] No individual client found with ID: " + id);
            return null;
        }
    }

    public static void updateClientInv(Client_inv client) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("clients").document(client.getId()).set(client).get();
        System.out.println("[UPDATE] Modified individual client: " + client.getId());
    }

    public static void createClientEnt(Client_ent client) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("clients").document(client.getId()).set(client).get();
        System.out.println("[CREATE] Saved enterprise client: " + client.getId());
    }

    public static Client_ent readClientEnt(String id) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        DocumentReference docRef = db.collection("clients").document(id);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        DocumentSnapshot document = future.get();
        if (document.exists()) {
            return document.toObject(Client_ent.class);
        } else {
            System.out.println("[READ] No enterprise client found with ID: " + id);
            return null;
        }
    }

    public static void updateClientEnt(Client_ent client) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("clients").document(client.getId()).set(client).get();
        System.out.println("[UPDATE] Modified enterprise client: " + client.getId());
    }

    public static void deleteClient(String id) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("clients").document(id).delete().get();
        System.out.println("[DELETE] Removed client record: " + id);
    }
}
