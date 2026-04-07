package com.example.seminar.data.firebase;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseHelper {
    private static FirebaseHelper instance;

    private FirebaseHelper() {}

    public static synchronized FirebaseHelper getInstance() {
        if (instance == null) {
            instance = new FirebaseHelper();
        }
        return instance;
    }

    public FirebaseAuth getAuth() {
        return FirebaseAuth.getInstance();
    }

    public FirebaseFirestore getFirestore() {
        return FirebaseFirestore.getInstance();
    }

    public FirebaseDatabase getRealtimeDatabase() {
        return FirebaseDatabase.getInstance();
    }
}
