package com.example.fooddeleveryapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.denzcoskun.imageslider.constants.ScaleTypes;

import java.util.ArrayList;
import java.util.List;

public class useradaptertwo extends RecyclerView.Adapter<useradaptertwo.userholderone> {
    private List<userdatatwo> userDataList;

    public useradaptertwo(List<userdatatwo> userDataList){
        this.userDataList = userDataList;
    }

    @NonNull
    @Override
    public userholderone onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cardlayoutbtnone,parent,false);
        return new userholderone(view);
    }

    @Override
    public void onBindViewHolder(@NonNull userholderone holder, int position){
        userdatatwo user = userDataList.get(position);

        // ImageSlider setup
        List<SlideModel> slideModels = new ArrayList<>();
        for (int img : user.getImageList()) {
            slideModels.add(new SlideModel(img, ScaleTypes.CENTER_CROP));
        }
        holder.imageSlider.setImageList(slideModels, ScaleTypes.CENTER_CROP);

        holder.textone.setText(user.getTextone());
        holder.btnone.setText(user.getBtnone());
        holder.btntwo.setText(user.getBtntwo());
        holder.btnthree.setText(user.getBtnthree());
        holder.btnfour.setText(user.getBtnfour());
    }

    @Override
    public int getItemCount(){
        return userDataList.size();
    }

    public class userholderone extends RecyclerView.ViewHolder{
        TextView textone,btnone,btntwo,btnthree,btnfour;
        ImageSlider imageSlider;

        public userholderone(@NonNull View itemview){
            super(itemview);

            imageSlider = itemview.findViewById(R.id.image_slider);
            textone = itemview.findViewById(R.id.textone);
            btnone = itemview.findViewById(R.id.btnone);
            btntwo = itemview.findViewById(R.id.btntwo);
            btnthree = itemview.findViewById(R.id.btnthree);
            btnfour = itemview.findViewById(R.id.btnfour);
        }
    }
}
