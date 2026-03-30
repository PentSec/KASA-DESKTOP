package ie0;

import com.tplink.ssh2.EnumSSH2Status;
import com.tplink.tmp.enumerate.EnumTMPTransportStatus;
import com.tplink.tmp.enumerate.EnumTMPTransportType;

/* JADX INFO: compiled from: SSH2Transport.java */
/* JADX INFO: loaded from: classes4.dex */
public class l extends r implements ae0.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ae0.f f78205i;

    l(EnumTMPTransportType enumTMPTransportType, me0.c cVar) {
        super(enumTMPTransportType, cVar);
        this.f78205i = new ae0.f(cVar.h(), cVar.c(), cVar.f(), cVar.g(), cVar.e(), this, cVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ne0.b A(ae0.i iVar) throws Exception {
        ne0.b bVarC = C(iVar);
        if (iVar.a() != 0) {
            t(bVarC, EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED);
        }
        return bVarC;
    }

    private int B(int i11) {
        switch (i11) {
            case 1:
                return -1400;
            case 2:
                return -1401;
            case 3:
                return -1402;
            case 4:
                return -1403;
            case 5:
                return -1404;
            case 6:
                return -1405;
            case 7:
                return -1406;
            case 8:
                return -1407;
            case 9:
                return -1408;
            case 10:
                return -1409;
            case 11:
                return -1410;
            case 12:
                return -1411;
            case 13:
                return -1412;
            default:
                return i11;
        }
    }

    private ne0.b C(ae0.i iVar) {
        return new ne0.b(B(iVar.a()), iVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ne0.b y(ae0.i iVar) throws Exception {
        ne0.b bVarC = C(iVar);
        if (iVar.a() == 0) {
            s(EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTED);
        } else {
            t(bVarC, EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED);
            i();
        }
        return bVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(io.reactivex.disposables.b bVar) throws Exception {
        s(EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTING);
    }

    @Override // ae0.a
    public void c(byte[] bArr) {
        r(bArr);
    }

    @Override // ae0.a
    public void d(ae0.i iVar, EnumSSH2Status enumSSH2Status) {
        if (enumSSH2Status == EnumSSH2Status.SSH2_STATUS_DISCONNECTED) {
            t(C(iVar), EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED);
        }
    }

    @Override // ie0.r
    public void i() {
        super.i();
        this.f78205i.f();
    }

    @Override // ie0.r
    public ze0.q<ne0.b> j() {
        return this.f78205i.g().i0(new df0.l() { // from class: ie0.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78178a.y((ae0.i) obj);
            }
        }).H(new df0.g() { // from class: ie0.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78199a.z((io.reactivex.disposables.b) obj);
            }
        });
    }

    @Override // ie0.r
    public ze0.q<ne0.b> u(byte[] bArr) {
        return this.f78205i.l(bArr).i0(new df0.l() { // from class: ie0.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78201a.A((ae0.i) obj);
            }
        });
    }
}
