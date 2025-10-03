package com.example.fooddeleveryapp;

import java.util.List;

public class userdatatwo {
    private List<Integer> imageList; // multiple images
    private String textone;
    private String btnone;
    private String btntwo;
    private String btnthree;
    private String btnfour;

    public userdatatwo(List<Integer> imageList, String textone, String btnone, String btntwo, String btnthree, String btnfour) {
        this.imageList = imageList;
        this.textone = textone;
        this.btnone = btnone;
        this.btntwo = btntwo;
        this.btnthree = btnthree;
        this.btnfour = btnfour;
    }

    public List<Integer> getImageList() {
        return imageList;
    }

    public String getTextone() {
        return textone;
    }

    public String getBtnone() {
        return btnone;
    }

    public String getBtntwo() {
        return btntwo;
    }

    public String getBtnthree() {
        return btnthree;
    }

    public String getBtnfour() {
        return btnfour;
    }
}
