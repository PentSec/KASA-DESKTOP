package g30;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTTransportType;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtdp.bean.common.EnumEncryptType;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import df0.n;
import ie0.g1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import q30.c;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.t;

/* JADX INFO: compiled from: TPIoTClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements i30.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i30.a f76325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j30.b f76326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IotKLAPTransport f76327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p30.a f76328d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h30.a f76331g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<g30.a> f76329e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f76330f = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f76332h = q30.e.b();

    /* JADX INFO: compiled from: TPIoTClient.java */
    class a implements df0.l<Boolean, t<ne0.b>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ le0.c f76333a;

        a(le0.c cVar) {
            this.f76333a = cVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ne0.b> apply(Boolean bool) throws Exception {
            g1 g1Var = new g1(this.f76333a);
            b.this.f76325a.w(g1Var);
            return b.this.n(g1Var);
        }
    }

    /* JADX INFO: renamed from: g30.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPIoTClient.java */
    class C0494b implements df0.l<Throwable, ne0.b> {
        C0494b() {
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

    /* JADX INFO: compiled from: TPIoTClient.java */
    class c implements df0.g<ne0.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ne0.b bVar) throws Exception {
            if (bVar.a() == 0) {
                b.this.f76325a.v(b.this);
            }
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f76337a;

        static {
            int[] iArr = new int[EnumIoTTransportType.values().length];
            f76337a = iArr;
            try {
                iArr[EnumIoTTransportType.KLAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76337a[EnumIoTTransportType.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76337a[EnumIoTTransportType.PASS_THROUGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76337a[EnumIoTTransportType.BLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class e implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f76338a;

        e(TPIoTRequest tPIoTRequest) {
            this.f76338a = tPIoTRequest;
        }

        @Override // df0.a
        public void run() throws Exception {
            b.this.B(String.valueOf(this.f76338a.getRequestID()));
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class f implements n<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EnumIoTTransportType f76340a;

        f(EnumIoTTransportType enumIoTTransportType) {
            this.f76340a = enumIoTTransportType;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            b bVar = b.this;
            return bVar.u(this.f76340a, bVar.f76331g, th2);
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class g implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f76342a;

        g(TPIoTRequest tPIoTRequest) {
            this.f76342a = tPIoTRequest;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.g("TPIoTClient", th2, "method: [" + this.f76342a.getMethod() + "] postRequest error: " + th2, new Object[0]);
            b.this.A(String.valueOf(this.f76342a.getRequestID()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: TPIoTClient.java */
    class h<R> implements df0.g<IoTResult<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f76344a;

        h(TPIoTRequest tPIoTRequest) {
            this.f76344a = tPIoTRequest;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(IoTResult<R> ioTResult) throws Exception {
            b.this.A(String.valueOf(this.f76344a.getRequestID()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: TPIoTClient.java */
    class i<R> implements df0.l<Throwable, t<IoTResult<R>>> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<IoTResult<R>> apply(Throwable th2) throws Exception {
            if (!(th2 instanceof TimeoutException)) {
                return q.L(th2);
            }
            if (b.this.f76331g instanceof j30.b) {
                ((j30.b) b.this.f76331g).B(th2);
                return q.L(new IoTTransportException(1112));
            }
            if (!(b.this.f76331g instanceof IotKLAPTransport)) {
                return q.L(th2);
            }
            ((IotKLAPTransport) b.this.f76331g).T(th2);
            return q.L(new IoTTransportException(1301));
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class j implements df0.l<h30.a, t<TPIoTResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f76347a;

        j(TPIoTRequest tPIoTRequest) {
            this.f76347a = tPIoTRequest;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<TPIoTResponse> apply(h30.a aVar) throws Exception {
            return aVar.f(this.f76347a);
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class k implements df0.l<Boolean, h30.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EnumIoTTransportType f76349a;

        k(EnumIoTTransportType enumIoTTransportType) {
            this.f76349a = enumIoTTransportType;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h30.a apply(Boolean bool) throws Exception {
            h30.a aVarC = b.this.C(this.f76349a);
            if (aVarC == null) {
                throw new IoTTransportException(1000);
            }
            b.this.f76331g = aVarC;
            return aVarC;
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class l implements df0.l<Boolean, t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f76351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f76352b;

        /* JADX INFO: compiled from: TPIoTClient.java */
        class a implements s<Boolean> {
            a() {
            }

            @Override // ze0.s
            public void subscribe(r<Boolean> rVar) throws Exception {
                l lVar = l.this;
                b bVar = b.this;
                String strValueOf = String.valueOf(lVar.f76351a.getRequestID());
                l lVar2 = l.this;
                bVar.z(strValueOf, lVar2.f76352b, lVar2.f76351a.getMethod(), rVar);
            }
        }

        l(TPIoTRequest tPIoTRequest, String str) {
            this.f76351a = tPIoTRequest;
            this.f76352b = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                return q.o(new a());
            }
            throw new TPGeneralNetworkException(-1008);
        }
    }

    /* JADX INFO: compiled from: TPIoTClient.java */
    class m implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f76355a;

        m(String str) {
            this.f76355a = str;
        }

        @Override // df0.a
        public void run() throws Exception {
            b.this.A(this.f76355a);
        }
    }

    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str) {
        g30.a next;
        synchronized (this.f76329e) {
            Iterator<g30.a> it = this.f76329e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (str.equals(next.a())) {
                        break;
                    }
                }
            }
            if (next != null) {
                this.f76329e.remove(next);
                next.b().onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(String str) {
        ze0.a.e().G(jf0.a.c()).D(new m(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h30.a C(EnumIoTTransportType enumIoTTransportType) {
        i30.a aVar;
        if (enumIoTTransportType == null) {
            j30.b bVar = this.f76326b;
            if (bVar != null && bVar.d()) {
                return this.f76326b;
            }
            IotKLAPTransport iotKLAPTransport = this.f76327c;
            if (iotKLAPTransport != null && iotKLAPTransport.d()) {
                qb0.a.d("IotClient", "rout klap");
                return this.f76327c;
            }
            i30.a aVar2 = this.f76325a;
            if (aVar2 != null && aVar2.d()) {
                return this.f76325a;
            }
            p30.a aVar3 = this.f76328d;
            if (aVar3 == null || !aVar3.d()) {
                return null;
            }
            return this.f76328d;
        }
        if (enumIoTTransportType == EnumIoTTransportType.HTTP) {
            j30.b bVar2 = this.f76326b;
            if (bVar2 == null || !bVar2.d()) {
                return null;
            }
            return this.f76326b;
        }
        if (enumIoTTransportType == EnumIoTTransportType.KLAP) {
            IotKLAPTransport iotKLAPTransport2 = this.f76327c;
            if (iotKLAPTransport2 == null || !iotKLAPTransport2.d()) {
                return null;
            }
            qb0.a.d("IotClient", "rout klap");
            return this.f76327c;
        }
        if (enumIoTTransportType == EnumIoTTransportType.PASS_THROUGH) {
            p30.a aVar4 = this.f76328d;
            if (aVar4 == null || !aVar4.d()) {
                return null;
            }
            return this.f76328d;
        }
        if (enumIoTTransportType == EnumIoTTransportType.BLE && (aVar = this.f76325a) != null && aVar.d()) {
            return this.f76325a;
        }
        return null;
    }

    private void D() {
        j30.b bVar = this.f76326b;
        if (bVar != null && bVar.d()) {
            this.f76330f.onNext(Boolean.TRUE);
            return;
        }
        i30.a aVar = this.f76325a;
        if (aVar != null && aVar.d()) {
            this.f76330f.onNext(Boolean.TRUE);
            return;
        }
        IotKLAPTransport iotKLAPTransport = this.f76327c;
        if (iotKLAPTransport != null && iotKLAPTransport.d()) {
            this.f76330f.onNext(Boolean.TRUE);
            return;
        }
        p30.a aVar2 = this.f76328d;
        if (aVar2 == null || !aVar2.d()) {
            this.f76330f.onNext(Boolean.FALSE);
        } else {
            this.f76330f.onNext(Boolean.TRUE);
        }
    }

    private void k(g30.a aVar) {
        if (aVar == null || aVar.b() == null) {
            return;
        }
        qb0.a.f("TPIoTClient", "cancelTMPCommand method: " + aVar.c());
        aVar.b().onError(new IoTTransportException(1001));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<ne0.b> n(g1 g1Var) {
        return g1Var.z().G(new c()).s0(new C0494b());
    }

    private boolean t(ALIoTDevice aLIoTDevice) {
        TPDiscoverDevice tDPDevice = aLIoTDevice.getTDPDevice();
        TDPIoTDevice tdpIoTDevice = tDPDevice != null ? tDPDevice.getTdpIoTDevice() : null;
        return tdpIoTDevice != null ? tdpIoTDevice.isSupportIoTCloud() : aLIoTDevice.getThingDevice() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u(EnumIoTTransportType enumIoTTransportType, h30.a aVar, Throwable th2) {
        p30.a aVar2;
        if (enumIoTTransportType != null) {
            return false;
        }
        if ((!(aVar instanceof j30.b) && !(aVar instanceof IotKLAPTransport)) || aVar.d() || (aVar2 = this.f76328d) == null) {
            return false;
        }
        return aVar2.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(String str, String str2, String str3, r<Boolean> rVar) {
        if (n10.a.f83085b.containsKey(str3)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this.f76329e) {
                boolean z11 = true;
                for (g30.a aVar : this.f76329e) {
                    if (aVar.c().equals(str3)) {
                        arrayList.add(aVar);
                    }
                    if (n10.a.f83087d.containsKey(str3 + "" + aVar.c())) {
                        z11 = false;
                    }
                }
                if (arrayList.size() > 0) {
                    this.f76329e.removeAll(arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        k((g30.a) it.next());
                    }
                }
                g30.a aVar2 = new g30.a(str3, str2, rVar, str);
                if (z11) {
                    this.f76329e.add(aVar2);
                    rVar.onNext(Boolean.TRUE);
                } else {
                    k(aVar2);
                }
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        synchronized (this.f76329e) {
            for (g30.a aVar3 : this.f76329e) {
                if (n10.a.f83087d.containsKey(aVar3.c() + "" + str3)) {
                    arrayList2.add(aVar3);
                } else if (n10.a.f83086c.containsKey(str3) && aVar3.c().equals(str3) && ((TextUtils.isEmpty(str2) && TextUtils.isEmpty(aVar3.d())) || (!TextUtils.isEmpty(str2) && str2.equals(aVar3.d())))) {
                    arrayList2.add(aVar3);
                }
            }
            if (arrayList2.size() > 0) {
                this.f76329e.removeAll(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    k((g30.a) it2.next());
                }
            }
            this.f76329e.add(new g30.a(str3, str2, rVar, str));
            rVar.onNext(Boolean.TRUE);
        }
    }

    public void E(@NonNull ThingContext thingContext) {
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        n7.b accountContext = thingContext.getAccountContext();
        if (ioTDevice == null) {
            o(EnumIoTTransportType.HTTP);
            o(EnumIoTTransportType.PASS_THROUGH);
            o(EnumIoTTransportType.KLAP);
            return;
        }
        TPDiscoverDevice tDPDevice = ioTDevice.getTDPDevice();
        TDPIoTDevice tdpIoTDevice = tDPDevice != null ? tDPDevice.getTdpIoTDevice() : null;
        String strH = ac0.a.h(accountContext.e().getCloudUserName());
        if (tdpIoTDevice == null || tdpIoTDevice.isFactoryDefault() || !strH.equalsIgnoreCase(tdpIoTDevice.getOwner())) {
            o((tdpIoTDevice == null || tdpIoTDevice.getEncryptType() != EnumEncryptType.KLAP) ? EnumIoTTransportType.HTTP : EnumIoTTransportType.KLAP);
        } else {
            q(q30.d.a(accountContext.e(), tdpIoTDevice));
        }
        TCDeviceBean cloudIoTDevice = ioTDevice.getCloudIoTDevice();
        if (cloudIoTDevice == null || t(ioTDevice)) {
            o(EnumIoTTransportType.PASS_THROUGH);
        } else {
            q(new p30.b(cloudIoTDevice.getAppServerUrl(), cloudIoTDevice.getDeviceId(), accountContext));
        }
    }

    @Override // i30.b
    public void a(ne0.b bVar) {
        m();
    }

    public void l() {
        i30.a aVar = this.f76325a;
        if (aVar != null) {
            aVar.e();
        }
        p30.a aVar2 = this.f76328d;
        if (aVar2 != null) {
            aVar2.e();
        }
        j30.b bVar = this.f76326b;
        if (bVar != null) {
            bVar.e();
        }
        IotKLAPTransport iotKLAPTransport = this.f76327c;
        if (iotKLAPTransport != null) {
            iotKLAPTransport.e();
        }
    }

    public void m() {
        i30.a aVar = this.f76325a;
        if (aVar != null) {
            aVar.p();
            this.f76325a = null;
        }
        D();
    }

    public void o(EnumIoTTransportType enumIoTTransportType) {
        i30.a aVar;
        if (enumIoTTransportType == null) {
            return;
        }
        int i11 = d.f76337a[enumIoTTransportType.ordinal()];
        if (i11 == 1) {
            IotKLAPTransport iotKLAPTransport = this.f76327c;
            if (iotKLAPTransport != null) {
                iotKLAPTransport.g(false);
            }
        } else if (i11 == 2) {
            j30.b bVar = this.f76326b;
            if (bVar != null) {
                bVar.g(false);
            }
        } else if (i11 == 3) {
            p30.a aVar2 = this.f76328d;
            if (aVar2 != null) {
                aVar2.g(false);
            }
        } else if (i11 == 4 && (aVar = this.f76325a) != null) {
            aVar.g(false);
        }
        D();
    }

    public void p(EnumIoTTransportType enumIoTTransportType, boolean z11) {
        i30.a aVar;
        int i11 = d.f76337a[enumIoTTransportType.ordinal()];
        if (i11 == 1) {
            IotKLAPTransport iotKLAPTransport = this.f76327c;
            if (iotKLAPTransport != null) {
                iotKLAPTransport.g(z11);
                return;
            }
            return;
        }
        if (i11 == 2) {
            j30.b bVar = this.f76326b;
            if (bVar != null) {
                bVar.g(z11);
                return;
            }
            return;
        }
        if (i11 != 3) {
            if (i11 == 4 && (aVar = this.f76325a) != null) {
                aVar.g(z11);
                return;
            }
            return;
        }
        p30.a aVar2 = this.f76328d;
        if (aVar2 != null) {
            aVar2.g(z11);
        }
    }

    public void q(h30.b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar instanceof j30.c) {
            j30.c cVar = (j30.c) bVar;
            if (cVar.c() == EnumEncryptType.KLAP) {
                IotKLAPTransport iotKLAPTransport = this.f76327c;
                if (iotKLAPTransport == null) {
                    qb0.a.d("TPIotClient", "new klap transport");
                    this.f76327c = new IotKLAPTransport(cVar);
                } else {
                    iotKLAPTransport.y0(cVar);
                }
                this.f76327c.g(true);
            } else {
                j30.b bVar2 = this.f76326b;
                if (bVar2 == null) {
                    this.f76326b = new j30.b(cVar);
                } else {
                    bVar2.R(cVar);
                }
                this.f76326b.g(true);
            }
        } else if (bVar instanceof p30.b) {
            p30.a aVar = this.f76328d;
            if (aVar == null) {
                this.f76328d = new p30.a((p30.b) bVar);
            } else {
                aVar.p((p30.b) bVar);
            }
            this.f76328d.g(true);
        } else if (bVar instanceof i30.c) {
            i30.a aVar2 = this.f76325a;
            if (aVar2 == null) {
                this.f76325a = new i30.a((i30.c) bVar);
            } else {
                aVar2.x((i30.c) bVar);
            }
            this.f76325a.g(true);
        }
        D();
    }

    public boolean r() {
        i30.a aVar = this.f76325a;
        return aVar != null && aVar.q();
    }

    public boolean s() {
        IotKLAPTransport iotKLAPTransport;
        j30.b bVar = this.f76326b;
        return (bVar != null && bVar.d()) || ((iotKLAPTransport = this.f76327c) != null && iotKLAPTransport.d());
    }

    public q<ne0.b> v(le0.c cVar) {
        return q.h0(Boolean.FALSE).P(new a(cVar));
    }

    public <R, T> q<IoTResult<R>> w(String str, T t11, Class<R> cls, EnumIoTTransportType enumIoTTransportType) {
        return y("", str, t11, cls, enumIoTTransportType, 30L);
    }

    public <R, T> q<IoTResult<R>> x(String str, String str2, T t11, Class<R> cls, long j11) {
        return y(str, str2, t11, cls, null, j11);
    }

    public <R, T> q<IoTResult<R>> y(String str, String str2, T t11, Class<R> cls, EnumIoTTransportType enumIoTTransportType, long j11) {
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        tPIoTRequest.setRequestID(c.b.a());
        tPIoTRequest.setMethod(str2);
        tPIoTRequest.setParams(t11);
        tPIoTRequest.setTerminalUUID(this.f76332h);
        tPIoTRequest.setRequestTimeMils(System.currentTimeMillis());
        return this.f76330f.W0(1L).P(new l(tPIoTRequest, str)).o0(jf0.a.c()).i0(new k(enumIoTTransportType)).P(new j(tPIoTRequest)).k(q30.b.c(cls)).c1(j11, TimeUnit.SECONDS).q0(new i()).G(new h(tPIoTRequest)).E(new g(tPIoTRequest)).A0(1L, new f(enumIoTTransportType)).C(new e(tPIoTRequest)).R0(jf0.a.c());
    }

    public b(@NonNull ThingContext thingContext) {
        E(thingContext);
    }
}
