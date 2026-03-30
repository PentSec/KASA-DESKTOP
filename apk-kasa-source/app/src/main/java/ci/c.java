package ci;

import com.tplink.hellotp.features.manualwansetup.a;

/* JADX INFO: compiled from: ManualWanSetupPageDelegateImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.hellotp.features.manualwansetup.b f1980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.b f1981b;

    public c(com.tplink.hellotp.features.manualwansetup.b bVar, a.b bVar2) {
        this.f1980a = bVar;
        this.f1981b = bVar2;
    }

    @Override // ci.b
    public void K() {
        a.b bVar = this.f1981b;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // ci.b
    public void L() {
        a.b bVar = this.f1981b;
        if (bVar != null) {
            bVar.T1();
        }
    }

    @Override // ci.b
    public com.tplink.hellotp.features.manualwansetup.b M() {
        return this.f1980a;
    }
}
