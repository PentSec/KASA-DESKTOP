package com.tplink.libtpappcommonmedia.bean.detect;

import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: classes6.dex */
public class DetectUnit {
    public int bottom;
    public int left;
    public byte[] rectUnit = new byte[9];
    public int right;
    public int top;
    public int type;

    public void readDetectUnit() {
        byte[] bArr = this.rectUnit;
        this.type = bArr[0] & 255;
        this.left = ((bArr[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bArr[2] & 255);
        this.top = ((bArr[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bArr[4] & 255);
        this.right = ((bArr[5] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bArr[6] & 255);
        this.bottom = ((bArr[7] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bArr[8] & 255);
    }

    public String toString() {
        return "DetectUnit{type=" + this.type + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + '}';
    }
}
