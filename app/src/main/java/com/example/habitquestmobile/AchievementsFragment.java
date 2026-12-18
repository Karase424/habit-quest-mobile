package com.example.habitquestmobile;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.card.MaterialCardView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AchievementsFragment extends Fragment {

    private MaterialCardView card1, card2, card3;
    private TextView tvTitle1, tvTitle2, tvTitle3;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_achievements, container, false);

        card1 = view.findViewById(R.id.card_ach_1);
        card2 = view.findViewById(R.id.card_ach_2);
        card3 = view.findViewById(R.id.card_ach_3);
        tvTitle1 = view.findViewById(R.id.tv_ach_1_title);
        tvTitle2 = view.findViewById(R.id.tv_ach_2_title);
        tvTitle3 = view.findViewById(R.id.tv_ach_3_title);

        loadAchievements();
        return view;
    }

    private void loadAchievements() {
        RetrofitClient.getApiService().getProfile(1L).enqueue(new Callback<ProfileModel>() {
            @Override
            public void onResponse(@NonNull Call<ProfileModel> call, @NonNull Response<ProfileModel> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getAchievements() != null) {
                    for (ProfileModel.AchievementModel ach : response.body().getAchievements()) {
                        if ("Первый шаг".equals(ach.getName())) unlockCard(card1, tvTitle1, "⭐ Первый шаг");
                        if ("Железная воля".equals(ach.getName())) unlockCard(card2, tvTitle2, "🏆 Железная воля");
                        if ("Мастер привычек".equals(ach.getName())) unlockCard(card3, tvTitle3, "👑 Мастер привычек");
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<ProfileModel> call, @NonNull Throwable t) {}
        });
    }

    private void unlockCard(MaterialCardView card, TextView title, String unlockedText) {
        card.setCardBackgroundColor(Color.parseColor("#FEF9C3")); // Золотистый фон для открытой ачивки
        title.setText(unlockedText);
        title.setTextColor(Color.parseColor("#854D0E"));
    }
}