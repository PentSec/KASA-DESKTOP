package com.tplink.libtpmediastatistics;

import com.google.gson.Gson;
import com.google.gson.h;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes6.dex */
public class MediaJsonUtils {
    public static final String DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
    private static Gson gson;
    private static com.google.gson.c gsonBuilder = new com.google.gson.c().c();
    private static com.google.gson.c prettyGsonBuilder = new com.google.gson.c().c();
    public static DateFormat SIMPLE_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

    static {
        gsonBuilder.f("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        prettyGsonBuilder.f("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        gson = gsonBuilder.b();
    }

    public static String toJSON(Object object) {
        if (object == null) {
            return null;
        }
        try {
            return object instanceof h ? object.toString() : gson.u(object);
        } catch (Error e11) {
            v70.d.e("MediaJsonUtils", e11.getMessage());
            return null;
        } catch (Exception e12) {
            v70.d.e("MediaJsonUtils", e12.getMessage());
            return null;
        }
    }
}
