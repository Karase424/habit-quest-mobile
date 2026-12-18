package com.example.habitquestmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileFragment extends Fragment {

    private TextView tvUsername, tvLevel, tvXpText, tvTotalCompleted;
    private ProgressBar progressXp;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvUsername = view.findViewById(R.id.tv_username);
        tvLevel = view.findViewById(R.id.tv_level);
        tvXpText = view.findViewById(R.id.tv_xp_text);
        tvTotalCompleted = view.findViewById(R.id.tv_total_completed);
        progressXp = view.findViewById(R.id.progress_xp);

        loadProfile();
        return view;
    }

    private void loadProfile() {
        RetrofitClient.getApiService().getProfile(1L).enqueue(new Callback<ProfileModel>() {
            @Override
            public void onResponse(@NonNull Call<ProfileModel> call, @NonNull Response<ProfileModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ProfileModel p = response.body();
                    tvUsername.setText("@" + p.getUsername());
                    tvLevel.setText("Уровень " + p.getLevel());
                    tvTotalCompleted.setText(String.valueOf(p.getTotalCompleted()));

                    int currentLevelXp = p.getXp() % 100;
                    progressXp.setMax(100);
                    progressXp.setProgress(currentLevelXp);
                    tvXpText.setText(p.getXp() + " / " + p.getNextLevelXp() + " XP");
                }
            }

            @Override
            public void onFailure(@NonNull Call<ProfileModel> call, @NonNull Throwable t) {}
        });
    }
}

