package com.tplink.hellotp.ui;

import android.content.Context;
import android.graphics.Typeface;
import com.tplink.hellotp.util.r;
import java.util.Hashtable;

/* JADX INFO: compiled from: Typefaces.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Hashtable<String, Typeface> f22627a = new Hashtable<>();

    public static Typeface a(Context context, String str) {
        Typeface typeface;
        Hashtable<String, Typeface> hashtable = f22627a;
        synchronized (hashtable) {
            if (!hashtable.containsKey(str)) {
                try {
                    hashtable.put(str, Typeface.createFromAsset(context.getAssets(), str));
                } catch (Exception e11) {
                    r.b("Typefaces", "Could not get typeface '" + str + "' because " + e11.getMessage());
                    return null;
                }
            }
            typeface = hashtable.get(str);
        }
        return typeface;
    }
}
