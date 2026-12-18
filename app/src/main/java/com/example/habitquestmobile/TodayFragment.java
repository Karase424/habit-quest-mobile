package com.example.habitquestmobile;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TodayFragment extends Fragment {

    private RecyclerView recyclerView;
    private final List<RoutineModel> routineList = new ArrayList<>();
    private RoutineAdapter adapter;
    private final Long USER_ID = 1L; // Наш демо-пользователь

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_today, container, false);

        recyclerView = view.findViewById(R.id.recycler_routines);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new RoutineAdapter(routineList, this::completeRoutine);
        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fab_add_routine);
        fab.setOnClickListener(v -> showAddRoutineDialog());

        loadRoutines();
        return view;
    }

    private void loadRoutines() {
        RetrofitClient.getApiService().getTodayRoutines(USER_ID).enqueue(new Callback<List<RoutineModel>>() {
            @Override
            public void onResponse(@NonNull Call<List<RoutineModel>> call, @NonNull Response<List<RoutineModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    routineList.clear();
                    routineList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<RoutineModel>> call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Ошибка сети: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void completeRoutine(RoutineModel routine) {
        RetrofitClient.getApiService().completeRoutine(routine.getId()).enqueue(new Callback<Map<String, String>>() {
            @Override
            public void onResponse(@NonNull Call<Map<String, String>> call, @NonNull Response<Map<String, String>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(getContext(), response.body().get("result"), Toast.LENGTH_LONG).show();
//                    loadRoutines(); // Обновляем список и стрики
                }
            }

            @Override
            public void onFailure(@NonNull Call<Map<String, String>> call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Не удалось отметить рутину", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showAddRoutineDialog() {
        EditText input = new EditText(getContext());
        input.setHint("Например: Выпить стакан воды");

        new AlertDialog.Builder(getContext())
                .setTitle("Новая привычка")
                .setView(input)
                .setPositiveButton("Создать", (dialog, which) -> {
                    String title = input.getText().toString().trim();
                    if (!title.isEmpty()) {
                        createRoutineOnServer(title);
                    }
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void createRoutineOnServer(String title) {
        Map<String, String> body = Map.of("title", title, "scheduleType", "DAILY", "daysOfWeek", "1,2,3,4,5,6,7");
        RetrofitClient.getApiService().createRoutine(USER_ID, body).enqueue(new Callback<RoutineModel>() {
            @Override
            public void onResponse(@NonNull Call<RoutineModel> call, @NonNull Response<RoutineModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(getContext(), "Рутина добавлена!", Toast.LENGTH_SHORT).show();
                    routineList.add(response.body()); // Добавляем только новую рутину в конец списка
                    adapter.notifyItemInserted(routineList.size() - 1); // Плавно отрисовываем её
                }
            }

            @Override
            public void onFailure(@NonNull Call<RoutineModel> call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Ошибка создания", Toast.LENGTH_SHORT).show();
            }
        });
    }
}