package com.tplink.libbaseui.base.core;

import a30.f;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.multidex.MultiDexApplication;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tplink.iot.cloud.bean.common.IoTWebServiceIdParams;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libmediaapi.init.TPMediaKit;
import com.tplink.libmediaapi.init.apicallback.MediaCallBack;
import com.tplink.libmediaapi.live.apienum.EnumBitStreamType;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.model.Status;
import com.tplink.libtapocameranetwork.model.UpnpCommStatus;
import com.tplink.libtpappcommonmedia.bean.MediaConnectionParam;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import k70.c;
import okhttp3.logging.HttpLoggingInterceptor;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;
import w30.g;

/* JADX INFO: loaded from: classes6.dex */
public class AppContext extends MultiDexApplication {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static AppContext f64084c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f64085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected g7.f f64086b;

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.h(th2, "", new Object[0]);
        }
    }

    private class c extends g7.c {
        private c() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            if (com.tplink.libbaseui.base.core.m.f()) {
                q.a.i();
                q.a.h();
            }
            q.a.e(AppContext.this);
        }

        /* synthetic */ c(AppContext appContext, a aVar) {
            this();
        }
    }

    public class d extends g7.c {
        public d() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            Trace.beginSection("AppContext#initAppEnvironment");
            q30.e.e(AppContext.this);
            com.tplink.libbaseui.base.core.h.f64140b = q30.e.b();
            com.tplink.libbaseui.base.core.h.f64142d = g0.d(AppContext.this);
            com.tplink.libbaseui.base.core.h.f64143e = AppContext.this.getPackageName();
            com.tplink.libbaseui.base.core.h.f64144f = g0.c(AppContext.this);
            Trace.endSection();
        }
    }

    public class e extends g7.c {
        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void r(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            qb0.a.k("Cloud Log:", str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void s(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            qb0.a.k("IoTCloud Log:", str);
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Arrays.asList(k.class, d.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            Trace.beginSection("AppContext#initCloudEnvironment");
            n7.a aVar = new n7.a();
            String str = com.tplink.libbaseui.base.core.h.f64139a;
            aVar.x(str);
            aVar.z(com.tplink.libbaseui.base.core.h.f64142d);
            aVar.C(com.tplink.libbaseui.base.core.h.e());
            aVar.F(ResetParams.WIFI);
            aVar.K(com.tplink.libbaseui.base.core.h.f64140b);
            aVar.y(com.tplink.libbaseui.base.core.h.f64143e);
            aVar.G(com.tplink.libbaseui.base.core.h.f64141c);
            aVar.D(Locale.getDefault().toString());
            aVar.E(com.tplink.libbaseui.base.core.h.f64145g);
            aVar.M(com.tplink.libbaseui.base.core.h.f64146h);
            aVar.L(com.tplink.libbaseui.base.core.h.f64147i);
            aVar.A("nbu_access_key", com.tplink.libbaseui.base.core.m.a());
            aVar.A("nbu_secret", com.tplink.libbaseui.base.core.m.b());
            aVar.A("nbu_app_cid_app_type", str);
            aVar.w(q10.a.c());
            aVar.J(q10.a.d());
            q10.a.C(aVar);
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair<>("*.tplinknbu.com", "sha256/1aRdjLcdKmZ5w7j8FqmNMee/emL17odWBLKhAnOEbmg="));
            arrayList.add(new Pair<>("*.tplinknbu.com", "sha256/4H6OXny7MqJPbCOTpHyS0fSSUeHk/I5nKbIyuQwnfsA="));
            arrayList.add(new Pair<>("*.tplinknbu.com", "sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E="));
            map.put("nbu_cloud_pin_type", arrayList);
            aVar.H(map);
            n7.a.I(true, new HttpLoggingInterceptor.Logger() { // from class: com.tplink.libbaseui.base.core.a
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public final void log(String str2) {
                    AppContext.e.r(str2);
                }
            });
            IoTWebServiceIdParams ioTWebServiceIdParams = q10.a.y() ? new IoTWebServiceIdParams(q10.a.k(), q10.a.l(), q10.a.m()) : new IoTWebServiceIdParams("nbu.iot-app-server.app", "nbu.iot-cloud-gateway.app", "nbu.iot-security.appdevice");
            aq.r.f(new HttpLoggingInterceptor.Logger() { // from class: com.tplink.libbaseui.base.core.b
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public final void log(String str2) {
                    AppContext.e.s(str2);
                }
            });
            u10.a.n(aVar, "https://app-server.iot.i.tplinknbu.com", ioTWebServiceIdParams);
            Trace.endSection();
        }
    }

    private class f extends g7.c {
        private f() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            r30.a.q().s(AppContext.this);
            wc0.i.k().o(AppContext.this);
        }

        /* synthetic */ f(AppContext appContext, a aVar) {
            this();
        }
    }

    private class g extends g7.c {
        private g() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(m.class);
        }

        @Override // g7.b
        public void run() {
            f00.a.a();
        }

        /* synthetic */ g(AppContext appContext, a aVar) {
            this();
        }
    }

    private class h extends g7.c {
        private h() {
        }

        @Override // g7.c
        public int f() {
            return 19;
        }

        @Override // g7.b
        public void run() {
            if (com.tplink.libbaseui.base.core.m.l()) {
                com.tplink.libbaseui.base.core.n.a().b(AppContext.this.getApplicationContext());
            }
            if (com.tplink.libbaseui.base.core.m.l()) {
                LoggerFactory.setLogger(bq.t.class.getName());
            }
        }

        /* synthetic */ h(AppContext appContext, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class i extends g7.c {
        private i() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(k.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            z70.d.b(AppContext.this);
            TPMediaKit.initSDK(AppContext.this, new a());
        }

        /* synthetic */ i(AppContext appContext, a aVar) {
            this();
        }

        class a implements MediaCallBack {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(EnumBitStreamType enumBitStreamType, com.tplink.libtpmediaother.database.model.c cVar) {
                cVar.C(enumBitStreamType.getValue());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void e(String str, String str2, String str3, ALCameraDevice aLCameraDevice, int i11, FileMemoryInfo fileMemoryInfo) {
                fileMemoryInfo.C(str);
                fileMemoryInfo.t(str2);
                fileMemoryInfo.r(str3);
                fileMemoryInfo.p(z70.a.a());
                fileMemoryInfo.q(aLCameraDevice.getDeviceAlias());
                fileMemoryInfo.s(aLCameraDevice.getModel());
                fileMemoryInfo.D(i11);
                fileMemoryInfo.B(str2);
                CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
                if (cameraAvatarInfo != null) {
                    if (org.apache.commons.lang.b.c(cameraAvatarInfo.getAvatarDefault())) {
                        fileMemoryInfo.A(cameraAvatarInfo.getAvatarRemoteUrl());
                    }
                    fileMemoryInfo.z(cameraAvatarInfo.getAvatarName());
                }
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean forbidP2P() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean forbidRelay() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void forceUpdateP2PSharePassword(String str) {
                ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).a1();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getAccessKey() {
                return q10.a.c();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public ze0.q<Pair<byte[], byte[]>> getAesEncryptKey(String str) {
                return ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).b1();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public EnumBitStreamType getBitStreamType(String str) {
                try {
                    com.tplink.libtpmediaother.database.model.c cVarQ = z70.o.q(str);
                    if (TextUtils.isEmpty(cVarQ.n())) {
                        return null;
                    }
                    return EnumBitStreamType.fromString(cVarQ.n());
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return null;
                }
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getCipcServerUrl() {
                return null;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getEnvironment() {
                return null;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getLoginCloudUserName() {
                return z70.a.b();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getLoginToken() {
                return z70.a.d();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getMediaLoginPassword() {
                return z70.a.e();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getPskId(String str) {
                ALCameraDevice cameraDevice;
                return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getUpnpPsk() == null) ? "" : cameraDevice.getUpnpPsk().getPskIdentity();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getPskPwd(String str) {
                ALCameraDevice cameraDevice;
                return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getUpnpPsk() == null) ? "" : cameraDevice.getUpnpPsk().getPsk();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getSecret() {
                return q10.a.d();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getServerUrl() {
                return com.tplink.libbaseui.base.core.h.e();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getUpnpIp(String str) {
                ALCameraDevice cameraDevice;
                return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getPubIp() == null || TextUtils.isEmpty(cameraDevice.getPubIp().getIp()) || "null".equals(cameraDevice.getPubIp().getIp())) ? "" : cameraDevice.getPubIp().getIp();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public int getUpnpPort(String str) {
                ALCameraDevice cameraDevice;
                if (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getUpnpStatus() == null || cameraDevice.getUpnpStatus().getVHttpd() == null || TextUtils.isEmpty(cameraDevice.getUpnpStatus().getVHttpd().getExtPort())) {
                    return -1;
                }
                try {
                    return Integer.parseInt(cameraDevice.getUpnpStatus().getVHttpd().getExtPort());
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return -1;
                }
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getUpnpStatus(String str) {
                ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
                if (cameraDevice == null || cameraDevice.getUpnpCommStatus() == null || cameraDevice.getUpnpCommStatus().getStatus() == null) {
                    return null;
                }
                return cameraDevice.getUpnpCommStatus().getStatus().name();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public int getUpnpTimestamp(String str) {
                ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
                if (cameraDevice != null) {
                    try {
                        if (cameraDevice.getUpnpCommStatus() != null && cameraDevice.getUpnpCommStatus().getTimestamp() != null) {
                            return Integer.parseInt(cameraDevice.getUpnpCommStatus().getTimestamp());
                        }
                    } catch (Exception unused) {
                    }
                }
                return 0;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public String getUuid() {
                return q30.e.b();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isAutoStream(String str) {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isCipcEnable() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isFFmpegCanary() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isForceSoftDecode() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isMqttEnable() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isOldProcessEnable() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isRelayRefactorCanaryUser() {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isSoftwareDecode(String str) {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean isUpnpEnabled(String str) {
                ALCameraDevice cameraDevice;
                return (str == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getUpnpInfo() == null || !"on".equals(cameraDevice.getUpnpInfo().getEnabled()) || cameraDevice.getUpnpStatus() == null || cameraDevice.getUpnpStatus().getVHttpd() == null || cameraDevice.getUpnpStatus().getVHttpd().getStatus() == null || cameraDevice.getUpnpStatus().getVHttpd().getStatus().equals("off")) ? false : true;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public ze0.q<Boolean> mqttGetUrl(String str, MediaConnectionParam mediaConnectionParam, int i11) {
                return ze0.q.h0(Boolean.FALSE);
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean playerUseHs(String str) {
                return true;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean playerUseNs(String str) {
                return true;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public ze0.q renewUpnpPsk(String str) {
                return ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).k1();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public ze0.q<Boolean> resetConnection(String str, String str2, String str3) {
                return ze0.q.h0(Boolean.FALSE);
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean speakerMIC(String str) {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean speakerUseAec(String str) {
                return true;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean speakerUseHs(String str) {
                return true;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean speakerUseNs(String str) {
                return true;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void storeBitStreamType(String str, final EnumBitStreamType enumBitStreamType) {
                z70.o.F(str, new h80.b() { // from class: com.tplink.libbaseui.base.core.c
                    @Override // h80.b
                    public final void a(Object obj) {
                        AppContext.i.a.d(enumBitStreamType, (com.tplink.libtpmediaother.database.model.c) obj);
                    }
                });
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void storeFileMemory(final String str, final String str2, final String str3, final int i11) {
                final ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
                if (cameraDevice != null) {
                    z70.o.t(new h80.b() { // from class: com.tplink.libbaseui.base.core.e
                        @Override // h80.b
                        public final void a(Object obj) {
                            AppContext.i.a.e(str2, str3, str, cameraDevice, i11, (FileMemoryInfo) obj);
                        }
                    });
                }
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void storePreImageUrl(String str, final String str2) {
                z70.o.F(str, new h80.b() { // from class: com.tplink.libbaseui.base.core.d
                    @Override // h80.b
                    public final void a(Object obj) {
                        ((com.tplink.libtpmediaother.database.model.c) obj).y(str2);
                    }
                });
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public boolean supportEndTag(String str) {
                return false;
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void syncDeviceAccount(String str) {
                ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).syncDeviceAccount().G(jf0.a.c()).C();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void updateUpnpCommStatus(String str, String str2) {
                ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).e2(new UpnpCommStatus(Status.valueOf(str2), (System.currentTimeMillis() / 1000) + "")).R0(jf0.a.c()).E(new bb.d()).L0();
            }

            @Override // com.tplink.libmediaapi.init.apicallback.MediaCallBack
            public void storeAutoStream(String str, boolean z11) {
            }
        }
    }

    private class j extends g7.c {
        private j() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Arrays.asList(d.class, e.class, p.class, o.class);
        }

        @Override // g7.b
        public void run() {
            qb0.a.d("RestoreCachedDeviceListTask", "run AccountContext = " + u10.a.g());
            ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).T1(com.tplink.libbaseui.base.core.h.b(), AppContext.this.i());
        }

        /* synthetic */ j(AppContext appContext, a aVar) {
            this();
        }
    }

    public class k extends g7.c {
        public k() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            r10.d.y1(AppContext.this);
            r10.d.H0().p1(false);
        }
    }

    private class l extends g7.c {
        private l() {
        }

        @Override // g7.b
        public void run() {
            oe0.a.a(AppContext.this);
            m00.c.h().k(AppContext.this);
            a30.c.d().h(AppContext.this);
            com.tplink.libbaseui.base.utils.q.e(AppContext.this);
            g80.i.l(AppContext.this);
            com.tplink.libbaseui.base.core.l.m(AppContext.this);
            g80.k.a().c(AppContext.this, "");
            a80.d.J(AppContext.this);
        }

        /* synthetic */ l(AppContext appContext, a aVar) {
            this();
        }
    }

    private class m extends g7.c {
        private m() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(e.class);
        }

        @Override // g7.c
        public boolean h() {
            return true;
        }

        @Override // g7.b
        public void run() {
            s30.e.p().e(new g.b().f(u10.a.g()).c(AppContext.this).d(true).g("https://n-da.tplinkcloud.com").b(com.tplink.libbaseui.base.core.m.c()).e(com.tplink.libbaseui.base.core.m.d()).a());
            s30.e.p().d();
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
        }

        /* synthetic */ m(AppContext appContext, a aVar) {
            this();
        }
    }

    private class n extends g7.c {
        private n() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(e.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.c
        public boolean h() {
            return true;
        }

        @Override // g7.b
        public void run() {
            e70.e.t().c(new c.b().d(AppContext.this).h(u10.a.g()).e(true).c(com.tplink.libbaseui.base.core.m.i() ? AppType.KASA : AppType.TAPO).b(q10.a.x().booleanValue() ? AppEnvironment.BETA : AppEnvironment.DIST).g(Arrays.asList("splash", "webpage", "notification+webpage", HitTask.PushType.MODAL, HitTask.PushType.NOTIFICATION_MODAL)).f(new j70.h() { // from class: com.tplink.libbaseui.base.core.f
            }).a());
            com.tplink.libbaseui.base.utils.j.e();
        }

        /* synthetic */ n(AppContext appContext, a aVar) {
            this();
        }
    }

    private class o extends g7.c {
        private o() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            try {
                w10.d.g(AppContext.this);
            } catch (Exception unused) {
                qb0.a.e("TPSerializeUpgradeUtils e");
            }
        }

        /* synthetic */ o(AppContext appContext, a aVar) {
            this();
        }
    }

    private class p extends g7.c {
        private p() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            try {
                yb0.a.e(AppContext.this);
            } catch (Exception unused) {
                qb0.a.e("TPSerializeUtils e");
            }
        }

        /* synthetic */ p(AppContext appContext, a aVar) {
            this();
        }
    }

    private class q extends g7.c {
        private q() {
        }

        @Override // g7.b
        public void run() {
            a30.f.g(AppContext.this);
            f.b bVarD = a30.f.d();
            a30.a.c(bVarD.c(), bVarD.d());
        }

        /* synthetic */ q(AppContext appContext, a aVar) {
            this();
        }
    }

    static {
        h();
        if0.a.B(new b());
    }

    private String e() {
        return com.tplink.libbaseui.base.core.m.i() ? "Kasa_Android" : "Tapo";
    }

    private void f() {
        Trace.beginSection("AppContext#onCreate.init");
        a aVar = null;
        this.f64086b.a(new l(this, aVar)).a(new f(this, aVar)).a(new k()).a(new p(this, aVar)).a(new o(this, aVar)).a(new q(this, aVar)).a(new d()).a(new e()).a(new m(this, aVar)).a(new n(this, aVar)).a(new c(this, aVar)).a(new g(this, aVar)).a(new j(this, aVar)).a(new h(this, aVar)).a(new i(this, aVar));
        Trace.endSection();
    }

    private void g() {
        boolean zK = com.tplink.libbaseui.base.core.m.k();
        boolean zF = com.tplink.libbaseui.base.core.m.f();
        qb0.a.l(this, e(), zF, zF, zK, true, new a());
    }

    private static void h() {
        System.setProperty("rx2.purge-enabled", "true");
        System.setProperty("rx2.purge-period-seconds", "6000");
    }

    public boolean i() {
        return wb0.b.i(this) && wb0.b.h(this);
    }

    @Override // android.app.Application
    public void onCreate() {
        Trace.beginSection("AppContext#onCreate");
        super.onCreate();
        f64084c = this;
        this.f64085a = System.currentTimeMillis();
        g();
        xc0.c.q();
        this.f64086b = g7.f.h();
        g7.f.e(this);
        f();
        com.tplink.libbaseui.base.core.j.b(this).d();
        Trace.endSection();
    }

    @Override // android.app.Application
    public void onTerminate() {
        com.tplink.libbaseui.base.core.l.o();
        com.tplink.libbaseui.base.core.l.q(this);
        FragmentStateReceiver.o();
        q.a.d().c();
        com.tplink.libbaseui.base.core.j.b(this).e();
        super.onTerminate();
    }

    class a implements v6.d {
        a() {
        }

        @Override // v6.d
        public boolean b(int i11, @Nullable String str) {
            return true;
        }

        @Override // v6.d
        public void a(int i11, @Nullable String str, @NonNull String str2) {
        }
    }
}
