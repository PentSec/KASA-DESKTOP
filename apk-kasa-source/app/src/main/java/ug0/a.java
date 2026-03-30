package ug0;

import net.minidev.json.parser.ParseException;
import wg0.f;

/* JADX INFO: compiled from: JSONParser.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f90786c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f90788b;

    static {
        f90786c = System.getProperty("JSON_SMART_SIMPLE") != null ? 960 : -1;
    }

    public a(int i11) {
        this.f90787a = i11;
    }

    private d a() {
        if (this.f90788b == null) {
            this.f90788b = new d(this.f90787a);
        }
        return this.f90788b;
    }

    public <T> T b(String str, f<T> fVar) throws ParseException {
        return (T) a().x(str, fVar);
    }
}
