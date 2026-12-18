package com.example.habitquestmobile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RoutineAdapter extends RecyclerView.Adapter<RoutineAdapter.ViewHolder> {

    public interface OnCompleteClickListener {
        void onCompleteClick(RoutineModel routine);
    }

    private final List<RoutineModel> routines;
    private final OnCompleteClickListener listener;

    public RoutineAdapter(List<RoutineModel> routines, OnCompleteClickListener listener) {
        this.routines = routines;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_routine, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RoutineModel item = routines.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvStreak.setText("🔥 Серия: " + item.getCurrentStreak() + " дн.");

        if (item.isCompleted()) {
            holder.btnComplete.setText("✓ Сделано");
            holder.btnComplete.setEnabled(false);
            holder.btnComplete.setBackgroundColor(android.graphics.Color.parseColor("#16A34A"));
        } else {
            holder.btnComplete.setText("Готово");
            holder.btnComplete.setEnabled(true);
            holder.btnComplete.setBackgroundColor(android.graphics.Color.parseColor("#4F46E5"));
        }

        holder.btnComplete.setOnClickListener(v -> {
            item.setCompleted(true); // Запоминаем в модели, что задача выполнена
            notifyItemChanged(position); // Перерисовываем только эту карточку
            listener.onCompleteClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return routines.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvStreak;
        Button btnComplete;

        ViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_routine_title);
            tvStreak = itemView.findViewById(R.id.tv_streak);
            btnComplete = itemView.findViewById(R.id.btn_complete);
        }
    }
}

