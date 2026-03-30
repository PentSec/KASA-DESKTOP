package ie0;

import com.tplink.tmp.enumerate.EnumTMPTransportStatus;
import com.tplink.tmp.enumerate.EnumTMPTransportType;
import com.tplink.tpble.EnumBLEStatus;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BLETransport.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends r implements oe0.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.b f78176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private oe0.d f78177j;

    h(EnumTMPTransportType enumTMPTransportType, me0.b bVar) {
        super(enumTMPTransportType, bVar);
        this.f78177j = new oe0.d(new oe0.j(bVar.c(), bVar.f(), bVar.e(), bVar.g(), bVar.d()), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(io.reactivex.disposables.b bVar) throws Exception {
        s(EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Long l11) throws Exception {
        this.f78177j.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ne0.b C(oe0.h hVar) throws Exception {
        ne0.b bVarG = G(hVar);
        if (hVar.a() != 0) {
            t(bVarG, EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED);
        }
        return bVarG;
    }

    private void D() {
        this.f78176i = ze0.q.c0(1000L, 150L, TimeUnit.MILLISECONDS).M0(new df0.g() { // from class: ie0.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78159a.B((Long) obj);
            }
        });
    }

    private void E() {
        io.reactivex.disposables.b bVar = this.f78176i;
        if (bVar != null) {
            bVar.dispose();
            this.f78176i = null;
        }
    }

    private int F(int i11) {
        switch (i11) {
            case 2:
                return -1501;
            case 3:
                return -1502;
            case 4:
                return -1503;
            case 5:
                return -1504;
            case 6:
                return -1505;
            case 7:
                return -1506;
            case 8:
                return -1507;
            case 9:
                return -1508;
            case 10:
                return -1509;
            case 11:
                return -1510;
            case 12:
                return -1511;
            case 13:
                return -1512;
            case 14:
                return -1513;
            default:
                return i11;
        }
    }

    private ne0.b G(oe0.h hVar) {
        return new ne0.b(F(hVar.a()), hVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ne0.b z(oe0.h hVar) throws Exception {
        ne0.b bVarG = G(hVar);
        if (hVar.a() == 0) {
            s(EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTED);
            D();
        } else {
            t(bVarG, EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED);
            E();
        }
        return bVarG;
    }

    @Override // oe0.b
    public void b(oe0.h hVar, EnumBLEStatus enumBLEStatus) {
        if (enumBLEStatus == EnumBLEStatus.BLE_STATUS_DISCONNECTED) {
            t(G(hVar), EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED);
            E();
        }
    }

    @Override // oe0.b
    public void e(byte[] bArr) {
        r(bArr);
    }

    @Override // ie0.r
    public void i() {
        super.i();
        this.f78177j.a();
        E();
    }

    @Override // ie0.r
    public ze0.q<ne0.b> j() {
        return this.f78177j.c().i0(new df0.l() { // from class: ie0.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78136a.z((oe0.h) obj);
            }
        }).H(new df0.g() { // from class: ie0.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78141a.A((io.reactivex.disposables.b) obj);
            }
        });
    }

    @Override // ie0.r
    public ze0.q<ne0.b> u(byte[] bArr) {
        return this.f78177j.f(bArr).i0(new df0.l() { // from class: ie0.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78163a.C((oe0.h) obj);
            }
        });
    }
}
