package j30;

import android.text.TextUtils;
import android.util.Base64;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceAccountBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceAccountParams;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtapoiotnetwork.transport.http.bean.handshake.HandShakeRequest;
import com.tplink.libtapoiotnetwork.transport.http.bean.handshake.HandShakeResponse;
import com.tplink.libtapoiotnetwork.transport.http.bean.login.LoginDeviceRequest;
import com.tplink.libtapoiotnetwork.transport.http.bean.login.LoginDeviceResponse;
import com.tplink.libtapoiotnetwork.transport.http.bean.secure.SecurePassThroughRequest;
import com.tplink.libtapoiotnetwork.transport.http.bean.secure.SecurePassThroughResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeoutException;
import retrofit2.HttpException;
import ze0.q;
import ze0.t;
import ze0.v;

/* JADX INFO: compiled from: IoTHTTPTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends h30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j30.c f79796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l30.c f79797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k30.a f79798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k30.a f79799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f79800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile long f79801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j30.a f79802h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f79805k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q<String> f79807m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q<String> f79808n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.subjects.c<IoTDataWrapper<String>> f79803i = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f79804j = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q<String> f79806l = new h();

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class a implements df0.g<io.reactivex.disposables.b> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            b.this.w();
        }
    }

    /* JADX INFO: renamed from: j30.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class C0554b implements df0.g<String> {
        C0554b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            b.this.f79800f = false;
            b.this.f79801g = System.currentTimeMillis();
            b.this.f79803i.onNext(new IoTDataWrapper(str));
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            b.this.f79800f = false;
            b.this.f79797c.a();
            b.this.f79797c.l();
            th2.printStackTrace();
            b.this.f79803i.onNext(new IoTDataWrapper(th2));
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class d implements df0.l<HandShakeResponse, t<String>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(HandShakeResponse handShakeResponse) throws Exception {
            return b.this.f79808n;
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            b.this.B(th2);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class f implements df0.n<Throwable> {
        f() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return b.this.I(th2);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class g implements df0.l<SecurePassThroughResponse, TPIoTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f79815a;

        g(TPIoTRequest tPIoTRequest) {
            this.f79815a = tPIoTRequest;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPIoTResponse apply(SecurePassThroughResponse securePassThroughResponse) throws IoTTransportException {
            if (securePassThroughResponse == null) {
                throw new IoTTransportException(1112, "response is null");
            }
            if (securePassThroughResponse.getErrorCode() != 0) {
                throw new IoTTransportException(securePassThroughResponse.getErrorCode(), securePassThroughResponse.getErrMsg());
            }
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            if (securePassThroughResponse.getResult() != null) {
                securePassThroughResponse.getResult().setResponse(b.this.f79802h.a(securePassThroughResponse.getResult().getResponse()));
                b.this.O(this.f79815a, securePassThroughResponse);
            }
            tPIoTResponse.setErrorCode(securePassThroughResponse.getErrorCode());
            SecurePassThroughResponse.ResultBean result = securePassThroughResponse.getResult();
            if (result != null && result.getResponse() != null) {
                tPIoTResponse.setResult(result.getResponse());
            }
            return tPIoTResponse;
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class h extends q<String> {
        h() {
        }

        @Override // ze0.q
        protected void Q0(v<? super String> vVar) {
            vVar.onNext(b.this.f79797c.h());
            vVar.onComplete();
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class i implements df0.l<Integer, t<String>> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(Integer num) throws Exception {
            if (b.this.f79796b == null) {
                throw new IoTTransportException(-1, "param is null");
            }
            b bVar = b.this;
            return bVar.K(bVar.f79796b.g(), b.this.f79796b.e(), true);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class j implements df0.n<String> {
        j() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(String str) throws Exception {
            return !TextUtils.isEmpty(str);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class k implements df0.g<HandShakeResponse> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(HandShakeResponse handShakeResponse) throws Exception {
            String str;
            if (handShakeResponse != null && handShakeResponse.getResult() != null && !TextUtils.isEmpty(handShakeResponse.getResult().getKey())) {
                b.this.f79802h.b(handShakeResponse.getResult().getKey());
                return;
            }
            int errorCode = handShakeResponse == null ? 1100 : handShakeResponse.getErrorCode();
            if (handShakeResponse == null) {
                str = "hand shake response is null";
            } else {
                str = handShakeResponse.getErrMsg() + ".";
            }
            throw new IoTTransportException(errorCode, str);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class l implements df0.l<SecurePassThroughResponse, t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f79821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f79822b;

        l(TPIoTRequest tPIoTRequest, boolean z11) {
            this.f79821a = tPIoTRequest;
            this.f79822b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(SecurePassThroughResponse securePassThroughResponse) throws Exception {
            LoginDeviceResponse loginDeviceResponse;
            if (securePassThroughResponse == null || securePassThroughResponse.getErrorCode() != 0) {
                throw new IoTTransportException(securePassThroughResponse != null ? securePassThroughResponse.getErrorCode() : 1111, securePassThroughResponse == null ? "login Response is null " : securePassThroughResponse.getErrMsg());
            }
            if (securePassThroughResponse.getResult() != null) {
                securePassThroughResponse.getResult().setResponse(b.this.f79802h.a(securePassThroughResponse.getResult().getResponse()));
                b.this.O(this.f79821a, securePassThroughResponse);
                loginDeviceResponse = (LoginDeviceResponse) xc0.b.b(securePassThroughResponse.getResult().getResponse(), LoginDeviceResponse.class);
            } else {
                loginDeviceResponse = null;
            }
            if (loginDeviceResponse != null && loginDeviceResponse.getErrorCode() == 9998 && b.this.f79796b != null && !TextUtils.isEmpty(b.this.f79796b.a()) && this.f79822b) {
                qb0.a.f("ffs", "FFS login in devices failed, 9998");
                return b.this.L();
            }
            if (loginDeviceResponse == null || loginDeviceResponse.getErrorCode() != 0) {
                throw new IoTTransportException(loginDeviceResponse != null ? loginDeviceResponse.getErrorCode() : 1111, "login in devices failed ");
            }
            String token = loginDeviceResponse.getResult().getToken();
            b.this.f79797c.m(token);
            return q.h0(token);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class m implements df0.l<String, t<String>> {
        m() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(String str) throws Exception {
            b.this.f79797c.m(str);
            DeviceAccountParams deviceAccountParams = new DeviceAccountParams();
            deviceAccountParams.setDeviceAccount(new DeviceAccountBean(b.this.f79796b.g(), b.this.f79796b.e()));
            return b.this.Q(deviceAccountParams, str);
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class n implements df0.l<SecurePassThroughResponse, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f79825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f79826b;

        n(TPIoTRequest tPIoTRequest, String str) {
            this.f79825a = tPIoTRequest;
            this.f79826b = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(SecurePassThroughResponse securePassThroughResponse) throws Exception {
            IoTResult ioTResult;
            if (securePassThroughResponse == null || securePassThroughResponse.getErrorCode() != 0) {
                throw new IoTTransportException(securePassThroughResponse != null ? securePassThroughResponse.getErrorCode() : 1111, securePassThroughResponse == null ? "FFS sync Account Response is null " : securePassThroughResponse.getErrMsg());
            }
            if (securePassThroughResponse.getResult() != null) {
                securePassThroughResponse.getResult().setResponse(b.this.f79802h.a(securePassThroughResponse.getResult().getResponse()));
                b.this.O(this.f79825a, securePassThroughResponse);
                ioTResult = (IoTResult) xc0.b.b(securePassThroughResponse.getResult().getResponse(), IoTResult.class);
            } else {
                ioTResult = null;
            }
            if (ioTResult == null || ioTResult.getErrCode() != 0) {
                throw new IoTTransportException(ioTResult != null ? ioTResult.getErrCode() : 1111, "FSS sync device account failed");
            }
            return this.f79826b;
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class o implements df0.l<HandShakeResponse, t<SecurePassThroughResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f79828a;

        o(TPIoTRequest tPIoTRequest) {
            this.f79828a = tPIoTRequest;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<SecurePassThroughResponse> apply(HandShakeResponse handShakeResponse) throws Exception {
            b bVar = b.this;
            return bVar.y(bVar.C(this.f79828a));
        }
    }

    /* JADX INFO: compiled from: IoTHTTPTransport.java */
    class p implements df0.l<IoTDataWrapper<String>, t<SecurePassThroughResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f79830a;

        p(TPIoTRequest tPIoTRequest) {
            this.f79830a = tPIoTRequest;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<SecurePassThroughResponse> apply(IoTDataWrapper<String> ioTDataWrapper) throws Exception {
            if (ioTDataWrapper.getData() == null) {
                return q.L(ioTDataWrapper.getThrowable());
            }
            if ("login_device_test".equals(this.f79830a.getMethod())) {
                return q.h0(new SecurePassThroughResponse(0));
            }
            b bVar = b.this;
            return bVar.z(bVar.C(this.f79830a), ioTDataWrapper.getData());
        }
    }

    public b(j30.c cVar) {
        q<String> qVarP = q.h0(0).P(new i());
        this.f79807m = qVarP;
        this.f79808n = q.l(this.f79806l, qVarP).N(new j()).O().m();
        this.f79796b = cVar;
        j30.a aVar = new j30.a();
        this.f79802h = aVar;
        this.f79797c = new l30.c(aVar);
        this.f79798d = (k30.a) new j30.d(null).a(cVar.f(), k30.a.class, this.f79797c, true);
        this.f79799e = (k30.a) new j30.d(null).a(cVar.f(), k30.a.class, this.f79797c, false);
    }

    private <T> q<SecurePassThroughResponse> A(SecurePassThroughRequest securePassThroughRequest, String str) {
        return this.f79799e.c(str, securePassThroughRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecurePassThroughRequest C(TPIoTRequest tPIoTRequest) {
        String strH = xc0.b.h(tPIoTRequest, TPIoTRequest.class);
        N(tPIoTRequest);
        return new SecurePassThroughRequest(new SecurePassThroughRequest.ParamsBean(this.f79802h.c(strH)));
    }

    private <T> q<HandShakeResponse> D(TPIoTRequest<T> tPIoTRequest) {
        return x(tPIoTRequest);
    }

    private q<HandShakeResponse> E() {
        HandShakeRequest handShakeRequest = new HandShakeRequest();
        try {
            handShakeRequest.setKey(this.f79802h.e());
            TPIoTRequest tPIoTRequest = new TPIoTRequest();
            tPIoTRequest.setMethod("handshake");
            tPIoTRequest.setParams(handShakeRequest);
            return D(tPIoTRequest).G(new k());
        } catch (NoSuchAlgorithmException unused) {
            return q.L(new IoTTransportException(1003));
        }
    }

    private boolean F() {
        return System.currentTimeMillis() - this.f79801g <= 5000;
    }

    private boolean G(Throwable th2) {
        if (!(th2 instanceof IoTTransportException)) {
            return false;
        }
        IoTTransportException ioTTransportException = (IoTTransportException) th2;
        return ioTTransportException.getErrCode() == 1003 || ioTTransportException.getErrCode() == -1501;
    }

    private boolean H(Throwable th2) {
        return (th2 instanceof SocketException) && "Connection reset".equals(th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I(Throwable th2) {
        if (!(th2 instanceof IoTTransportException)) {
            return H(th2);
        }
        if (((IoTTransportException) th2).getErrCode() != 9999) {
            return false;
        }
        if (!this.f79800f && !F()) {
            this.f79797c.l();
            this.f79797c.a();
        }
        return true;
    }

    private boolean J(Throwable th2) {
        return (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException) || ((th2 instanceof HttpException) && ((HttpException) th2).code() >= 300) || (th2 instanceof TimeoutException) || G(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<String> L() {
        return K(this.f79796b.g(), this.f79796b.a(), false).P(new m());
    }

    private <T> q<SecurePassThroughResponse> M(TPIoTRequest<T> tPIoTRequest) {
        return q.h0(new HandShakeResponse()).P(new o(tPIoTRequest));
    }

    private void N(TPIoTRequest<?> tPIoTRequest) {
        qb0.a.d("IOT_HTTP", "Url: [" + this.f79796b.f() + "]\nDeviceIdMD5: [" + this.f79796b.b() + "]\nRequest@[" + tPIoTRequest.hashCode() + "]\n" + xc0.b.k(tPIoTRequest) + "\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(TPIoTRequest<?> tPIoTRequest, SecurePassThroughResponse securePassThroughResponse) {
        int iHashCode = tPIoTRequest.hashCode();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Url: " + this.f79796b.f());
        sb2.append("\n");
        sb2.append("DeviceIdMD5: [");
        sb2.append(this.f79796b.b());
        sb2.append("]\n");
        sb2.append("Response of Request@[");
        sb2.append(iHashCode);
        sb2.append("] {\n");
        sb2.append("    method=");
        sb2.append(tPIoTRequest.getMethod());
        sb2.append("\n}\n");
        sb2.append("Response Start ====>\n");
        String response = securePassThroughResponse.getResult().getResponse();
        try {
            sb2.append(xc0.b.k(xc0.b.b(response, com.google.gson.h.class)));
            sb2.append("\n");
        } catch (Exception unused) {
            sb2.append(response);
            sb2.append("\n");
        }
        sb2.append("<=============== END\n");
        qb0.a.d("IOT_HTTP", sb2.toString());
    }

    private <T> q<SecurePassThroughResponse> P(TPIoTRequest<T> tPIoTRequest) {
        return this.f79803i.W0(1L).H(new a()).P(new p(tPIoTRequest));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<String> Q(DeviceAccountParams deviceAccountParams, String str) {
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        tPIoTRequest.setMethod(AbstractSmartDevice.accountSync);
        tPIoTRequest.setParams(deviceAccountParams);
        return A(C(tPIoTRequest), str).i0(new n(tPIoTRequest, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (this.f79802h.f() && !TextUtils.isEmpty(this.f79797c.h())) {
            this.f79803i.onNext(new IoTDataWrapper<>(this.f79797c.h()));
            return;
        }
        synchronized (this.f79804j) {
            if (!this.f79800f && (!this.f79802h.f() || TextUtils.isEmpty(this.f79797c.h()))) {
                this.f79800f = true;
                E().P(new d()).N0(new C0554b(), new c());
            }
        }
    }

    private <T> q<HandShakeResponse> x(TPIoTRequest<T> tPIoTRequest) {
        return this.f79799e.b(tPIoTRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> q<SecurePassThroughResponse> y(SecurePassThroughRequest securePassThroughRequest) {
        return this.f79799e.a(securePassThroughRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> q<SecurePassThroughResponse> z(SecurePassThroughRequest securePassThroughRequest, String str) {
        return this.f79798d.c(str, securePassThroughRequest);
    }

    public void B(Throwable th2) {
        if (J(th2)) {
            g(false);
        }
    }

    public q<String> K(String str, String str2, boolean z11) {
        LoginDeviceRequest loginDeviceRequest = new LoginDeviceRequest();
        loginDeviceRequest.setUsername(Base64.encodeToString(ac0.a.i(str).getBytes(), 2));
        j30.c cVar = this.f79796b;
        if (cVar == null || cVar.d() != 2) {
            loginDeviceRequest.setPassword(Base64.encodeToString(str2.getBytes(), 2));
        } else {
            loginDeviceRequest.setPassword2(Base64.encodeToString(ac0.a.i(str2).getBytes(), 2));
        }
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        tPIoTRequest.setMethod("login_device");
        tPIoTRequest.setParams(loginDeviceRequest);
        return M(tPIoTRequest).P(new l(tPIoTRequest, z11));
    }

    public void R(j30.c cVar) {
        if (!TextUtils.equals(this.f79796b.f(), cVar.f())) {
            this.f79798d = (k30.a) new j30.d(null).a(cVar.f(), k30.a.class, this.f79797c, true);
            this.f79799e = (k30.a) new j30.d(null).a(cVar.f(), k30.a.class, this.f79797c, false);
        }
        this.f79796b = cVar;
    }

    @Override // h30.a
    public void e() {
        io.reactivex.disposables.b bVar = this.f79805k;
        if (bVar != null) {
            bVar.dispose();
            this.f79805k = null;
        }
        super.e();
    }

    @Override // h30.a
    public <T> q<TPIoTResponse> f(TPIoTRequest<T> tPIoTRequest) throws IoTTransportException {
        if (d()) {
            return P(tPIoTRequest).i0(new g(tPIoTRequest)).A0(1L, new f()).E(new e());
        }
        throw new IoTTransportException(1002);
    }
}
