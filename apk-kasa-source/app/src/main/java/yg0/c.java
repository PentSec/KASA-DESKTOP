package yg0;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class c {
    private static String a(byte[] bArr, Charset charset) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr, charset);
    }

    public static String b(byte[] bArr) {
        return a(bArr, xg0.a.f92751f);
    }
}
