package com.commit451.nativestackblur;

import android.graphics.Bitmap;
import com.enrique.stackblur.NativeBlurProcess;

/* JADX INFO: loaded from: classes.dex */
public class NativeStackBlur {
    public static Bitmap process(Bitmap bitmap, int i11) {
        return new NativeBlurProcess().blur(bitmap, i11);
    }
}
