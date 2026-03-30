package k60;

/* JADX INFO: compiled from: TreeNode.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f80618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f80619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f80621d;

    public String a() {
        return this.f80618a;
    }

    public int b() {
        return this.f80620c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f80620c != aVar.f80620c || this.f80621d != aVar.f80621d) {
            return false;
        }
        String str = this.f80618a;
        if (str == null ? aVar.f80618a == null : str.equals(aVar.f80618a)) {
            return this.f80619b.equals(aVar.f80619b);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f80618a;
        return ((((((str != null ? str.hashCode() : 0) * 31) + this.f80619b.hashCode()) * 31) + this.f80620c) * 31) + (this.f80621d ? 1 : 0);
    }
}
