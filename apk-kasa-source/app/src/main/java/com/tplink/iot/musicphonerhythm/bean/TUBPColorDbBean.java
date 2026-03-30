package com.tplink.iot.musicphonerhythm.bean;

import java.util.ArrayList;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class TUBPColorDbBean {

    @c("color_state")
    private ArrayList<Integer> colorState;

    @c("delta_db")
    private int deltaDb;

    public TUBPColorDbBean() {
    }

    public void setColorState(ArrayList<Integer> arrayList) {
        this.colorState = arrayList;
    }

    public void setDeltaDb(int i11) {
        this.deltaDb = i11;
    }

    public TUBPColorDbBean(ArrayList<Integer> arrayList, int i11) {
        this.colorState = arrayList;
        this.deltaDb = i11;
    }
}
