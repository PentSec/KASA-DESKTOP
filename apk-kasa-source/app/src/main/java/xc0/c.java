package xc0;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: HomeLoadingOptLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f92708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f92709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f92710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f92711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f92712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f92713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f92714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f92715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f92716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static long f92717j;

    public static void A(int i11) {
        b("GetThingCloudDeviceTimeCost", "" + (System.currentTimeMillis() - f92711d) + " size:" + i11);
        b("GetThingCloudDeviceTime", "" + (System.currentTimeMillis() - f92708a) + " size:" + i11);
    }

    public static void B(int i11, long j11) {
        e("printGetThingDeviceListRetry", " curSize:" + i11 + " totalSize:" + j11);
    }

    public static void C() {
        b("homeLoadingTime", "" + (System.currentTimeMillis() - f92708a));
    }

    public static void D(int i11) {
        b("printKasaUDPRECost", "time:" + (System.currentTimeMillis() - f92716i) + " size:" + i11);
    }

    public static void E(int i11) {
        b("printKasaUDPCost", "time:" + (System.currentTimeMillis() - f92715h) + " size:" + i11);
    }

    public static void F() {
        b("removeBackupCacheDeviceCost", "" + (System.currentTimeMillis() - f92712e));
        b("removeBackupCacheDevice", "" + (System.currentTimeMillis() - f92708a));
    }

    public static void G() {
        b("saveIoTDeviceListLocalCacheCost", "" + (System.currentTimeMillis() - f92712e));
        b("saveIoTDeviceListLocalCache", "" + (System.currentTimeMillis() - f92708a));
    }

    public static void H() {
        b("sendIoDeviceUpdateEvent", "" + (System.currentTimeMillis() - f92712e));
    }

    public static void I(int i11) {
        b("StartTransformTDPDeviceCost", "" + (System.currentTimeMillis() - f92712e) + "size:" + i11);
        b("StartTransformTDPDevice", "" + (System.currentTimeMillis() - f92708a) + "size:" + i11);
    }

    public static void J() {
        b("printTDPSubjectComplete", SSLClient.WHITE_SPACE);
    }

    public static void K(int i11) {
        b("printTDPSubjectNext", " size:" + i11);
    }

    public static void L() {
        b("transformTDPDeviceDataEndCost", "" + (System.currentTimeMillis() - f92712e));
        b("transformTDPDeviceDataEnd", "" + (System.currentTimeMillis() - f92708a));
    }

    public static void M() {
        f92713f = System.currentTimeMillis();
        b("startAllBroadcastTime", "" + f92713f);
    }

    public static void N() {
        f92714g = System.currentTimeMillis();
        b("startAllTDPTime", "" + f92714g);
    }

    public static void O() {
        f92717j = System.currentTimeMillis();
        b("startDirectlyGetDeviceListTime", "" + f92717j);
    }

    public static void P() {
        f92716i = System.currentTimeMillis();
        b("startKasaUDPRETime", "" + f92716i);
    }

    public static void Q() {
        f92715h = System.currentTimeMillis();
        b("startKasaUDPTime", "" + f92715h);
    }

    public static void a(String str) {
        b("checkAppServerUrl already get ", "url:" + str);
    }

    public static void b(String str, String str2) {
        qb0.a.d("HomeLoadingOptLog", str + "--" + str2);
    }

    public static void c(String str) {
        qb0.a.d("DashBoardLoginLog", str);
    }

    public static void d() {
        b("dumpDirectlyGetDeviceListCost", "time:" + (System.currentTimeMillis() - f92717j));
    }

    public static void e(String str, String str2) {
        qb0.a.f("HomeLoadingOptLog", str + "--" + str2);
    }

    public static void f(String str) {
        e("getAllDeviceListByPageError", str);
    }

    public static void g(int i11, int i12, String str) {
        b("sendGetThingList method start", " page:" + i11 + " size:" + i12 + " types:" + str + " timestamp:" + System.currentTimeMillis());
    }

    public static void h(String str) {
        b("sendGetThingList method error", str);
    }

    public static void i(String str, int i11, int i12, String str2) {
        b("sendGetThingList", "url:" + str + " page:" + i11 + " size:" + i12 + " types:" + str2 + " timestamp:" + System.currentTimeMillis());
    }

    public static void j() {
        b("startLoginCloudEnd", "" + (System.currentTimeMillis() - f92708a));
        b("logCloudLoginTime", "" + (System.currentTimeMillis() - f92709b));
    }

    public static void k() {
        b("logLoginEndTime", "" + (System.currentTimeMillis() - f92709b));
    }

    public static void l() {
        f92712e = System.currentTimeMillis();
        b("logStartGetAllDeviceList", "" + (f92712e - f92708a));
    }

    public static void m() {
        f92710c = System.currentTimeMillis();
        b("logStartGetCloudDeviceTime", "" + (f92710c - f92708a));
    }

    public static void n() {
        f92711d = System.currentTimeMillis();
        b("logStartGetThingCloudDeviceTime", "" + (f92711d - f92708a));
    }

    public static void o() {
        f92709b = System.currentTimeMillis();
        b("logStartLoginTime", "" + f92709b);
        b("logStartLoginTimeFromStartup", "" + (f92709b - f92708a));
    }

    public static void p() {
        b("logStartupActivity", "" + (System.currentTimeMillis() - f92708a));
    }

    public static void q() {
        f92708a = System.currentTimeMillis();
        qb0.a.f("HomeLoadingOptLog", "logStartupAppTime:" + System.currentTimeMillis());
    }

    public static void r(int i11) {
        b("printAllBroadcastCost", "time:" + (System.currentTimeMillis() - f92713f) + " size:" + i11);
    }

    public static void s(int i11) {
        b("printAllTDPCost", "time:" + (System.currentTimeMillis() - f92714g) + " size:" + i11);
    }

    public static void t(int i11) {
        b("combineIOTDeviceAndTDPDeviceDataOnlineEndCost", "" + (System.currentTimeMillis() - f92712e) + " size:" + i11);
        b("combineIOTDeviceAndTDPDeviceDataOnlineEnd", "" + (System.currentTimeMillis() - f92708a) + " size:" + i11);
    }

    public static void u(String str) {
        b("deviceLoadingInPageTime", str + "——" + (System.currentTimeMillis() - f92708a));
    }

    public static void v(String str, String str2) {
        b("deviceLoadingTime", str + "|" + str2 + "——" + (System.currentTimeMillis() - f92708a));
    }

    public static void w(int i11) {
        b("getAllDeviceListTime", "" + (System.currentTimeMillis() - f92712e) + " size:" + i11);
        b("getAllDeviceListTime From startup-", "" + (System.currentTimeMillis() - f92708a) + " size:" + i11);
    }

    public static void x(String str) {
        b("getAllThingListByPageFirstHomeOnlineError", str);
    }

    public static void y(String str) {
        e("GetCloudDeviceListAndThingShadowListError", str);
    }

    public static void z(int i11) {
        b("printGetIotDeviceListComponentAndDeviceInfo", "" + (System.currentTimeMillis() - f92712e) + " size:" + i11);
    }
}
