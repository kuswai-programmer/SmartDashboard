package com.smartDashboard.configuration;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

import java.io.InputStream;

public class FirebaseConfig {

    public static void configure() {

        try{

            ClassLoader classLoader = FirebaseConfig.class.getClassLoader();
            InputStream serviceAccount = classLoader.getResourceAsStream("smart-medicine-store-firebase-adminsdk-fbsvc-506926c6d0.JSON");

            assert serviceAccount != null;
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl("https://smart-medicine-store-default-rtdb.firebaseio.com")
                    .build();

            FirebaseApp.initializeApp(options);
            System.out.println("Firebase App Initialized");

        } catch (java.io.IOException e) {
            System.out.println("Firebase App Initialization Failed" + e.getMessage());

        }

    }
}