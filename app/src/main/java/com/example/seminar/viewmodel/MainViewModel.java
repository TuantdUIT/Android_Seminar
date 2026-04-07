package com.example.seminar.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.seminar.data.repository.DataRepository;
import com.example.seminar.utils.Resource;

public class MainViewModel extends BaseViewModel {
    private final DataRepository repository;
    private final MutableLiveData<Resource<String>> dataResult = new MutableLiveData<>();

    public MainViewModel() {
        this.repository = new DataRepository();
    }

    public LiveData<Resource<String>> getDataResult() {
        return dataResult;
    }

    public void loadData() {
        repository.fetchData(dataResult);
    }
}
