package com.googlecode.mp4parser.authoring.tracks.h264;

/* JADX INFO: loaded from: classes2.dex */
public enum SliceHeader$SliceType {
    P,
    B,
    I,
    SP,
    SI;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static SliceHeader$SliceType[] valuesCustom() {
        SliceHeader$SliceType[] sliceHeader$SliceTypeArrValuesCustom = values();
        int length = sliceHeader$SliceTypeArrValuesCustom.length;
        SliceHeader$SliceType[] sliceHeader$SliceTypeArr = new SliceHeader$SliceType[length];
        System.arraycopy(sliceHeader$SliceTypeArrValuesCustom, 0, sliceHeader$SliceTypeArr, 0, length);
        return sliceHeader$SliceTypeArr;
    }
}
