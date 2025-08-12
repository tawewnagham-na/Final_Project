package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AuthorAdapter extends RecyclerView.Adapter<AuthorAdapter.AuthorViewHolder>{
   private Context context;
    private List<String> authorList;

    public AuthorAdapter(Context context,List<String> authorList) {
        this.context=context;
        this.authorList = authorList;
    }

    @NonNull
    @Override
    public AuthorAdapter.AuthorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        AuthorViewHolder holder =new AuthorViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull AuthorAdapter.AuthorViewHolder holder, int position) {
        holder.authorName.setText(authorList.get(position));
    }

    @Override
    public int getItemCount() {
        return authorList.size();
    }

    public class AuthorViewHolder extends RecyclerView.ViewHolder {
        TextView authorName;
        public AuthorViewHolder(@NonNull View itemView) {
            super(itemView);
            authorName = itemView.findViewById(android.R.id.text1);
        }
    }
}
