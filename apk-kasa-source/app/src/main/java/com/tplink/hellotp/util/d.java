package com.tplink.hellotp.util;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static String a(AssetManager assetManager, String str) {
        if (assetManager == null) {
            return null;
        }
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
