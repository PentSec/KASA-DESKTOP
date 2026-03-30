package m6;

/* JADX INFO: compiled from: IndirectPolicy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f82548b = new a("DEFINITELY_INDIRECT");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f82549c = new a("INDIRECT_ON_EXCEPTION");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f82550d = new a("DEFINITELY_DIRECT");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f82551a;

    private a(String str) {
        this.f82551a = str;
    }

    public String toString() {
        return "[IndirectPolicy: " + this.f82551a + ']';
    }
}
