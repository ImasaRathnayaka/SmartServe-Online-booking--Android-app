package com.example.smartserve;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartserve.model.ServiceItem;

import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(ServiceItem item);
    }

    private List<ServiceItem> serviceList;
    private final OnBookClickListener listener;

    public ServiceAdapter(List<ServiceItem> serviceList, OnBookClickListener listener) {
        this.serviceList = serviceList;
        this.listener = listener;
    }

    public void updateList(List<ServiceItem> newList) {
        this.serviceList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        ServiceItem item = serviceList.get(position);
        holder.tvServiceTitle.setText(item.getTitle());
        holder.tvSectorCategory.setText(item.getSector() + " • " + item.getCategory());

        if ("Government".equalsIgnoreCase(item.getSector())) {
            holder.tvSectorCategory.setBackgroundResource(R.drawable.bg_badge_gov);
            holder.tvSectorCategory.setTextColor(
                    holder.itemView.getContext().getColor(R.color.ss_gov_text));
        } else {
            holder.tvSectorCategory.setBackgroundResource(R.drawable.bg_badge_priv);
            holder.tvSectorCategory.setTextColor(
                    holder.itemView.getContext().getColor(R.color.ss_priv_text));
        }

        holder.tvLocationFee.setText(item.getLocation() + " • " + item.getFeeInfo());
        holder.btnBookService.setOnClickListener(v -> listener.onBookClick(item));
    }

    @Override
    public int getItemCount() {
        return serviceList.size();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        TextView tvServiceTitle, tvSectorCategory, tvLocationFee;
        Button btnBookService;

        ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvServiceTitle = itemView.findViewById(R.id.tvServiceTitle);
            tvSectorCategory = itemView.findViewById(R.id.tvSectorCategory);
            tvLocationFee = itemView.findViewById(R.id.tvLocationFee);
            btnBookService = itemView.findViewById(R.id.btnBookService);
        }
    }
}