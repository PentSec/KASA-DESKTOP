package pt;

import java.text.Normalizer;

/* JADX INFO: compiled from: Region.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f86755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86757c;

    public a(String str, String str2, boolean z11) {
        this.f86755a = str;
        this.f86756b = str2;
        this.f86757c = z11;
    }

    public static String e(String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
    }

    public String a() {
        return this.f86755a;
    }

    public String b() {
        return this.f86756b;
    }

    public boolean c() {
        return this.f86757c;
    }

    public void d(boolean z11) {
        this.f86757c = z11;
    }
}
