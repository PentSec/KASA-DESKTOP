package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f91550b;

    protected d(boolean z11, e eVar) {
        super(z11);
        this.f91550b = eVar;
    }

    public e b() {
        return this.f91550b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        e eVar = this.f91550b;
        e eVarB = ((d) obj).b();
        return eVar == null ? eVarB == null : eVar.equals(eVarB);
    }

    public int hashCode() {
        int i11 = !a() ? 1 : 0;
        e eVar = this.f91550b;
        return eVar != null ? i11 ^ eVar.hashCode() : i11;
    }
}
