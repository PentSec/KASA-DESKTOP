package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class y extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z f91617b;

    protected y(boolean z11, z zVar) {
        super(z11);
        this.f91617b = zVar;
    }

    public z b() {
        return this.f91617b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        z zVar = this.f91617b;
        z zVarB = ((y) obj).b();
        return zVar == null ? zVarB == null : zVar.equals(zVarB);
    }

    public int hashCode() {
        z zVar = this.f91617b;
        if (zVar != null) {
            return zVar.hashCode();
        }
        return 0;
    }
}
