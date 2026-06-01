package com.example.myapplication;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.ViewHolder> {

    private List<Alarm> alarms;
    private final String[] daysOfWeek = {"M", "Tu", "W", "Th", "F", "Sa", "Su"};

    public AlarmAdapter(List<Alarm> alarms) {
        this.alarms = alarms;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alarm, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Alarm alarm = alarms.get(position);

        // Format Time: HH:mm AM/PM
        int hour = alarm.getHour();
        String amPm = (hour >= 12) ? "PM" : "AM";
        int displayHour = (hour > 12) ? (hour - 12) : (hour == 0 ? 12 : hour);
        holder.time.setText(String.format(Locale.getDefault(), "%d:%02d", displayHour, alarm.getMinute()));
        holder.amPm.setText(amPm);

        holder.label.setText(alarm.getLabel());

        // Format Days
        StringBuilder daysBuilder = new StringBuilder();
        for (String day : daysOfWeek) {
            daysBuilder.append(day).append(" ");
        }
        SpannableString spannableDays = new SpannableString(daysBuilder.toString().trim());
        
        int currentPos = 0;
        boolean[] selectedDays = alarm.getDays();
        for (int i = 0; i < daysOfWeek.length; i++) {
            int start = currentPos;
            int end = start + daysOfWeek[i].length();
            if (selectedDays[i]) {
                spannableDays.setSpan(new ForegroundColorSpan(Color.parseColor("#FF4081")), start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            } else {
                spannableDays.setSpan(new ForegroundColorSpan(Color.GRAY), start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            currentPos = end + 1; // +1 for space
        }
        holder.days.setText(spannableDays);
    }

    @Override
    public int getItemCount() {
        return alarms.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView time;
        TextView amPm;
        TextView label;
        TextView days;

        public ViewHolder(View itemView) {
            super(itemView);
            time = itemView.findViewById(R.id.txtTime);
            amPm = itemView.findViewById(R.id.txtAmPm);
            label = itemView.findViewById(R.id.txtLabel);
            days = itemView.findViewById(R.id.txtDays);
        }
    }
}