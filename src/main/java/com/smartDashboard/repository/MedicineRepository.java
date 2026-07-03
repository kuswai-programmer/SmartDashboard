package com.smartDashboard.repository;
import com.google.firebase.database.*;
import com.smartDashboard.model.MedicineData;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class MedicineRepository {


      private final DatabaseReference reference = FirebaseDatabase.getInstance().getReference("medicine");

     public void listenToFirebase(Consumer<Map<String, MedicineData>> callback) {

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                Map<String, MedicineData> data = new HashMap<>();
                for (DataSnapshot child : snapshot.getChildren()) {
                    MedicineData medicineData = child.getValue(MedicineData.class);
                    data.put(child.getKey(), medicineData);
                }
                callback.accept(data);

            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                System.err.println("The read failed: " + databaseError.toException());

            }
        });
     }



     // this function send data for new medicines to firebase

    public void sendNewMedicineToFirebase(MedicineData newMedicine) {

         DatabaseReference newReference = FirebaseDatabase.getInstance().getReference("medicine/"+newMedicine.getName());
         newMedicine.setAmount(0);
         newMedicine.setWeight(0.0);
         newMedicine.setLastUpdated(new SimpleDateFormat(("yyyy-MM-dd HH:mm:ss")).format(new Date()));
         newReference.setValueAsync(newMedicine);

    }



}