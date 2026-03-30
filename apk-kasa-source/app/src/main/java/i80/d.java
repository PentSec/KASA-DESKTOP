package i80;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.text.format.Formatter;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import df0.l;
import df0.n;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import wc0.i;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TDPScanHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r30.a f77906a = r30.a.q();

    /* JADX INFO: compiled from: TDPScanHelper.java */
    class a implements df0.g<TDPIoTDevice> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(TDPIoTDevice tDPIoTDevice) throws Exception {
            d.f77906a.z();
        }
    }

    /* JADX INFO: compiled from: TDPScanHelper.java */
    class b implements n<TDPIoTDevice> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f77907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f77908b;

        b(String str, String str2) {
            this.f77907a = str;
            this.f77908b = str2;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(TDPIoTDevice tDPIoTDevice) throws Exception {
            return ac0.b.d(this.f77907a) ? !ac0.b.d(tDPIoTDevice.getDeviceIdMd5()) && tDPIoTDevice.isFactoryDefault() && (ac0.b.d(this.f77908b) || this.f77908b.equals(tDPIoTDevice.getDeviceType())) : this.f77907a.equalsIgnoreCase(tDPIoTDevice.getDeviceIdMd5()) && !tDPIoTDevice.isFactoryDefault();
        }
    }

    /* JADX INFO: compiled from: TDPScanHelper.java */
    class c implements n<TDPIoTDevice> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f77909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f77910b;

        c(String str, String str2) {
            this.f77909a = str;
            this.f77910b = str2;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(TDPIoTDevice tDPIoTDevice) throws Exception {
            return ac0.b.d(this.f77909a) ? !ac0.b.d(tDPIoTDevice.getDeviceIdMd5()) && tDPIoTDevice.isFactoryDefault() && (ac0.b.d(this.f77910b) || this.f77910b.equals(tDPIoTDevice.getDeviceType())) : this.f77909a.equalsIgnoreCase(tDPIoTDevice.getDeviceIdMd5()) && !tDPIoTDevice.isFactoryDefault();
        }
    }

    /* JADX INFO: renamed from: i80.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TDPScanHelper.java */
    class C0526d implements l<Long, t<TDPIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f77911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f77912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f77913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f77914d;

        C0526d(Application application, int i11, String str, long j11) {
            this.f77911a = application;
            this.f77912b = i11;
            this.f77913c = str;
            this.f77914d = j11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<TDPIoTDevice> apply(Long l11) throws Exception {
            return d.i(this.f77911a, this.f77912b).T0(d.h(this.f77911a, this.f77913c, this.f77912b, this.f77914d));
        }
    }

    /* JADX INFO: compiled from: TDPScanHelper.java */
    class e implements l<Boolean, t<Long>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Long> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? q.L(new Exception()) : q.f1(500L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: compiled from: TDPScanHelper.java */
    class f implements l<TDPIoTDevice, String> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(TDPIoTDevice tDPIoTDevice) throws Exception {
            return tDPIoTDevice.getDeviceIdMd5();
        }
    }

    /* JADX INFO: compiled from: TDPScanHelper.java */
    class g implements l<Map<String, TDPIoTDevice>, Iterable<TDPIoTDevice>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterable<TDPIoTDevice> apply(Map<String, TDPIoTDevice> map) throws Exception {
            return map.values();
        }
    }

    @SuppressLint({"MissingPermission"})
    private static String d(Application application) {
        WifiManager wifiManager = (WifiManager) application.getSystemService(ResetParams.WIFI);
        if (wifiManager == null || wifiManager.getDhcpInfo() == null) {
            return "255.255.255.255";
        }
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        int i11 = dhcpInfo.ipAddress;
        int i12 = dhcpInfo.netmask;
        return Formatter.formatIpAddress((~i12) | (i11 & i12));
    }

    private static boolean e(String str, long j11) {
        return !(i.k().r() && i.k().q(str)) || System.currentTimeMillis() - j11 > 5000;
    }

    public static q<TDPIoTDevice> f(Application application, String str, int i11, String str2, String str3) {
        return g(application, str, i11).Y0(new c(str2, str3)).N(new b(str2, str3)).G(new a());
    }

    private static q<TDPIoTDevice> g(Application application, String str, int i11) {
        return i(application, i11).T0(h(application, str, i11, System.currentTimeMillis())).r0(q.K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q<TDPIoTDevice> h(Application application, String str, int i11, long j11) {
        return q.h0(Boolean.valueOf(e(str, j11))).P(new e()).P(new C0526d(application, i11, str, j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q<TDPIoTDevice> i(Application application, int i11) {
        return f77906a.x(d(application), i11, 500, 500).V(new g()).w(new f());
    }
}
