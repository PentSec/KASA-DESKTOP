package com.tplink.iot.Utils;

import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: DirectionUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {
    public static int[] a(int i11) {
        int[] iArr = new int[2];
        if (i11 == 0) {
            iArr[0] = R.anim.slide_in_right;
            iArr[1] = R.anim.slide_out_left;
        } else if (i11 == 1) {
            iArr[0] = R.anim.pop_up_in;
            iArr[1] = R.anim.pop_up_out;
        } else if (i11 == 2) {
            iArr[0] = 17432576;
            iArr[1] = 17432577;
        } else if (i11 == 4) {
            iArr[0] = R.anim.fragment_in_left;
            iArr[1] = R.anim.fragment_out_right;
        } else if (i11 == 3) {
            iArr[0] = R.anim.fragment_in_right;
            iArr[1] = R.anim.fragment_out_left;
        }
        return iArr;
    }
}
