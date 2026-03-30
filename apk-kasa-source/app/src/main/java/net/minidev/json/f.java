package net.minidev.json;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import sg0.j;

/* JADX INFO: compiled from: JSONUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83443a = new a();

    /* JADX INFO: compiled from: JSONUtil.java */
    public static class a implements j {
        @Override // sg0.j
        public boolean a(Field field, Method method) {
            tg0.a aVar = (tg0.a) method.getAnnotation(tg0.a.class);
            return aVar == null || !aVar.value();
        }
    }

    public static String a(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i11 = 1; i11 < length; i11++) {
            cArr[i11 + 3] = str.charAt(i11);
        }
        return new String(cArr);
    }

    public static String b(String str) {
        int length = str.length();
        char[] cArr = new char[length + 2];
        cArr[0] = 'i';
        cArr[1] = 's';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[2] = cCharAt;
        for (int i11 = 1; i11 < length; i11++) {
            cArr[i11 + 2] = str.charAt(i11);
        }
        return new String(cArr);
    }
}
