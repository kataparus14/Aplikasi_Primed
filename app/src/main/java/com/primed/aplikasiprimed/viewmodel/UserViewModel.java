// File: com.primed.aplikasiprimed.viewmodel.UserViewModel.java
package com.primed.aplikasiprimed.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.primed.aplikasiprimed.database.entity.UserEntity;
import com.primed.aplikasiprimed.repository.UserRepository;

public class UserViewModel extends AndroidViewModel {
    private final UserRepository repository;
    private final LiveData<UserEntity> userProfile;

    public UserViewModel(Application application) {
        super(application);
        repository = new UserRepository(application);
        userProfile = repository.getUserProfile();
    }

    public LiveData<UserEntity> getUserProfile() {
        return userProfile;
    }

    public void updateHealthScore(int score) {
        repository.updateHealthScore(score);
    }
}