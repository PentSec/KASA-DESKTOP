package ch0;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: Charsets.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final Charset f1963a = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final Charset f1964b = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final Charset f1965c = StandardCharsets.UTF_16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final Charset f1966d = StandardCharsets.UTF_16BE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final Charset f1967e = StandardCharsets.UTF_16LE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final Charset f1968f = StandardCharsets.UTF_8;

    public static Charset a(String str) {
        return str == null ? Charset.defaultCharset() : Charset.forName(str);
    }

    public static Charset b(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
