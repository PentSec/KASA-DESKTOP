package ie0;

import com.tplink.ata.result.ATABaseResult;
import com.tplink.tmp.enumerate.EnumTMPTransportStatus;
import com.tplink.tmp.enumerate.EnumTMPTransportType;
import k7.s;

/* JADX INFO: compiled from: ATATransport.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends r implements s.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k7.s f78132i;

    protected c(me0.a aVar) {
        super(EnumTMPTransportType.TRANSPORT_TYPE_ATA, aVar);
        this.f78132i = new k7.s(aVar.d(), aVar.e(), aVar.c(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ne0.b x(ATABaseResult aTABaseResult) throws Exception {
        s(EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTED);
        return new ne0.b(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(io.reactivex.disposables.b bVar) throws Exception {
        s(EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_CONNECTING);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    @Override // k7.s.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Throwable r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.tplink.cloud.define.CloudException
            if (r0 == 0) goto Lb
            com.tplink.cloud.define.CloudException r3 = (com.tplink.cloud.define.CloudException) r3
            int r3 = r3.getErrCode()
            goto L37
        Lb:
            boolean r0 = r3 instanceof com.tplink.ata.common.ATAException
            r1 = -1300(0xfffffffffffffaec, float:NaN)
            if (r0 == 0) goto L36
            com.tplink.ata.common.ATAException r3 = (com.tplink.ata.common.ATAException) r3
            int r3 = r3.getErrorCode()
            r0 = 1
            if (r3 == r0) goto L33
            r0 = 2
            if (r3 == r0) goto L30
            r0 = 3
            if (r3 == r0) goto L2d
            r0 = 4
            if (r3 == r0) goto L2a
            r0 = 5
            if (r3 == r0) goto L27
            goto L36
        L27:
            r3 = -1305(0xfffffffffffffae7, float:NaN)
            goto L37
        L2a:
            r3 = -1304(0xfffffffffffffae8, float:NaN)
            goto L37
        L2d:
            r3 = -1303(0xfffffffffffffae9, float:NaN)
            goto L37
        L30:
            r3 = -1302(0xfffffffffffffaea, float:NaN)
            goto L37
        L33:
            r3 = -1301(0xfffffffffffffaeb, float:NaN)
            goto L37
        L36:
            r3 = r1
        L37:
            ne0.b r0 = new ne0.b
            r0.<init>(r3)
            com.tplink.tmp.enumerate.EnumTMPTransportStatus r3 = com.tplink.tmp.enumerate.EnumTMPTransportStatus.TMP_TRANSPORT_STATUS_DISCONNECTED
            r2.t(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.c.a(java.lang.Throwable):void");
    }

    @Override // k7.s.a
    public void f(byte[] bArr) {
        r(bArr);
    }

    @Override // ie0.r
    public void i() {
        this.f78132i.w();
        super.i();
    }

    @Override // ie0.r
    public ze0.q<ne0.b> j() {
        return this.f78132i.x().i0(new df0.l() { // from class: ie0.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78125a.x((ATABaseResult) obj);
            }
        }).t0(new ne0.b(-1)).H(new df0.g() { // from class: ie0.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78129a.y((io.reactivex.disposables.b) obj);
            }
        });
    }

    @Override // ie0.r
    public ze0.q<ne0.b> u(byte[] bArr) {
        this.f78132i.Y(bArr);
        return ze0.q.h0(new ne0.b(0));
    }

    public void z() {
        this.f78132i.v();
    }
}
