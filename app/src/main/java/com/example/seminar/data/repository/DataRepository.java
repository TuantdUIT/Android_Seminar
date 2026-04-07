package com.example.seminar.data.repository;

import androidx.lifecycle.MutableLiveData;
import com.example.seminar.data.firebase.FirebaseHelper;
import com.example.seminar.utils.Resource;
import com.google.firebase.firestore.FirebaseFirestore;

public class DataRepository extends BaseRepository {
    private final FirebaseFirestore db;

    public DataRepository() {
        this.db = FirebaseHelper.getInstance().getFirestore();
    }

    // Ví dụ về hàm lấy dữ liệu mẫu
    public void fetchData(MutableLiveData<Resource<String>> liveData) {
        liveData.setValue(Resource.loading(null));
        db.collection("test").document("data")
            .get()
            .addOnSuccessListener(documentSnapshot -> {
                if(documentSnapshot.exists()) {
                    liveData.setValue(Resource.success(documentSnapshot.getString("value")));
                } else {
                    liveData.setValue(Resource.error("No data found", null));
                }
            })
            .addOnFailureListener(e -> liveData.setValue(Resource.error(e.getMessage(), null)));
    }
}
