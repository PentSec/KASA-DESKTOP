package org.apache.commons.lang;

/* JADX INFO: compiled from: Validate.java */
/* JADX INFO: loaded from: classes8.dex */
public class g {
    public static void a(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException("The validated expression is false");
        }
    }

    public static void b(boolean z11, String str, long j11) {
        if (z11) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(j11);
        throw new IllegalArgumentException(stringBuffer.toString());
    }
}
