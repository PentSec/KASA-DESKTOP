package i80;

import android.app.Application;
import android.text.TextUtils;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.l;
import df0.n;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import wc0.i;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TDPScanCameraHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r30.a f77896a = r30.a.q();

    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class a implements df0.g<TDPCameraDevice> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(TDPCameraDevice tDPCameraDevice) throws Exception {
            c.f77896a.z();
        }
    }

    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class b implements n<TDPCameraDevice> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f77897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f77898b;

        b(String str, boolean z11) {
            this.f77897a = str;
            this.f77898b = z11;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(TDPCameraDevice tDPCameraDevice) throws Exception {
            if (!ac0.b.d(this.f77897a)) {
                return this.f77897a.equalsIgnoreCase(tDPCameraDevice.getDeviceIdMd5()) && !TextUtils.isEmpty(tDPCameraDevice.getOwner());
            }
            if (!ac0.b.d(tDPCameraDevice.getDeviceIdMd5())) {
                if (TextUtils.isEmpty(tDPCameraDevice.getOwner())) {
                    return true;
                }
                if (!TextUtils.isEmpty(tDPCameraDevice.getOwner()) && TextUtils.equals("192.168.191.1", tDPCameraDevice.getIp())) {
                    return true;
                }
                if (this.f77898b && tDPCameraDevice.isResetWiFi()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: i80.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class C0525c implements n<TDPCameraDevice> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f77899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EnumDeviceType f77900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f77901c;

        C0525c(String str, EnumDeviceType enumDeviceType, boolean z11) {
            this.f77899a = str;
            this.f77900b = enumDeviceType;
            this.f77901c = z11;
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(TDPCameraDevice tDPCameraDevice) throws Exception {
            EnumDeviceType enumDeviceType;
            EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(tDPCameraDevice.getDeviceType());
            if (!ac0.b.d(this.f77899a)) {
                return this.f77899a.equalsIgnoreCase(tDPCameraDevice.getDeviceIdMd5()) && !TextUtils.isEmpty(tDPCameraDevice.getOwner());
            }
            if (!ac0.b.d(tDPCameraDevice.getDeviceIdMd5()) && ((enumDeviceType = this.f77900b) == null || enumDeviceType == enumDeviceTypeFromType)) {
                if (TextUtils.isEmpty(tDPCameraDevice.getOwner())) {
                    return true;
                }
                if (!TextUtils.isEmpty(tDPCameraDevice.getOwner()) && TextUtils.equals("192.168.191.1", tDPCameraDevice.getIp())) {
                    return true;
                }
                if (this.f77901c && tDPCameraDevice.isResetWiFi()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class d implements l<Long, t<TDPCameraDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f77902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f77903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f77904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f77905d;

        d(Application application, int i11, String str, long j11) {
            this.f77902a = application;
            this.f77903b = i11;
            this.f77904c = str;
            this.f77905d = j11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<TDPCameraDevice> apply(Long l11) throws Exception {
            return c.h(this.f77902a, this.f77903b).T0(c.g(this.f77902a, this.f77904c, this.f77903b, this.f77905d));
        }
    }

    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class e implements l<Boolean, t<Long>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Long> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? q.L(new Exception()) : q.f1(500L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class f implements l<TDPCameraDevice, String> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(TDPCameraDevice tDPCameraDevice) throws Exception {
            return tDPCameraDevice.getDeviceIdMd5();
        }
    }

    /* JADX INFO: compiled from: TDPScanCameraHelper.java */
    class g implements l<Map<String, TDPCameraDevice>, Iterable<TDPCameraDevice>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterable<TDPCameraDevice> apply(Map<String, TDPCameraDevice> map) throws Exception {
            return map.values();
        }
    }

    private static boolean d(String str, long j11) {
        return !i.k().r() || System.currentTimeMillis() - j11 > 5000;
    }

    public static q<TDPCameraDevice> e(Application application, String str, int i11, String str2, boolean z11, EnumDeviceType enumDeviceType) {
        return f(application, str, i11).Y0(new C0525c(str2, enumDeviceType, z11)).N(new b(str2, z11)).G(new a());
    }

    private static q<TDPCameraDevice> f(Application application, String str, int i11) {
        return h(application, i11).T0(g(application, str, i11, System.currentTimeMillis())).r0(q.K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q<TDPCameraDevice> g(Application application, String str, int i11, long j11) {
        return q.h0(Boolean.valueOf(d(str, j11))).P(new e()).P(new d(application, i11, str, j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q<TDPCameraDevice> h(Application application, int i11) {
        return f77896a.w(i11, 500, 500).V(new g()).w(new f());
    }
}
