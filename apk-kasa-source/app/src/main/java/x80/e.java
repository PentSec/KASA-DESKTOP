package x80;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import c90.n;
import c90.o;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import df0.g;
import df0.l;
import ie0.g1;
import java.util.concurrent.TimeUnit;
import q30.c;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TPRobotClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements i30.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a90.a f92586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f92587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d90.b f92588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRobotDeviceContext f92589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f92590e = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: compiled from: TPRobotClient.java */
    class a implements l<Boolean, t<ne0.b>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ le0.c f92591a;

        a(le0.c cVar) {
            this.f92591a = cVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ne0.b> apply(Boolean bool) throws Exception {
            g1 g1Var = new g1(this.f92591a);
            e.this.f92586a.u(g1Var);
            return e.this.k(g1Var);
        }
    }

    /* JADX INFO: compiled from: TPRobotClient.java */
    class b implements l<Throwable, ne0.b> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ne0.b apply(Throwable th2) throws Exception {
            if (!(th2 instanceof TPGeneralNetworkException)) {
                return new ne0.b(-1, th2.toString());
            }
            TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
            return new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg());
        }
    }

    /* JADX INFO: compiled from: TPRobotClient.java */
    class c implements g<ne0.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ne0.b bVar) throws Exception {
            if (bVar.a() == 0) {
                e.this.f92586a.t(e.this);
            }
        }
    }

    /* JADX INFO: compiled from: TPRobotClient.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92595a;

        static {
            int[] iArr = new int[EnumRobotTransportType.values().length];
            f92595a = iArr;
            try {
                iArr[EnumRobotTransportType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92595a[EnumRobotTransportType.IOT_REMOTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92595a[EnumRobotTransportType.BLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e() {
    }

    private String h(@Nullable ALRobotDevice aLRobotDevice) {
        if (aLRobotDevice == null) {
            return "Null robot device.";
        }
        return "Robot[id=" + aLRobotDevice.getDeviceId() + "] name: " + aLRobotDevice.getDeviceName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<ne0.b> k(g1 g1Var) {
        return g1Var.z().G(new c()).s0(new b());
    }

    private q<y80.a> n(final EnumRobotTransportType enumRobotTransportType) {
        return this.f92590e.W0(1L).P(new l() { // from class: x80.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return e.q((Boolean) obj);
            }
        }).o0(jf0.a.c()).i0(new l() { // from class: x80.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f92582a.r(enumRobotTransportType, (Boolean) obj);
            }
        }).c1(30L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t q(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            return q.h0(Boolean.TRUE);
        }
        throw new RobotException(-2, "NULL AVAILABLE CLIENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ y80.a r(EnumRobotTransportType enumRobotTransportType, Boolean bool) throws Exception {
        y80.a aVarY = y(enumRobotTransportType);
        if (aVarY != null) {
            return aVarY;
        }
        throw new RobotException(-3, "NULL TRANSPORT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t s(Request request, boolean z11, y80.a aVar) throws Exception {
        return aVar instanceof n ? ((n) aVar).O(request, z11) : aVar.f(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t t(Request request, Class cls, boolean z11, y80.a aVar) throws Exception {
        return aVar instanceof n ? ((n) aVar).P(request, cls, z11) : aVar.g(request, cls);
    }

    private y80.a y(EnumRobotTransportType enumRobotTransportType) {
        a90.a aVar;
        if (enumRobotTransportType == null) {
            n nVar = this.f92587b;
            if (nVar != null && nVar.d()) {
                return this.f92587b;
            }
            d90.b bVar = this.f92588c;
            if (bVar != null && bVar.d()) {
                return this.f92588c;
            }
            a90.a aVar2 = this.f92586a;
            if (aVar2 == null || !aVar2.d()) {
                return null;
            }
            return this.f92586a;
        }
        if (enumRobotTransportType == EnumRobotTransportType.LOCAL) {
            n nVar2 = this.f92587b;
            if (nVar2 == null || !nVar2.d()) {
                return null;
            }
            return this.f92587b;
        }
        if (enumRobotTransportType == EnumRobotTransportType.IOT_REMOTE) {
            d90.b bVar2 = this.f92588c;
            if (bVar2 == null || !bVar2.d()) {
                return null;
            }
            return this.f92588c;
        }
        if (enumRobotTransportType == EnumRobotTransportType.BLE && (aVar = this.f92586a) != null && aVar.d()) {
            return this.f92586a;
        }
        return null;
    }

    private void z() {
        n nVar = this.f92587b;
        if (nVar != null && nVar.d()) {
            this.f92590e.onNext(Boolean.TRUE);
            return;
        }
        a90.a aVar = this.f92586a;
        if (aVar != null && aVar.d()) {
            this.f92590e.onNext(Boolean.TRUE);
            return;
        }
        d90.b bVar = this.f92588c;
        if (bVar == null || !bVar.d()) {
            this.f92590e.onNext(Boolean.FALSE);
        } else {
            this.f92590e.onNext(Boolean.TRUE);
        }
    }

    public void A(TPRobotDeviceContext tPRobotDeviceContext) {
        this.f92589d = tPRobotDeviceContext;
        ALRobotDevice robotDevice = tPRobotDeviceContext.getRobotDevice();
        n7.b tcAccountContext = tPRobotDeviceContext.getTcAccountContext();
        qb0.a.d("TPRobotClient", "updateTransport robot: " + h(robotDevice));
        if (robotDevice != null) {
            TDPIoTDevice tdpRobotDevice = robotDevice.getTdpRobotDevice();
            String strH = ac0.a.h(tcAccountContext.e().getCloudUserName());
            if (tdpRobotDevice == null || strH == null || !strH.equalsIgnoreCase(tdpRobotDevice.getOwner())) {
                qb0.a.d("TPRobotClient", "updateTransport disable local transport " + h(robotDevice));
                l(EnumRobotTransportType.LOCAL);
            } else {
                qb0.a.d("TPRobotClient", "updateTransport enable local transport " + h(robotDevice));
                if (tdpRobotDevice.getHttpPort() <= 0) {
                    tdpRobotDevice.setHttpPort(443);
                }
                m(new o(tdpRobotDevice.getDeviceIdMd5(), tdpRobotDevice.getIp(), tdpRobotDevice.getHttpPort(), tcAccountContext.e().getCloudUserName(), tcAccountContext.e().getPassword()));
            }
            if (robotDevice.getThingDevice() == null || TextUtils.isEmpty(robotDevice.getThingDevice().getThingUrl())) {
                qb0.a.d("TPRobotClient", "updateTransport disable iot remote transport " + h(robotDevice));
                l(EnumRobotTransportType.IOT_REMOTE);
                return;
            }
            qb0.a.d("TPRobotClient", "updateTransport enable iot remote transport " + h(robotDevice));
            m(new d90.c(robotDevice.getDeviceId(), this.f92589d));
        }
    }

    public void i() {
        a90.a aVar = this.f92586a;
        if (aVar != null) {
            aVar.e();
        }
        n nVar = this.f92587b;
        if (nVar != null) {
            nVar.e();
        }
        d90.b bVar = this.f92588c;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void j() {
        a90.a aVar = this.f92586a;
        if (aVar != null) {
            aVar.p();
            this.f92586a = null;
        }
        z();
    }

    public void l(EnumRobotTransportType enumRobotTransportType) {
        a90.a aVar;
        if (enumRobotTransportType == null) {
            return;
        }
        int i11 = d.f92595a[enumRobotTransportType.ordinal()];
        if (i11 == 1) {
            n nVar = this.f92587b;
            if (nVar != null) {
                nVar.h(false);
            }
        } else if (i11 == 2) {
            d90.b bVar = this.f92588c;
            if (bVar != null) {
                bVar.h(false);
            }
        } else if (i11 == 3 && (aVar = this.f92586a) != null) {
            aVar.h(false);
        }
        z();
    }

    public void m(y80.b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar instanceof o) {
            n nVar = this.f92587b;
            if (nVar == null) {
                this.f92587b = new n((o) bVar);
            } else {
                nVar.T((o) bVar);
            }
            this.f92587b.h(true);
        } else if (bVar instanceof d90.c) {
            d90.b bVar2 = this.f92588c;
            if (bVar2 == null) {
                this.f92588c = new d90.b((d90.c) bVar);
            } else {
                bVar2.l((d90.c) bVar);
            }
            this.f92588c.h(true);
        } else if (bVar instanceof a90.b) {
            if (this.f92588c == null) {
                this.f92586a = new a90.a((a90.b) bVar);
            } else {
                this.f92586a.v((a90.b) bVar);
            }
            this.f92586a.h(true);
        }
        z();
    }

    public boolean o() {
        a90.a aVar = this.f92586a;
        return aVar != null && aVar.q();
    }

    public boolean p() {
        n nVar = this.f92587b;
        return nVar != null && nVar.d();
    }

    public q<ne0.b> u(le0.c cVar) {
        return q.h0(Boolean.FALSE).P(new a(cVar));
    }

    public q<Response<MultipleResponse>> v(final Request<MultipleRequest> request, EnumRobotTransportType enumRobotTransportType, final boolean z11) {
        request.setRequestID(Long.valueOf(c.b.a()));
        return n(enumRobotTransportType).P(new l() { // from class: x80.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return e.s(request, z11, (y80.a) obj);
            }
        });
    }

    public <R, T> q<Response<R>> w(Request<T> request, Class<R> cls, EnumRobotTransportType enumRobotTransportType) {
        return x(request, cls, enumRobotTransportType, false);
    }

    public <R, T> q<Response<R>> x(final Request<T> request, final Class<R> cls, EnumRobotTransportType enumRobotTransportType, final boolean z11) {
        request.setRequestID(Long.valueOf(c.b.a()));
        return n(enumRobotTransportType).P(new l() { // from class: x80.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return e.t(request, cls, z11, (y80.a) obj);
            }
        });
    }

    public e(TPRobotDeviceContext tPRobotDeviceContext) {
        this.f92589d = tPRobotDeviceContext;
        A(tPRobotDeviceContext);
    }

    @Override // i30.b
    public void a(ne0.b bVar) {
    }
}
