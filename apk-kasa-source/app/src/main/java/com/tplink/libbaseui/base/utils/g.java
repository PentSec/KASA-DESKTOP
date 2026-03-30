package com.tplink.libbaseui.base.utils;

/* JADX INFO: compiled from: DirectionUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static int[] a(int i11) {
        int[] iArr = new int[2];
        if (i11 == 0) {
            iArr[0] = rz.b.slide_in_right;
            iArr[1] = rz.b.slide_out_left;
        } else if (i11 == 1) {
            iArr[0] = rz.b.pop_up_in;
            iArr[1] = rz.b.pop_up_out;
        } else if (i11 == 2) {
            iArr[0] = 17432576;
            iArr[1] = 17432577;
        } else if (i11 == 4) {
            iArr[0] = rz.b.push_in_from_left;
            iArr[1] = rz.b.push_out_to_right;
        } else if (i11 == 3) {
            iArr[0] = rz.b.push_in_from_right;
            iArr[1] = rz.b.push_out_to_left;
        }
        return iArr;
    }
}
