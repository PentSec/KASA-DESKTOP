package org.ksoap2.serialization;

/* JADX INFO: compiled from: SoapPrimitive.java */
/* JADX INFO: loaded from: classes8.dex */
public class i extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f85825e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f85826f = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f85827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f85828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Object f85829d;

    public i(String str, String str2, Object obj) {
        this.f85827b = str;
        this.f85828c = str2;
        this.f85829d = obj;
    }

    public boolean equals(Object obj) {
        String str;
        Object obj2;
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return (this.f85828c.equals(iVar.f85828c) && ((str = this.f85827b) != null ? str.equals(iVar.f85827b) : iVar.f85827b == null) && ((obj2 = this.f85829d) != null ? obj2.equals(iVar.f85829d) : iVar.f85829d == null)) && n(iVar);
    }

    public int hashCode() {
        int iHashCode = this.f85828c.hashCode();
        String str = this.f85827b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String r() {
        return this.f85828c;
    }

    public String s() {
        return this.f85827b;
    }

    public String toString() {
        Object obj = this.f85829d;
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }
}
