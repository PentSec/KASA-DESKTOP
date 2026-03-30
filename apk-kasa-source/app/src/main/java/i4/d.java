package i4;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f77791a = Charset.defaultCharset();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f77792b = Charset.forName("SJIS");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f77793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f77794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f77795e;

    static {
        Charset charsetForName;
        try {
            charsetForName = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        f77793c = charsetForName;
        Charset charsetForName2 = Charset.forName("EUC_JP");
        f77794d = charsetForName2;
        Charset charset = f77792b;
        Charset charset2 = f77791a;
        f77795e = charset.equals(charset2) || charsetForName2.equals(charset2);
    }
}
