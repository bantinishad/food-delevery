package com.example.fooddeleveryapp;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class useradapterone extends RecyclerView.Adapter<useradapterone.userholder> {
    private List<userdataone> userDataList;
    public useradapterone(List<userdataone> userDataList){
        this.userDataList = userDataList;
    }
    @NonNull
    @Override
    public useradapterone.userholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cardlayoutone,parent,false);
        return new userholder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull useradapterone.userholder holder, int position){
        userdataone user = userDataList.get(position);
        holder.image.setImageResource(user.getImage());
        holder.name.setText(user.getName());





    }
    @Override
    public int getItemCount(){
        return userDataList.size();


    }
    public class userholder extends RecyclerView.ViewHolder{
        TextView name;
        ImageView image;

        public userholder(@NonNull View itemview){
            super(itemview);

            image = itemview.findViewById(R.id.imageone);
            name = itemview.findViewById(R.id.textone);
        }
    }




}
