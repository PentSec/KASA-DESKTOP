package i;

import androidx.annotation.RestrictTo;
import java.util.List;
import k.i;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i> f77655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f77656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f77657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f77658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f77659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f77660f;

    public c(List<i> list, char c11, double d11, double d12, String str, String str2) {
        this.f77655a = list;
        this.f77656b = c11;
        this.f77657c = d11;
        this.f77658d = d12;
        this.f77659e = str;
        this.f77660f = str2;
    }

    public static int c(char c11, String str, String str2) {
        return ((((0 + c11) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<i> a() {
        return this.f77655a;
    }

    public double b() {
        return this.f77658d;
    }

    public int hashCode() {
        return c(this.f77656b, this.f77660f, this.f77659e);
    }
}
