package ab0;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.response.DoPlayResponse;
import com.tplink.libtpcommonstream.stream.control.response.GetDownloadResponse;
import com.tplink.libtpcommonstream.stream.control.response.GetPlaybackResponse;
import com.tplink.libtpcommonstream.stream.control.response.Response;
import com.tplink.libtpmediastatistics.StatisticsManager;
import com.tplink.libtpmediastatistics.StatisticsStreamType;
import com.tplink.libtpmediastatistics.StopReason;
import com.tplink.libtpmediastatistics.stat.BasicConnInfo;
import com.tplink.libtpmediastatistics.stat.CameraConnInfo;
import com.tplink.libtpmediastatistics.stat.ConnInfoCollect;
import com.tplink.libtpmediastatistics.stat.StatInstance;
import com.tplink.libtpmediastatistics.stat.StatStreamType;
import com.tplink.libtpmediastatistics.vo.ConnectionInfoVO;
import com.tplink.libtpmediastatistics.vo.OnceConnectionVO;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import com.tplink.libtpstreampreconnect.bean.NatStatistics;
import com.tplink.libtpstreampreconnect.bean.Status;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import gc0.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import jb0.d;
import mb0.b;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import z60.b;

/* JADX INFO: compiled from: StreamManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class x implements t70.e, u70.d, uc0.e, vc0.g, ib0.b, jb0.e, y60.b, z60.d, fc0.b, gc0.d, lb0.b, mb0.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile x f297q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f298a = "StreamManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ib0.c f299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y60.c f300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final fc0.c f301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lb0.c f302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, u70.c> f303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, vc0.f> f304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, jb0.a> f305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, z60.c> f306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<String, gc0.c> f307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, mb0.c> f308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, m50.u> f309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f310m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f311n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ExecutorService f312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f313p;

    /* JADX INFO: compiled from: StreamManager.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f314a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("StreamMgr-" + this.f314a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: StreamManager.java */
    class b implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ jb0.b f316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ib0.a f317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f318c;

        b(final jb0.b val$deviceIdMD5, final ib0.a val$connection, final String val$callback) {
            this.f316a = val$deviceIdMD5;
            this.f317b = val$connection;
            this.f318c = val$callback;
        }

        @Override // jb0.d.a
        public void a(int errorCode) {
            if (errorCode == -52411) {
                this.f316a.onDoubleTalkCreateFailure(this.f317b.getDeviceIdMD5(), 1);
                x.this.f299b.n(this.f317b.getDeviceIdMD5());
                NatStatistics natStatistics = new NatStatistics();
                natStatistics.setPenetrationTime(0L);
                natStatistics.setFailureReason(-1);
                this.f317b.getStatistics().add(natStatistics);
            } else {
                this.f316a.onDoubleTalkCreateFailure(this.f317b.getDeviceIdMD5(), 2);
                x.this.f299b.n(this.f317b.getDeviceIdMD5());
                NatStatistics natStatistics2 = new NatStatistics();
                natStatistics2.setPenetrationTime(0L);
                natStatistics2.setFailureReason(-1);
                this.f317b.getStatistics().add(natStatistics2);
            }
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f318c, StatStreamType.TALK);
            if (basicConnInfo != null) {
                basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                basicConnInfo.setStopReason("fail:" + errorCode);
            }
        }

        @Override // jb0.d.a
        public void b() {
            this.f316a.onDoubleTalkCreateSuccess(this.f317b.getDeviceIdMD5());
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f318c, StatStreamType.TALK);
            if (basicConnInfo != null) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(this.f317b.getConnectionType())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX INFO: compiled from: StreamManager.java */
    class c implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ jb0.b f320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ib0.a f321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f322c;

        c(final jb0.b val$deviceIdMD5, final ib0.a val$connection, final String val$callback) {
            this.f320a = val$deviceIdMD5;
            this.f321b = val$connection;
            this.f322c = val$callback;
        }

        @Override // jb0.d.a
        public void a(int errorCode) {
            if (errorCode == -52411) {
                this.f320a.onDoubleTalkCreateFailure(this.f321b.getDeviceIdMD5(), 1);
                x.this.f299b.n(this.f321b.getDeviceIdMD5());
                NatStatistics natStatistics = new NatStatistics();
                natStatistics.setPenetrationTime(0L);
                natStatistics.setFailureReason(-1);
                this.f321b.getStatistics().add(natStatistics);
            } else {
                this.f320a.onDoubleTalkCreateFailure(this.f321b.getDeviceIdMD5(), 2);
                x.this.f299b.n(this.f321b.getDeviceIdMD5());
                NatStatistics natStatistics2 = new NatStatistics();
                natStatistics2.setPenetrationTime(0L);
                natStatistics2.setFailureReason(-1);
                this.f321b.getStatistics().add(natStatistics2);
            }
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f322c, StatStreamType.TALK);
            if (basicConnInfo != null) {
                basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                basicConnInfo.setStopReason("fail:" + errorCode);
            }
        }

        @Override // jb0.d.a
        public void b() {
            this.f320a.onDoubleTalkCreateSuccess(this.f321b.getDeviceIdMD5());
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f322c, StatStreamType.TALK);
            if (basicConnInfo != null) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(this.f321b.getConnectionType())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX INFO: compiled from: StreamManager.java */
    class d implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ mb0.a f324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lb0.a f325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ mb0.b f326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f327d;

        d(final mb0.a val$deviceIdMD5, final lb0.a val$streamConnection, final mb0.b val$connection, final String val$callback) {
            this.f324a = val$deviceIdMD5;
            this.f325b = val$streamConnection;
            this.f326c = val$connection;
            this.f327d = val$callback;
        }

        @Override // mb0.b.a
        public void a(int errorCode) {
            if (errorCode == -52411) {
                this.f324a.b(this.f325b.getDeviceIdMD5(), 1);
            } else if (errorCode == -52409) {
                this.f324a.b(this.f325b.getDeviceIdMD5(), 2);
            } else if (errorCode == -52423) {
                this.f324a.b(this.f325b.getDeviceIdMD5(), 4);
            } else {
                this.f324a.b(this.f325b.getDeviceIdMD5(), 3);
            }
            this.f326c.y();
            x.this.f302e.l(this.f325b.getDeviceIdMD5());
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f327d, StatStreamType.UPLOAD_AUDIO);
            if (basicConnInfo != null) {
                basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                basicConnInfo.setStopReason("fail:" + errorCode);
            }
        }

        @Override // mb0.b.a
        public void b(int processedLen) {
            this.f324a.f(this.f325b.getDeviceIdMD5(), processedLen);
        }

        @Override // mb0.b.a
        public void c(String audioFileId, String audioFileIndex) {
            this.f324a.a(this.f325b.getDeviceIdMD5(), audioFileId, audioFileIndex);
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f327d, StatStreamType.UPLOAD_AUDIO);
            if (basicConnInfo != null) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(this.f325b.getConnectionType())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX INFO: compiled from: StreamManager.java */
    class e implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z60.b f330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z60.a f331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z60.c f332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y60.a f333e;

        e(final String val$connection, final z60.b val$info, final z60.a val$callback, final z60.c val$streamConnection, final y60.a val$deviceIdMD5) {
            this.f329a = val$connection;
            this.f330b = val$info;
            this.f331c = val$callback;
            this.f332d = val$streamConnection;
            this.f333e = val$deviceIdMD5;
        }

        @Override // z60.b.a
        public void a(int errorCode) {
            x.this.f306i.remove(this.f329a);
            this.f330b.z();
            x.this.f300c.o(this.f329a);
            this.f331c.b(this.f329a, this.f332d.g(), this.f332d.f(), new Exception("error " + errorCode));
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f329a, StatStreamType.DOWNLOAD_IMAGE);
            if (basicConnInfo != null) {
                basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                basicConnInfo.setStopReason("fail:" + errorCode);
            }
        }

        @Override // z60.b.a
        public void b() {
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f329a, StatStreamType.DOWNLOAD_IMAGE);
            if (basicConnInfo != null) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(this.f333e.getConnectionType())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX INFO: compiled from: StreamManager.java */
    class f implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ gc0.b f336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ gc0.a f337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ gc0.c f338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ fc0.a f339e;

        f(final String val$connection, final gc0.b val$info, final gc0.a val$callback, final gc0.c val$streamConnection, final fc0.a val$deviceIdMD5) {
            this.f335a = val$connection;
            this.f336b = val$info;
            this.f337c = val$callback;
            this.f338d = val$streamConnection;
            this.f339e = val$deviceIdMD5;
        }

        @Override // gc0.b.a
        public void a(int errorCode) {
            x.this.f307j.remove(this.f335a);
            this.f336b.B();
            x.this.f301d.i(this.f335a);
            this.f337c.b(this.f335a, this.f338d.d(), this.f338d.h(), this.f338d.e(), new MediaException(errorCode, "error " + errorCode));
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f335a, StatStreamType.DOWNLOAD_VIDEO);
            if (basicConnInfo != null) {
                basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                basicConnInfo.setStopReason("fail:" + errorCode);
            }
        }

        @Override // gc0.b.a
        public void b() {
            this.f337c.d(this.f335a, this.f338d.d(), this.f338d.h(), this.f338d.e());
            BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f335a, StatStreamType.DOWNLOAD_VIDEO);
            if (basicConnInfo != null) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(this.f339e.getConnectionType())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX INFO: compiled from: StreamManager.java */
    public interface g {
        long a(String deviceIdMD5);
    }

    private x() {
        t70.f.n().z(this);
        uc0.f.c().i(this);
        ib0.c cVarK = ib0.c.k();
        this.f299b = cVarK;
        cVarK.o(this);
        y60.c cVarL = y60.c.l();
        this.f300c = cVarL;
        cVarL.p(this);
        fc0.c cVarG = fc0.c.g();
        this.f301d = cVarG;
        cVarG.j(this);
        lb0.c cVarJ = lb0.c.j();
        this.f302e = cVarJ;
        cVarJ.m(this);
        this.f303f = new ConcurrentHashMap();
        this.f304g = new ConcurrentHashMap();
        this.f305h = new ConcurrentHashMap(1);
        this.f306i = new ConcurrentHashMap(1);
        this.f307j = new ConcurrentHashMap(1);
        this.f308k = new ConcurrentHashMap(1);
        this.f309l = new ConcurrentHashMap();
        this.f313p = new Handler(Looper.getMainLooper());
        this.f312o = Executors.newCachedThreadPool(new a());
    }

    private void A0(String deviceIdMD5, String tag, int clientId, int mediaType, long startTime, long endTime, int[] eventType, gc0.a callback) {
        gc0.c cVar = new gc0.c();
        cVar.k(clientId);
        cVar.o(mediaType);
        cVar.p(startTime);
        cVar.m(endTime);
        cVar.n(eventType);
        cVar.l(tag);
        cVar.q(callback);
        this.f307j.put(deviceIdMD5, cVar);
        this.f301d.f(deviceIdMD5);
        StatInstance statInstance = StatInstance.getInstance();
        StatStreamType statStreamType = StatStreamType.DOWNLOAD_VIDEO;
        BasicConnInfo basicConnInfo = statInstance.getBasicConnInfo(deviceIdMD5, statStreamType);
        if (basicConnInfo == null) {
            basicConnInfo = new BasicConnInfo();
            StatInstance.getInstance().insertBasicConnInfo(deviceIdMD5, statStreamType, basicConnInfo);
        }
        basicConnInfo.setType(5);
        basicConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
        if (StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamType) == null) {
            StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamType, new ConnInfoCollect());
        }
    }

    private void B0(fc0.a connection, gc0.c info, String deviceIdMD5) {
        gc0.a aVarI = info.i();
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        gc0.b bVar = new gc0.b(l50.a.f(info.c(), info.g(), info.h(), info.e(), info.f(), U0(deviceIdMD5).c()));
        bVar.q(deviceIdMD5);
        bVar.r(connection.getIp());
        bVar.s(connection.getPort());
        bVar.N(aVarI);
        bVar.I(this);
        bVar.F(U0(deviceIdMD5));
        bVar.J(this.f312o.submit(bVar));
        bVar.p(connection.getConnectionType());
        bVar.L(info.h());
        bVar.H(info.e());
        bVar.G(info.d());
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            bVar.u(k50.c.f(deviceId, strF, info.h(), info.e()));
        }
        bVar.M(new f(deviceIdMD5, bVar, aVarI, info, connection));
        info.r(bVar);
    }

    private void C0(uc0.d connection, vc0.f info, String deviceIdMD5) {
        vc0.d dVarH = info.h();
        m50.u uVarW0 = W0(deviceIdMD5);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        String strB = l50.a.b(info.b(), info.f(), info.e(), info.g(), info.d(), uVarW0.c());
        if (strB == null) {
            dVarH.b(deviceIdMD5, new Exception("start time invalid " + info.g()));
            return;
        }
        vc0.e eVar = new vc0.e(strB);
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            eVar.u(k50.c.g(deviceId, strF, info.g(), info.k() ? info.e() : null));
            if (info.k()) {
                eVar.M(info.e());
            }
        }
        eVar.L(dVarH);
        eVar.O(uVarW0);
        eVar.q(connection.getDeviceIdMD5());
        eVar.N(this);
        eVar.t(connection.getStreamType());
        eVar.r(connection.getIp());
        eVar.s(connection.getPort());
        eVar.R(connection.getUrl());
        eVar.p(connection.getConnectionType());
        eVar.P(this.f312o.submit(eVar));
        info.a(eVar);
        v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onVodConnectionSuccess()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void v1(String deviceIdMD5) {
        vc0.f fVar = this.f304g.get(deviceIdMD5);
        if (fVar != null) {
            v70.d.c(this.f298a, "设备： " + deviceIdMD5 + "VOD 重连！");
            g gVar = this.f311n;
            long jA = gVar != null ? gVar.a(deviceIdMD5) : 0L;
            if (jA <= 0) {
                jA = fVar.g() * 1000;
            }
            vc0.d dVarH = fVar.h();
            if (dVarH != null) {
                dVarH.h(deviceIdMD5);
            }
            if (jA <= 0) {
                uc0.f.c().a(deviceIdMD5);
                return;
            }
            long j11 = jA / 1000;
            fVar.s(j11);
            uc0.f.c().b(deviceIdMD5, j11, 0L, fVar.e(), fVar.k());
        }
    }

    public static x P0() {
        if (f297q == null) {
            synchronized (x.class) {
                if (f297q == null) {
                    f297q = new x();
                }
            }
        }
        return f297q;
    }

    private BitStreamType Q0(String deviceIdMD5, int connectionType, BitStreamType config) {
        return n40.a.c(deviceIdMD5) ? connectionType == 0 ? BitStreamType.MINOR_VGA : BitStreamType.MAIN_HD : config;
    }

    private void Q1(String deviceIdMD5, byte[] data) {
        jb0.a aVar = this.f305h.get(deviceIdMD5);
        if (aVar != null) {
            jb0.d dVarB = aVar.b();
            jb0.b bVarA = aVar.a();
            if (dVarB == null && bVarA != null) {
                bVarA.onDoubleTalkSendDataFailure(deviceIdMD5, -1, new Exception("null == connection"));
            } else if (dVarB != null) {
                dVarB.D(data);
            }
        }
    }

    private void R1(String deviceIdMD5, byte[] data) {
        mb0.c cVar = this.f308k.get(deviceIdMD5);
        if (cVar != null) {
            mb0.b bVarB = cVar.b();
            mb0.a aVarA = cVar.a();
            if (bVarB == null && aVarA != null) {
                aVarA.e(deviceIdMD5, -1, new Exception("null == connection"));
            } else if (bVarB != null) {
                bVarB.C(data);
            }
        }
    }

    private m50.u S0(String type, String deviceIdMd5) {
        String strT0 = T0(type, deviceIdMd5);
        m50.u uVar = this.f309l.get(strT0);
        if (uVar != null) {
            return uVar;
        }
        m50.u uVar2 = new m50.u();
        this.f309l.put(strT0, uVar2);
        return uVar2;
    }

    private String T0(String type, String deviceIdMd5) {
        return type + "_" + deviceIdMd5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(final u70.a streamCallBack, final String deviceIdMD5, final BitStreamType resolution, Response response) throws Exception {
        if (response.getErrorCode() == 0) {
            streamCallBack.e(deviceIdMD5, resolution, true, response.getErrorCode());
        } else if (response.getErrorCode() != -52405) {
            streamCallBack.e(deviceIdMD5, resolution, false, response.getErrorCode());
        } else {
            C1(deviceIdMD5);
            streamCallBack.b(deviceIdMD5, new MediaException(-52405, "need too try use vga"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(final z60.b streamConnection, final String startTime, final int mediaType, final String deviceIdMD5, final z60.a callback, GetDownloadResponse response) throws Exception {
        if (response.getErrorCode() == 0 && !TextUtils.isEmpty(response.getSessionId())) {
            streamConnection.I(response.getSessionId());
            streamConnection.C(startTime);
            streamConnection.F(mediaType);
            return;
        }
        this.f306i.remove(deviceIdMD5);
        streamConnection.z();
        this.f300c.o(deviceIdMD5);
        callback.b(deviceIdMD5, startTime, mediaType, new Exception("error " + response.getErrorCode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1(final String deviceIdMD5, final z60.b streamConnection, final z60.a callback, final z60.c info, Throwable throwable) throws Exception {
        this.f306i.remove(deviceIdMD5);
        streamConnection.z();
        this.f300c.o(deviceIdMD5);
        callback.b(deviceIdMD5, info.g(), info.f(), new Exception(throwable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(final gc0.b streamConnection, final long startTime, final long endTime, final String tag, final gc0.c info, final String deviceIdMD5, final gc0.a callback, GetDownloadResponse response) throws Exception {
        streamConnection.E();
        if (response.getErrorCode() == 0 && !TextUtils.isEmpty(response.getSessionId())) {
            streamConnection.K(response.getSessionId());
            streamConnection.L(startTime);
            streamConnection.H(endTime);
            streamConnection.G(tag);
            info.i().d(deviceIdMD5, tag, startTime, endTime);
            return;
        }
        this.f307j.remove(deviceIdMD5);
        streamConnection.B();
        this.f301d.i(deviceIdMD5);
        callback.b(deviceIdMD5, tag, startTime, endTime, new MediaException(response.getErrorCode(), "error " + response.getErrorCode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(final String deviceIdMD5, final gc0.b streamConnection, final gc0.a callback, final String tag, final gc0.c info, Throwable throwable) throws Exception {
        this.f307j.remove(deviceIdMD5);
        streamConnection.B();
        this.f301d.i(deviceIdMD5);
        callback.b(deviceIdMD5, tag, info.h(), info.e(), new Exception(throwable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f1(final vc0.f info, final int[] eventType, final vc0.e connection, final vc0.d streamCallBack, final String deviceIdMD5, GetPlaybackResponse doPlayResponse) throws Exception {
        info.p(eventType);
        connection.K();
        streamCallBack.g(deviceIdMD5, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1(final List liveStreamConnections, final u70.c info, final String deviceIdMD5) throws Exception {
        if (liveStreamConnections == null || liveStreamConnections.size() == 0) {
            if (this.f313p != null) {
                if (info.i() != null) {
                    Iterator<u70.a> it = info.i().iterator();
                    while (it.hasNext()) {
                        it.next().g(deviceIdMD5);
                    }
                }
                this.f313p.postDelayed(new Runnable() { // from class: ab0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.k1(deviceIdMD5);
                    }
                }, 2500L);
                return;
            }
            if (info.i() != null) {
                Iterator<u70.a> it2 = info.i().iterator();
                while (it2.hasNext()) {
                    it2.next().b(deviceIdMD5, new Exception("Create Live Stream Connection Failed"));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i1(final String deviceIdMD5) {
        n40.a.a(deviceIdMD5, new w70.a() { // from class: ab0.i
            @Override // w70.a
            public final void a(Object obj) {
                x.l1(deviceIdMD5, (BitStreamType) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j1(final String deviceIdMD5, BitStreamType resolutionType) {
        t70.f.n().k(deviceIdMD5, resolutionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k1(final String deviceIdMD5) {
        n40.a.a(deviceIdMD5, new w70.a() { // from class: ab0.o
            @Override // w70.a
            public final void a(Object obj) {
                x.j1(deviceIdMD5, (BitStreamType) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l1(final String deviceIdMD5, BitStreamType resolutionType) {
        t70.f.n().k(deviceIdMD5, resolutionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(final String deviceIdMD5, final vc0.f info, Boolean reset) throws Exception {
        if (reset != null && reset.booleanValue()) {
            v1(deviceIdMD5);
            return;
        }
        vc0.d dVarH = info.h();
        if (dVarH != null) {
            dVarH.b(deviceIdMD5, new Exception("vod stream create failed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n1(final vc0.f info, final String deviceIdMD5, Throwable throwable) throws Exception {
        vc0.d dVarH = info.h();
        if (dVarH != null) {
            dVarH.b(deviceIdMD5, new Exception(throwable));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o1(final vc0.e connection, final vc0.d streamCallBack, final String deviceIdMD5, DoPlayResponse doPlayResponse) throws Exception {
        connection.K();
        streamCallBack.f(deviceIdMD5, true);
    }

    private void p0(String deviceIdMD5) {
        jb0.b bVarA;
        jb0.a aVar = this.f305h.get(deviceIdMD5);
        if (aVar == null || (bVarA = aVar.a()) == null) {
            return;
        }
        bVarA.onDoubleTalkClose(deviceIdMD5);
    }

    private void q0(String deviceIdMD5, jb0.b callback, String talkMode) {
        jb0.a aVar = new jb0.a();
        aVar.c(callback);
        this.f305h.put(deviceIdMD5, aVar);
        this.f299b.j(deviceIdMD5, talkMode);
        StatInstance statInstance = StatInstance.getInstance();
        StatStreamType statStreamType = StatStreamType.TALK;
        BasicConnInfo basicConnInfo = statInstance.getBasicConnInfo(deviceIdMD5, statStreamType);
        if (basicConnInfo == null) {
            basicConnInfo = new BasicConnInfo();
            StatInstance.getInstance().insertBasicConnInfo(deviceIdMD5, statStreamType, basicConnInfo);
        }
        basicConnInfo.setType(2);
        basicConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
        if (StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamType) == null) {
            StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamType, new ConnInfoCollect());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q1(final vc0.e connection, final String scale, final vc0.d streamCallBack, final String deviceIdMD5, DoPlayResponse doPlayResponse) throws Exception {
        connection.K();
        String[] strArrSplit = scale.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        float f11 = 1.0f;
        if (strArrSplit.length == 2) {
            try {
                f11 = Float.parseFloat(strArrSplit[0]) / Float.parseFloat(strArrSplit[1]);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        streamCallBack.c(deviceIdMD5, true, f11);
    }

    private void r0(ib0.a connection, jb0.a info, String deviceIdMD5) {
        jb0.b bVarA = info.a();
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        jb0.d dVar = new jb0.d(l50.a.e(deviceIdMD5, connection.getTalkMode(), deviceId, strF, R0(deviceIdMD5).c()));
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            dVar.u(k50.c.b(deviceId, strF, connection.getTalkMode()));
        }
        dVar.q(deviceIdMD5);
        dVar.r(connection.getIp());
        dVar.s(connection.getPort());
        dVar.F(bVarA);
        dVar.G(this);
        dVar.J(R0(deviceIdMD5));
        dVar.H(this.f312o.submit(dVar));
        dVar.p(connection.getConnectionType());
        dVar.K(connection.getTalkMode());
        dVar.E(new b(bVarA, connection, deviceIdMD5));
        info.d(dVar);
    }

    private void s0(String deviceIdMD5, int clientId, int mediaType, String startTime, z60.a callback) {
        z60.c cVar = new z60.c();
        cVar.h(clientId);
        cVar.k(mediaType);
        cVar.l(startTime);
        cVar.i(callback);
        this.f306i.put(deviceIdMD5, cVar);
        this.f300c.k(deviceIdMD5);
        StatInstance statInstance = StatInstance.getInstance();
        StatStreamType statStreamType = StatStreamType.DOWNLOAD_IMAGE;
        BasicConnInfo basicConnInfo = statInstance.getBasicConnInfo(deviceIdMD5, statStreamType);
        if (basicConnInfo == null) {
            basicConnInfo = new BasicConnInfo();
            StatInstance.getInstance().insertBasicConnInfo(deviceIdMD5, statStreamType, basicConnInfo);
        }
        basicConnInfo.setType(3);
        basicConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
        if (StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamType) == null) {
            StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamType, new ConnInfoCollect());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(final String deviceIdMD5, final vc0.f info, Boolean reset) throws Exception {
        if (reset != null && reset.booleanValue()) {
            v1(deviceIdMD5);
            return;
        }
        vc0.d dVarH = info.h();
        if (dVarH != null) {
            dVarH.b(deviceIdMD5, new Exception("vod stream create failed"));
        }
    }

    private void t0(y60.a connection, z60.c info, String deviceIdMD5) {
        z60.a aVarD = info.d();
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        z60.b bVar = new z60.b(l50.a.a(info.c(), info.f(), info.g(), O0(deviceIdMD5).c()));
        bVar.q(deviceIdMD5);
        bVar.r(connection.getIp());
        bVar.s(connection.getPort());
        bVar.E(aVarD);
        bVar.G(this);
        bVar.B(O0(deviceIdMD5));
        bVar.H(this.f312o.submit(bVar));
        bVar.p(connection.getConnectionType());
        bVar.C(info.g());
        bVar.F(info.f());
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            bVar.u(k50.c.c(deviceId, strF));
        }
        bVar.D(new e(deviceIdMD5, bVar, aVarD, info, connection));
        info.j(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t1(final vc0.f info, final String deviceIdMD5, Throwable throwable) throws Exception {
        vc0.d dVarH = info.h();
        if (dVarH != null) {
            dVarH.b(deviceIdMD5, new Exception(throwable));
        }
    }

    private void u0(t70.d connection, u70.c info, String deviceIdMD5) {
        List<u70.a> listI = info.i();
        if (listI != null) {
            TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
            boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
            String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
            BitStreamType bitStreamTypeQ0 = Q0(deviceIdMD5, connection.getConnectionType(), connection.getBitStreamType());
            u70.b bVar = new u70.b(l50.a.d(deviceIdMD5, bitStreamTypeQ0, null, deviceId, R0(deviceIdMD5).c()), l50.a.d(deviceIdMD5, BitStreamType.MINOR_VGA, null, deviceId, R0(deviceIdMD5).c()), bitStreamTypeQ0);
            bVar.K(listI);
            bVar.q(connection.getDeviceIdMD5());
            bVar.L(this);
            bVar.t(connection.getStreamType());
            bVar.r(connection.getIp());
            bVar.s(connection.getPort());
            bVar.p(connection.getConnectionType());
            if (z11 && !TextUtils.isEmpty(deviceId)) {
                bVar.u(k50.c.d(deviceId, bitStreamTypeQ0));
            }
            bVar.M(R0(deviceIdMD5));
            bVar.N(this.f312o.submit(bVar));
            info.a(bVar);
        }
    }

    private void v0(ib0.a connection, jb0.a info, String deviceIdMD5) {
        jb0.b bVarA = info.a();
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        jb0.h hVar = new jb0.h(l50.a.e(deviceIdMD5, connection.getTalkMode(), deviceId, strF, R0(deviceIdMD5).c()));
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            hVar.u(k50.c.b(deviceId, strF, connection.getTalkMode()));
        }
        hVar.q(deviceIdMD5);
        hVar.r(connection.getIp());
        hVar.s(connection.getPort());
        hVar.F(bVarA);
        hVar.G(this);
        hVar.J(R0(deviceIdMD5));
        hVar.H(this.f312o.submit(hVar));
        hVar.p(connection.getConnectionType());
        hVar.K(connection.getTalkMode());
        hVar.E(new c(bVarA, connection, deviceIdMD5));
        info.d(hVar);
    }

    private void w0(t70.d connection, u70.c info, String deviceIdMD5) {
        List<u70.a> listI = info.i();
        if (listI != null) {
            TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
            boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
            String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
            BitStreamType bitStreamTypeQ0 = Q0(deviceIdMD5, connection.getConnectionType(), connection.getBitStreamType());
            u70.g gVar = new u70.g(l50.a.c(deviceIdMD5, bitStreamTypeQ0, null, R0(deviceIdMD5).c()), l50.a.c(deviceIdMD5, BitStreamType.MINOR_VGA, null, R0(deviceIdMD5).c()), bitStreamTypeQ0);
            gVar.K(listI);
            gVar.q(connection.getDeviceIdMD5());
            gVar.L(this);
            gVar.t(connection.getStreamType());
            gVar.r(connection.getIp());
            gVar.s(connection.getPort());
            gVar.p(connection.getConnectionType());
            if (z11 && !TextUtils.isEmpty(deviceId)) {
                gVar.u(k50.c.d(deviceId, bitStreamTypeQ0));
            }
            gVar.M(R0(deviceIdMD5));
            gVar.N(this.f312o.submit(gVar));
            info.a(gVar);
        }
    }

    private void x0(uc0.d connection, vc0.f info, String deviceIdMD5) {
        vc0.d dVarH = info.h();
        m50.u uVarW0 = W0(deviceIdMD5);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        String strB = l50.a.b(info.b(), info.f(), info.e(), info.g(), info.d(), uVarW0.c());
        if (strB == null) {
            dVarH.b(deviceIdMD5, new Exception("start time invalid " + info.g()));
            return;
        }
        vc0.c cVar = new vc0.c(strB);
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            cVar.u(k50.c.g(deviceId, strF, info.g(), info.k() ? info.e() : null));
            if (info.k()) {
                cVar.M(info.e());
            }
        }
        cVar.L(dVarH);
        cVar.O(uVarW0);
        cVar.N(this);
        cVar.q(connection.getDeviceIdMD5());
        cVar.t(connection.getStreamType());
        cVar.r(connection.getIp());
        cVar.s(connection.getPort());
        cVar.R(connection.getUrl());
        cVar.p(connection.getConnectionType());
        cVar.P(this.f312o.submit(cVar));
        info.a(cVar);
        v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onVodConnectionSuccess()");
    }

    private void x1(String clientType) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, m50.u> entry : this.f309l.entrySet()) {
            if (entry.getKey() != null && entry.getKey().contains(clientType)) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f309l.remove((String) it.next());
        }
    }

    private void y0(String deviceIdMD5, String name, String type, String audioID, mb0.a callback) {
        mb0.c cVar = new mb0.c();
        cVar.c(callback);
        this.f308k.put(deviceIdMD5, cVar);
        this.f302e.i(deviceIdMD5, name, type, audioID);
        StatInstance statInstance = StatInstance.getInstance();
        StatStreamType statStreamType = StatStreamType.UPLOAD_AUDIO;
        BasicConnInfo basicConnInfo = statInstance.getBasicConnInfo(deviceIdMD5, statStreamType);
        if (basicConnInfo == null) {
            basicConnInfo = new BasicConnInfo();
            StatInstance.getInstance().insertBasicConnInfo(deviceIdMD5, statStreamType, basicConnInfo);
        }
        basicConnInfo.setType(4);
        basicConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
        if (StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamType) == null) {
            StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamType, new ConnInfoCollect());
        }
    }

    private void z0(lb0.a connection, mb0.c info, String deviceIdMD5) {
        mb0.a aVarA = info.a();
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean z11 = tPMediaDeviceE != null && tPMediaDeviceE.isSubDevice();
        String deviceId = tPMediaDeviceE != null ? tPMediaDeviceE.getDeviceId() : null;
        String strF = z11 ? m40.c.f() : null;
        mb0.b bVar = new mb0.b(l50.a.g(connection.getName(), connection.getType(), connection.getAudioID(), R0(deviceIdMD5).c()));
        if (z11 && !TextUtils.isEmpty(deviceId)) {
            bVar.u(k50.c.e(deviceId, strF, connection.getType(), connection.getName(), connection.getAudioID()));
        }
        bVar.q(deviceIdMD5);
        bVar.r(connection.getIp());
        bVar.s(connection.getPort());
        bVar.I(aVarA);
        bVar.E(this);
        bVar.G(R0(deviceIdMD5));
        bVar.F(this.f312o.submit(bVar));
        bVar.p(connection.getConnectionType());
        bVar.H(new d(aVarA, connection, bVar, deviceIdMD5));
        info.d(bVar);
    }

    @Override // fc0.b
    public void A(fc0.a connection) {
        String deviceIdMD5;
        gc0.c cVar;
        ConnInfoCollect connInfoCollect;
        if (connection == null || (cVar = this.f307j.get((deviceIdMD5 = connection.getDeviceIdMD5()))) == null) {
            return;
        }
        gc0.a aVarI = cVar.i();
        gc0.b bVarJ = cVar.j();
        if (bVarJ != null) {
            bVarJ.B();
        }
        cVar.b();
        if (aVarI == null) {
            this.f301d.i(deviceIdMD5);
            return;
        }
        B0(connection, cVar, deviceIdMD5);
        aa0.b p2pStatistics = connection.getP2pStatistics();
        com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
        if (connection.getConnectionType() == 16 && p2pStatistics != null) {
            ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.DOWNLOAD_VIDEO);
            if (connInfoCollect2 != null) {
                CameraConnInfo cameraConnInfo = new CameraConnInfo();
                cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                cameraConnInfo.setSucTime(Long.valueOf(p2pStatistics.e()));
                connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                return;
            }
            return;
        }
        if (connection.getConnectionType() != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.DOWNLOAD_VIDEO)) == null) {
            return;
        }
        CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
        cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
        cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
        cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
        cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
        cameraConnInfo2.setSucTime(Long.valueOf(relayStatistics.g()));
        connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
    }

    public void A1() {
        Iterator<Map.Entry<String, z60.c>> it = this.f306i.entrySet().iterator();
        while (it.hasNext()) {
            z60.c value = it.next().getValue();
            z60.b bVarE = value.e();
            if (bVarE != null) {
                bVarE.z();
            }
            value.b();
            value.i(null);
            value.j(null);
        }
        this.f300c.n();
        this.f306i.clear();
    }

    @Override // lb0.b
    public void B(lb0.a connection) {
        ConnInfoCollect connInfoCollect;
        String deviceIdMD5 = connection.getDeviceIdMD5();
        aa0.b p2pStatistics = connection.getP2pStatistics();
        com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
        if (connection.getConnectionType() == 16 && p2pStatistics != null) {
            ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.UPLOAD_AUDIO);
            if (connInfoCollect2 != null) {
                CameraConnInfo cameraConnInfo = new CameraConnInfo();
                cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                cameraConnInfo.setFailTime(Long.valueOf(p2pStatistics.b()));
                cameraConnInfo.setFailReason(p2pStatistics.a());
                connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                return;
            }
            return;
        }
        if (connection.getConnectionType() != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.UPLOAD_AUDIO)) == null) {
            return;
        }
        CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
        cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
        cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
        cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
        cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
        cameraConnInfo2.setFailTime(Long.valueOf(relayStatistics.b()));
        cameraConnInfo2.setFailReason(relayStatistics.a());
        connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
    }

    public void B1(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        z60.c cVarRemove = this.f306i.remove(deviceIdMD5);
        if (cVarRemove != null) {
            z60.b bVarE = cVarRemove.e();
            if (bVarE != null) {
                bVarE.z();
            }
            cVarRemove.b();
            cVarRemove.j(null);
        }
        this.f300c.o(deviceIdMD5);
        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.DOWNLOAD_IMAGE);
        if (basicConnInfo != null) {
            basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
            basicConnInfo.setStopReason(AbstractAuthentication.cancel);
        }
    }

    @Override // ib0.b
    public void C(List<ib0.a> connections) {
        jb0.b bVarA;
        ib0.a aVar = connections.get(0);
        jb0.a aVar2 = this.f305h.get(aVar.getDeviceIdMD5());
        if (aVar2 == null || (bVarA = aVar2.a()) == null) {
            return;
        }
        bVarA.onDoubleTalkCreateFailure(aVar.getDeviceIdMD5(), aVar.b());
    }

    public synchronized void C1(String deviceIdMD5) {
        u70.c cVarRemove = this.f303f.remove(deviceIdMD5);
        if (cVarRemove != null) {
            List<u70.b> listH = cVarRemove.h();
            synchronized (this.f303f) {
                if (listH != null) {
                    if (!listH.isEmpty()) {
                        for (u70.b bVar : listH) {
                            if (bVar != null) {
                                bVar.H();
                            }
                            if (!deviceIdMD5.equals(this.f310m)) {
                                p0(deviceIdMD5);
                            }
                        }
                        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.PREVIEW);
                        if (basicConnInfo != null) {
                            basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                            basicConnInfo.setStopReason(AbstractAuthentication.cancel);
                        }
                    }
                }
            }
            cVarRemove.d();
            cVarRemove.k();
            cVarRemove.e();
        }
        t70.f.n().i(deviceIdMD5);
    }

    public void D0() {
        v70.d.c(this.f298a, "destroy");
        E1();
        N1();
        y1();
        i0();
        G1();
        m0();
        A1();
        k0();
        I1();
        o0();
        f297q = null;
        Handler handler = this.f313p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f313p = null;
        }
    }

    public void D1(String deviceIdMD5) {
        m50.u uVarRemove = this.f309l.remove(T0(ClientType.LIVE, deviceIdMD5));
        if (uVarRemove != null) {
            uVarRemove.Q();
        }
    }

    public void E0(String deviceIdMD5, jb0.b callback, String talkMode) {
        jb0.a aVar = this.f305h.get(deviceIdMD5);
        if (aVar == null) {
            q0(deviceIdMD5, callback, talkMode);
        } else if (aVar.b() == null) {
            aVar.c(null);
            this.f305h.remove(deviceIdMD5);
            q0(deviceIdMD5, callback, talkMode);
        }
    }

    public synchronized void E1() {
        v70.d.c(this.f298a, "整个APP的Live Stream被销毁");
        for (Map.Entry<String, u70.c> entry : this.f303f.entrySet()) {
            List<u70.b> listH = entry.getValue().h();
            if (listH != null) {
                for (u70.b bVar : listH) {
                    if (bVar != null) {
                        bVar.H();
                    }
                    p0(entry.getKey());
                }
                listH.clear();
                t70.f.n().i(entry.getKey());
            }
            entry.getValue().d();
            entry.getValue().k();
        }
        this.f303f.clear();
    }

    public boolean F0(String deviceIdMD5) {
        mb0.b bVarB;
        mb0.c cVar = this.f308k.get(deviceIdMD5);
        if (cVar == null || (bVarB = cVar.b()) == null) {
            return false;
        }
        bVarB.D();
        return true;
    }

    public synchronized void F1(String deviceIdMD5) {
        if (!TextUtils.isEmpty(deviceIdMD5)) {
            C1(deviceIdMD5);
            L1(deviceIdMD5);
            z1(deviceIdMD5);
            j0(deviceIdMD5);
            B1(deviceIdMD5);
            l0(deviceIdMD5);
            H1(deviceIdMD5);
            n0(deviceIdMD5);
            v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " vod、Live talk 流被销毁！");
        }
    }

    public void G0(final String deviceIdMD5, int clientId, final int mediaType, final String startTime, final z60.a callback) {
        final z60.c cVar = this.f306i.get(deviceIdMD5);
        if (cVar == null) {
            s0(deviceIdMD5, clientId, mediaType, startTime, callback);
            return;
        }
        cVar.l(startTime);
        cVar.k(mediaType);
        cVar.h(clientId);
        m50.u uVarO0 = O0(deviceIdMD5);
        final z60.b bVarE = cVar.e();
        if (bVarE != null && uVarO0 != null) {
            cVar.a(deviceIdMD5, bVarE.e(), uVarO0.R(bVarE, clientId, mediaType, startTime).G(new df0.g() { // from class: ab0.v
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f286a.b1(bVarE, startTime, mediaType, deviceIdMD5, callback, (GetDownloadResponse) obj);
                }
            }).E(new df0.g() { // from class: ab0.w
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f292a.c1(deviceIdMD5, bVarE, callback, cVar, (Throwable) obj);
                }
            }).L0());
        } else if (callback != null) {
            callback.b(deviceIdMD5, startTime, mediaType, new Exception("no available connection"));
        }
    }

    public void G1() {
        this.f302e.k();
        Iterator<Map.Entry<String, mb0.c>> it = this.f308k.entrySet().iterator();
        while (it.hasNext()) {
            mb0.c value = it.next().getValue();
            mb0.b bVarB = value.b();
            if (bVarB != null) {
                bVarB.y();
            }
            value.c(null);
            value.d(null);
        }
        this.f308k.clear();
    }

    public synchronized void H0(String deviceIdMD5, u70.a streamCallBack, BitStreamType bitStreamType) {
        u70.c cVar = this.f303f.get(deviceIdMD5);
        if (cVar == null) {
            R0(deviceIdMD5).Q();
            u70.c cVar2 = new u70.c();
            cVar2.c(streamCallBack);
            this.f303f.put(deviceIdMD5, cVar2);
            t70.f.n().k(deviceIdMD5, bitStreamType);
            v70.d.c(this.f298a, "调用Connection层，尝试获取端口号，建立直播视频连接");
            StatInstance statInstance = StatInstance.getInstance();
            StatStreamType statStreamType = StatStreamType.PREVIEW;
            BasicConnInfo basicConnInfo = statInstance.getBasicConnInfo(deviceIdMD5, statStreamType);
            if (basicConnInfo == null) {
                basicConnInfo = new BasicConnInfo();
                StatInstance.getInstance().insertBasicConnInfo(deviceIdMD5, statStreamType, basicConnInfo);
            }
            basicConnInfo.setType(0);
            basicConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
            if (StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamType) == null) {
                StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamType, new ConnInfoCollect());
            }
        } else {
            cVar.c(streamCallBack);
            v70.d.c(this.f298a, "复用LiveStream, 配置回调方法");
        }
    }

    public void H1(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        mb0.c cVarRemove = this.f308k.remove(deviceIdMD5);
        if (cVarRemove != null) {
            mb0.b bVarB = cVarRemove.b();
            if (bVarB != null) {
                bVarB.y();
            }
            cVarRemove.c(null);
        }
        this.f302e.l(deviceIdMD5);
        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.UPLOAD_AUDIO);
        if (basicConnInfo != null) {
            basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
            basicConnInfo.setStopReason(AbstractAuthentication.cancel);
        }
    }

    public void I0(String deviceIdMD5, byte[] soundData) {
        Q1(deviceIdMD5, soundData);
    }

    public void I1() {
        Iterator<Map.Entry<String, gc0.c>> it = this.f307j.entrySet().iterator();
        while (it.hasNext()) {
            gc0.c value = it.next().getValue();
            gc0.b bVarJ = value.j();
            if (bVarJ != null) {
                bVarJ.B();
            }
            value.b();
            value.q(null);
            value.r(null);
        }
        this.f301d.h();
        this.f307j.clear();
    }

    public void J0(String deviceIdMD5, byte[] soundData) {
        R1(deviceIdMD5, soundData);
    }

    public void J1(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        gc0.c cVarRemove = this.f307j.remove(deviceIdMD5);
        if (cVarRemove != null) {
            gc0.b bVarJ = cVarRemove.j();
            if (bVarJ != null) {
                bVarJ.B();
            }
            cVarRemove.b();
            cVarRemove.r(null);
        }
        this.f301d.i(deviceIdMD5);
        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.DOWNLOAD_VIDEO);
        if (basicConnInfo != null) {
            basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
            basicConnInfo.setStopReason(AbstractAuthentication.cancel);
        }
    }

    public void K0(String deviceIdMD5, String name, String type, String audioID, mb0.a callback) {
        mb0.c cVar = this.f308k.get(deviceIdMD5);
        if (cVar == null) {
            y0(deviceIdMD5, name, type, audioID, callback);
        } else if (cVar.b() == null) {
            cVar.c(null);
            this.f308k.remove(deviceIdMD5);
            y0(deviceIdMD5, name, type, audioID, callback);
        }
    }

    public void K1(String deviceIdMD5) {
        m50.u uVarRemove = this.f309l.remove(T0(ClientType.VOD_FILE, deviceIdMD5));
        if (uVarRemove != null) {
            uVarRemove.Q();
        }
    }

    public void L0(final String deviceIdMD5, final String tag, int clientId, int mediaType, final long startTime, final long endTime, int[] eventType, final gc0.a callback) {
        final gc0.c cVar = this.f307j.get(deviceIdMD5);
        if (cVar == null) {
            A0(deviceIdMD5, tag, clientId, mediaType, startTime, endTime, eventType, callback);
            return;
        }
        cVar.p(startTime);
        cVar.m(endTime);
        cVar.n(eventType);
        cVar.l(tag);
        cVar.o(mediaType);
        cVar.k(clientId);
        m50.u uVarU0 = U0(deviceIdMD5);
        final gc0.b bVarJ = cVar.j();
        if (bVarJ != null && uVarU0 != null) {
            cVar.a(deviceIdMD5, bVarJ.e(), uVarU0.S(bVarJ, clientId, mediaType, startTime, endTime, eventType).G(new df0.g() { // from class: ab0.m
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f256a.d1(bVarJ, startTime, endTime, tag, cVar, deviceIdMD5, callback, (GetDownloadResponse) obj);
                }
            }).E(new df0.g() { // from class: ab0.n
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f264a.e1(deviceIdMD5, bVarJ, callback, tag, cVar, (Throwable) obj);
                }
            }).L0());
        } else if (callback != null) {
            callback.b(deviceIdMD5, tag, startTime, endTime, new MediaException(-1, "no available connection"));
        }
    }

    public synchronized void L1(String deviceIdMD5) {
        vc0.f fVarRemove = this.f304g.remove(deviceIdMD5);
        if (fVarRemove != null) {
            List<vc0.e> listI = fVarRemove.i();
            if (listI != null) {
                synchronized (this.f304g) {
                    for (vc0.e eVar : listI) {
                        if (eVar != null) {
                            eVar.D();
                        }
                    }
                    listI.clear();
                    BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.PLAYBACK);
                    if (basicConnInfo != null) {
                        basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                        basicConnInfo.setStopReason(AbstractAuthentication.cancel);
                    }
                }
            }
            fVarRemove.l();
            fVarRemove.t(null);
        }
        uc0.f.c().f(deviceIdMD5);
    }

    public synchronized void M0(String deviceIdMD5, int clientId, String vodScale, int[] eventType, long startPlayUTCTime, long endPlayUTCTime, boolean supportFilter, vc0.d streamCallBack) {
        if (startPlayUTCTime <= 0) {
            return;
        }
        if (this.f304g.get(deviceIdMD5) == null) {
            W0(deviceIdMD5).Q();
            vc0.f fVar = new vc0.f();
            fVar.t(streamCallBack);
            fVar.m(clientId);
            fVar.r(vodScale);
            fVar.p(eventType);
            fVar.s(startPlayUTCTime);
            fVar.u(supportFilter);
            fVar.o(endPlayUTCTime);
            this.f304g.put(deviceIdMD5, fVar);
            uc0.f.c().b(deviceIdMD5, startPlayUTCTime, endPlayUTCTime, eventType, supportFilter);
            StatInstance statInstance = StatInstance.getInstance();
            StatStreamType statStreamType = StatStreamType.PLAYBACK;
            BasicConnInfo basicConnInfo = statInstance.getBasicConnInfo(deviceIdMD5, statStreamType);
            if (basicConnInfo == null) {
                basicConnInfo = new BasicConnInfo();
                StatInstance.getInstance().insertBasicConnInfo(deviceIdMD5, statStreamType, basicConnInfo);
            }
            basicConnInfo.setType(1);
            basicConnInfo.setStartTime(Long.valueOf(System.currentTimeMillis()));
            if (StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, statStreamType) == null) {
                StatInstance.getInstance().insertConnInfoCollect(deviceIdMD5, statStreamType, new ConnInfoCollect());
            }
        }
    }

    public void M1(String deviceIdMD5) {
        m50.u uVarRemove = this.f309l.remove(T0(ClientType.VOD, deviceIdMD5));
        if (uVarRemove != null) {
            uVarRemove.Q();
        }
    }

    public synchronized void N0(final String deviceIdMD5, int clientId, String scale, long startTime, long endTime, @NonNull final int[] eventType, final vc0.d streamCallBack) {
        final vc0.f fVar = this.f304g.get(deviceIdMD5);
        boolean z11 = false;
        if (fVar == null || fVar.e() == null) {
            streamCallBack.g(deviceIdMD5, false);
        } else {
            fVar.s(startTime);
            fVar.o(endTime);
            fVar.m(clientId);
            fVar.r(scale);
            m50.u uVarW0 = W0(deviceIdMD5);
            if (fVar.i() != null) {
                Iterator<vc0.e> it = fVar.i().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    vc0.e next = it.next();
                    if (next != null && next.w()) {
                        z11 = true;
                        break;
                    }
                }
            }
            if (z11) {
                for (final vc0.e eVar : fVar.i()) {
                    if (eVar != null) {
                        eVar.I();
                        uVarW0.u(eVar, deviceIdMD5, clientId, scale, startTime, endTime, eventType).G(new df0.g() { // from class: ab0.d
                            @Override // df0.g
                            public final void accept(Object obj) throws Exception {
                                x.f1(fVar, eventType, eVar, streamCallBack, deviceIdMD5, (GetPlaybackResponse) obj);
                            }
                        }).E(new df0.g() { // from class: ab0.e
                            @Override // df0.g
                            public final void accept(Object obj) {
                                streamCallBack.g(deviceIdMD5, false);
                            }
                        }).L0();
                    }
                }
            } else {
                L1(deviceIdMD5);
                fVar.p(eventType);
                M0(deviceIdMD5, clientId, scale, fVar.e(), startTime, endTime, fVar.k(), streamCallBack);
                streamCallBack.d(deviceIdMD5, startTime);
            }
        }
    }

    public synchronized void N1() {
        v70.d.c(this.f298a, "整个APP的VOD被销毁");
        for (Map.Entry<String, vc0.f> entry : this.f304g.entrySet()) {
            List<vc0.e> listI = entry.getValue().i();
            if (listI != null) {
                for (vc0.e eVar : listI) {
                    if (eVar != null) {
                        eVar.D();
                    }
                }
                listI.clear();
            }
            entry.getValue().l();
            uc0.f.c().f(entry.getKey());
        }
        this.f304g.clear();
    }

    public m50.u O0(String deviceIdMD5) {
        return S0(ClientType.IMAGE, deviceIdMD5);
    }

    public synchronized void P1(final String deviceIdMD5, int clientId, String scale, long startTime, long endTime, final vc0.d streamCallBack) {
        vc0.f fVar = this.f304g.get(deviceIdMD5);
        boolean z11 = false;
        if (fVar == null || fVar.e() == null) {
            streamCallBack.f(deviceIdMD5, false);
        } else {
            fVar.s(startTime);
            fVar.o(endTime);
            fVar.m(clientId);
            fVar.r(scale);
            m50.u uVarW0 = W0(deviceIdMD5);
            if (fVar.i() != null) {
                Iterator<vc0.e> it = fVar.i().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    vc0.e next = it.next();
                    if (next != null && next.w()) {
                        z11 = true;
                        break;
                    }
                }
            }
            if (z11) {
                for (final vc0.e eVar : fVar.i()) {
                    if (eVar != null) {
                        eVar.I();
                        uVarW0.s(eVar, scale, startTime, endTime).G(new df0.g() { // from class: ab0.a
                            @Override // df0.g
                            public final void accept(Object obj) throws Exception {
                                x.o1(eVar, streamCallBack, deviceIdMD5, (DoPlayResponse) obj);
                            }
                        }).E(new df0.g() { // from class: ab0.l
                            @Override // df0.g
                            public final void accept(Object obj) {
                                streamCallBack.f(deviceIdMD5, false);
                            }
                        }).L0();
                    }
                }
            } else {
                L1(deviceIdMD5);
                M0(deviceIdMD5, clientId, scale, fVar.e(), startTime, endTime, fVar.k(), streamCallBack);
                streamCallBack.d(deviceIdMD5, startTime);
            }
        }
    }

    public m50.u R0(String deviceIdMD5) {
        return S0(ClientType.LIVE, deviceIdMD5);
    }

    public void S1(g playTimeDelegate) {
        this.f311n = playTimeDelegate;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: all -> 0x0083, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0011, B:8:0x0018, B:9:0x0020, B:11:0x0026, B:13:0x002e, B:17:0x0037, B:19:0x003d, B:20:0x0048, B:22:0x004e, B:24:0x0057, B:25:0x007c), top: B:31:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0007, B:6:0x0011, B:8:0x0018, B:9:0x0020, B:11:0x0026, B:13:0x002e, B:17:0x0037, B:19:0x003d, B:20:0x0048, B:22:0x004e, B:24:0x0057, B:25:0x007c), top: B:31:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void T1(final java.lang.String r15, final java.lang.String r16, long r17, long r19, final vc0.d r21) {
        /*
            r14 = this;
            r1 = r14
            r0 = r15
            r9 = r16
            r10 = r21
            monitor-enter(r14)
            java.util.Map<java.lang.String, vc0.f> r2 = r1.f304g     // Catch: java.lang.Throwable -> L83
            java.lang.Object r2 = r2.get(r15)     // Catch: java.lang.Throwable -> L83
            vc0.f r2 = (vc0.f) r2     // Catch: java.lang.Throwable -> L83
            if (r2 == 0) goto L81
            java.util.List r3 = r2.i()     // Catch: java.lang.Throwable -> L83
            r4 = 0
            if (r3 == 0) goto L36
            java.util.List r3 = r2.i()     // Catch: java.lang.Throwable -> L83
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L83
        L20:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L36
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L83
            vc0.e r5 = (vc0.e) r5     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L20
            boolean r5 = r5.w()     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L20
            r3 = 1
            goto L37
        L36:
            r3 = r4
        L37:
            m50.u r11 = r14.W0(r15)     // Catch: java.lang.Throwable -> L83
            if (r3 == 0) goto L7c
            r2.r(r9)     // Catch: java.lang.Throwable -> L83
            java.util.List r2 = r2.i()     // Catch: java.lang.Throwable -> L83
            java.util.Iterator r12 = r2.iterator()     // Catch: java.lang.Throwable -> L83
        L48:
            boolean r2 = r12.hasNext()     // Catch: java.lang.Throwable -> L83
            if (r2 == 0) goto L81
            java.lang.Object r2 = r12.next()     // Catch: java.lang.Throwable -> L83
            r13 = r2
            vc0.e r13 = (vc0.e) r13     // Catch: java.lang.Throwable -> L83
            if (r13 == 0) goto L48
            r13.F()     // Catch: java.lang.Throwable -> L83
            r2 = r11
            r3 = r13
            r4 = r16
            r5 = r17
            r7 = r19
            ze0.q r2 = r2.s(r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L83
            ab0.t r3 = new ab0.t     // Catch: java.lang.Throwable -> L83
            r3.<init>()     // Catch: java.lang.Throwable -> L83
            ze0.q r2 = r2.G(r3)     // Catch: java.lang.Throwable -> L83
            ab0.u r3 = new ab0.u     // Catch: java.lang.Throwable -> L83
            r3.<init>()     // Catch: java.lang.Throwable -> L83
            ze0.q r2 = r2.E(r3)     // Catch: java.lang.Throwable -> L83
            r2.L0()     // Catch: java.lang.Throwable -> L83
            goto L48
        L7c:
            r2 = 1065353216(0x3f800000, float:1.0)
            r10.c(r15, r4, r2)     // Catch: java.lang.Throwable -> L83
        L81:
            monitor-exit(r14)
            return
        L83:
            r0 = move-exception
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ab0.x.T1(java.lang.String, java.lang.String, long, long, vc0.d):void");
    }

    public m50.u U0(String deviceIdMD5) {
        return S0(ClientType.VOD_FILE, deviceIdMD5);
    }

    public void U1(String deviceIdMD5) {
        jb0.d dVarB;
        jb0.a aVar = this.f305h.get(deviceIdMD5);
        if (aVar == null || (dVarB = aVar.b()) == null) {
            return;
        }
        dVarB.L();
    }

    public List<vc0.e> V0(String deviceIdMD5) {
        vc0.f fVar = this.f304g.get(deviceIdMD5);
        if (fVar != null) {
            return fVar.i();
        }
        return null;
    }

    public void V1(String deviceIdMD5) {
        if (deviceIdMD5 == null || !deviceIdMD5.equals(this.f310m) || this.f305h.get(deviceIdMD5) == null) {
            return;
        }
        this.f310m = null;
    }

    public m50.u W0(String deviceIdMD5) {
        return S0(ClientType.VOD, deviceIdMD5);
    }

    public void W1(String deviceIdMD5) {
        jb0.d dVarB;
        jb0.a aVar = this.f305h.get(deviceIdMD5);
        if (aVar == null || (dVarB = aVar.b()) == null) {
            return;
        }
        dVarB.M();
    }

    public synchronized boolean X0(String deviceIdMD5) {
        return this.f304g.get(deviceIdMD5) != null;
    }

    public void Y0(String deviceIdMD5) {
        if (deviceIdMD5 == null || this.f305h.get(deviceIdMD5) == null) {
            return;
        }
        this.f310m = deviceIdMD5;
    }

    @Override // u70.d
    public synchronized void a(String deviceIdMD5, int streamType, int connectionType) {
        try {
            StatisticsStreamType statisticsStreamType = streamType == 1 ? StatisticsStreamType.MIXED : streamType == 3 ? StatisticsStreamType.VIDEO : StatisticsStreamType.AUDIO;
            if (16 == connectionType) {
                t70.f.n().C(deviceIdMD5, true);
            }
            u70.c cVar = this.f303f.get(deviceIdMD5);
            if (cVar != null) {
                cVar.k();
                List<u70.b> listH = cVar.h();
                if (listH != null) {
                    synchronized (this.f303f) {
                        Iterator<u70.b> it = listH.iterator();
                        boolean z11 = false;
                        while (it.hasNext()) {
                            u70.b next = it.next();
                            if (next.e() < connectionType) {
                                next.H();
                                cVar.f(deviceIdMD5, next.e());
                                it.remove();
                                t70.f.n().j(deviceIdMD5, next.e());
                                OnceConnectionVO onceConnectionVO = StatisticsManager.getInstance().getOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(next.f(), statisticsStreamType, next.e()));
                                if (onceConnectionVO != null && connectionType == 16 && next.e() == 0) {
                                    onceConnectionVO.setStopReason(StopReason.RELAY_TO_P2P.value());
                                }
                            } else if (next.e() > connectionType && next.k()) {
                                z11 = true;
                            }
                        }
                        if (z11) {
                            Iterator<u70.b> it2 = listH.iterator();
                            while (it2.hasNext()) {
                                u70.b next2 = it2.next();
                                if (next2.e() == connectionType) {
                                    next2.H();
                                    cVar.f(deviceIdMD5, next2.e());
                                    it2.remove();
                                    t70.f.n().j(deviceIdMD5, connectionType);
                                    OnceConnectionVO onceConnectionVO2 = StatisticsManager.getInstance().getOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(next2.f(), statisticsStreamType, connectionType));
                                    if (onceConnectionVO2 != null && connectionType == 0) {
                                        onceConnectionVO2.setStopReason(StopReason.RELAY_TO_P2P.value());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // y60.b
    public void b(y60.a connection) {
        String deviceIdMD5;
        z60.c cVar;
        ConnInfoCollect connInfoCollect;
        if (connection == null || (cVar = this.f306i.get((deviceIdMD5 = connection.getDeviceIdMD5()))) == null) {
            return;
        }
        z60.a aVarD = cVar.d();
        z60.b bVarE = cVar.e();
        if (bVarE != null) {
            bVarE.z();
        }
        cVar.b();
        if (aVarD == null) {
            this.f300c.o(deviceIdMD5);
            return;
        }
        t0(connection, cVar, deviceIdMD5);
        aa0.b p2pStatistics = connection.getP2pStatistics();
        com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
        if (connection.getConnectionType() == 16 && p2pStatistics != null) {
            ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.DOWNLOAD_IMAGE);
            if (connInfoCollect2 != null) {
                CameraConnInfo cameraConnInfo = new CameraConnInfo();
                cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                cameraConnInfo.setSucTime(Long.valueOf(p2pStatistics.e()));
                connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                return;
            }
            return;
        }
        if (connection.getConnectionType() != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.DOWNLOAD_IMAGE)) == null) {
            return;
        }
        CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
        cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
        cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
        cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
        cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
        cameraConnInfo2.setSucTime(Long.valueOf(relayStatistics.g()));
        connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
    }

    @Override // gc0.d
    public void c(String deviceIdMD5, int connectionType) {
        if (16 == connectionType) {
            this.f301d.d(deviceIdMD5);
        }
    }

    @Override // y60.b
    public void d(List<y60.a> connections) {
        z60.a aVarD;
        y60.a aVar = connections.get(0);
        z60.c cVar = this.f306i.get(aVar.getDeviceIdMD5());
        if (cVar == null || (aVarD = cVar.d()) == null) {
            return;
        }
        aVarD.b(aVar.getDeviceIdMD5(), cVar.g(), cVar.f(), new Exception("ConnectionFailure"));
    }

    @Override // uc0.e
    public void e(uc0.d dVar) {
        ConnInfoCollect connInfoCollect;
        v70.d.c(this.f298a, "Connection层VOD穿透成功！");
        if (dVar != null) {
            v70.d.e(this.f298a, "onVodVideoConnectionSuccess" + dVar);
            String deviceIdMD5 = dVar.getDeviceIdMD5();
            vc0.f fVar = this.f304g.get(deviceIdMD5);
            if (fVar == null) {
                return;
            }
            synchronized (this.f304g) {
                fVar.n(0);
            }
            int connectionType = dVar.getConnectionType();
            String connectionInfoCacheKey = StatisticsManager.getInstance().getConnectionInfoCacheKey(dVar.getDeviceIdMD5(), StatisticsStreamType.SD_VOD);
            ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
            if (connectionInfoVO == null) {
                connectionInfoVO = new ConnectionInfoVO();
                StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
            }
            List<NatStatistics> statistics = dVar.getStatistics();
            if (statistics != null) {
                for (NatStatistics natStatistics : statistics) {
                    OnceConnectionVO onceConnectionVO = new OnceConnectionVO();
                    int failureReason = natStatistics.getFailureReason();
                    onceConnectionVO.setSuccess(failureReason);
                    onceConnectionVO.setTraverseTime(Math.round(natStatistics.getPenetrationTime() / 1000.0f));
                    if (failureReason != 0) {
                        onceConnectionVO.setStopReason(-1);
                        if (connectionType == 16) {
                            connectionInfoVO.getP2pConnectionVO().addData(onceConnectionVO);
                        } else if (connectionType == 0) {
                            connectionInfoVO.getRelayConnectionVO().addData(onceConnectionVO);
                        }
                    } else {
                        StatisticsManager.getInstance().insertOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(dVar.getDeviceIdMD5(), StatisticsStreamType.SD_VOD, connectionType), onceConnectionVO);
                    }
                }
            }
            if (connectionType == 17) {
                OnceConnectionVO onceConnectionVO2 = new OnceConnectionVO();
                onceConnectionVO2.setSuccess(0);
                onceConnectionVO2.setTraverseTime(0);
                StatisticsManager.getInstance().insertOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(dVar.getDeviceIdMD5(), StatisticsStreamType.SD_VOD, dVar.getConnectionType()), onceConnectionVO2);
            }
            aa0.b p2pStatistics = dVar.getP2pStatistics();
            com.tplink.libtpp2prelay.bean.c relayStatistics = dVar.getRelayStatistics();
            if (connectionType == 16 && p2pStatistics != null) {
                ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PLAYBACK);
                if (connInfoCollect2 != null) {
                    CameraConnInfo cameraConnInfo = new CameraConnInfo();
                    cameraConnInfo.setUsingPreConnect(Integer.valueOf(dVar.isP2PPreConnection() ? 1 : 0));
                    cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                    cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                    cameraConnInfo.setSucTime(Long.valueOf(p2pStatistics.e()));
                    connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                }
            } else if (connectionType == 0 && relayStatistics != null && (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PLAYBACK)) != null) {
                CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
                cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
                cameraConnInfo2.setUsingPreConnect(Integer.valueOf(relayStatistics.h() ? 1 : 0));
                cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
                cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
                cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
                cameraConnInfo2.setSucTime(Long.valueOf(relayStatistics.g()));
                connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
            }
            if (fVar.i() != null && fVar.i().size() > 0) {
                vc0.e eVar = fVar.i().get(0);
                if (eVar.e() == 256 || eVar.e() == 17) {
                    v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onVodConnectionSuccess but stream connection exist: " + connectionType);
                    uc0.f.c().g(deviceIdMD5, connectionType);
                    return;
                }
            }
            if (16 == dVar.getConnectionType() && m40.c.x(deviceIdMD5)) {
                x0(dVar, fVar, deviceIdMD5);
            } else {
                C0(dVar, fVar, deviceIdMD5);
            }
        }
    }

    @Override // ib0.b
    public void f(ib0.a connection) {
        ConnInfoCollect connInfoCollect;
        int connectionType = connection.getConnectionType();
        String connectionInfoCacheKey = StatisticsManager.getInstance().getConnectionInfoCacheKey(connection.getDeviceIdMD5(), StatisticsStreamType.DOUBLE_TALK);
        ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
        if (connectionInfoVO == null) {
            connectionInfoVO = new ConnectionInfoVO();
            StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
        }
        List<NatStatistics> statistics = connection.getStatistics();
        if (statistics != null) {
            for (NatStatistics natStatistics : statistics) {
                OnceConnectionVO onceConnectionVO = new OnceConnectionVO();
                onceConnectionVO.setSuccess(natStatistics.getFailureReason());
                onceConnectionVO.setTraverseTime(Math.round(natStatistics.getPenetrationTime() / 1000.0f));
                if (connection.b() == 2) {
                    onceConnectionVO.setStopReason(-1);
                } else {
                    onceConnectionVO.setStopReason(0);
                }
                if (connectionType == 16) {
                    connectionInfoVO.getP2pConnectionVO().addData(onceConnectionVO);
                } else if (connectionType == 0) {
                    connectionInfoVO.getRelayConnectionVO().addData(onceConnectionVO);
                } else if (connectionType == 17) {
                    connectionInfoVO.getUpnpConnectionVO().addData(onceConnectionVO);
                }
            }
        }
        String deviceIdMD5 = connection.getDeviceIdMD5();
        aa0.b p2pStatistics = connection.getP2pStatistics();
        com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
        if (connectionType == 16 && p2pStatistics != null) {
            ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.TALK);
            if (connInfoCollect2 != null) {
                CameraConnInfo cameraConnInfo = new CameraConnInfo();
                cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                cameraConnInfo.setFailTime(Long.valueOf(p2pStatistics.b()));
                cameraConnInfo.setFailReason(p2pStatistics.a());
                connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                return;
            }
            return;
        }
        if (connectionType != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.TALK)) == null) {
            return;
        }
        CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
        cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
        cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
        cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
        cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
        cameraConnInfo2.setFailTime(Long.valueOf(relayStatistics.b()));
        cameraConnInfo2.setFailReason(relayStatistics.a());
        connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
    }

    @Override // mb0.d
    public void g(String deviceIdMD5, int connectionType) {
        if (16 == connectionType) {
            this.f302e.f(deviceIdMD5);
        }
    }

    public void g0(String deviceIdMD5, String tag) {
        gc0.c cVar;
        gc0.b bVarJ;
        if (deviceIdMD5 == null || (cVar = this.f307j.get(deviceIdMD5)) == null || (bVarJ = cVar.j()) == null) {
            return;
        }
        bVarJ.w(tag);
    }

    @Override // mb0.d
    public void h(String deviceIdMD5, int connectionType, Exception e11) {
        if (connectionType == 17) {
            gb0.c.n(deviceIdMD5, Status.unknown);
        }
        if (16 == connectionType) {
            this.f302e.d(deviceIdMD5);
        }
        mb0.c cVarRemove = this.f308k.remove(deviceIdMD5);
        if (cVarRemove != null) {
            mb0.b bVarB = cVarRemove.b();
            if (bVarB != null) {
                bVarB.y();
            }
            cVarRemove.c(null);
        }
    }

    public synchronized void h0(final String deviceIdMD5, final u70.a streamCallBack, BitStreamType bitStreamType, String audio) {
        u70.c cVar = this.f303f.get(deviceIdMD5);
        if (cVar == null) {
            streamCallBack.e(deviceIdMD5, bitStreamType, false, -1);
            return;
        }
        m50.u uVarR0 = R0(deviceIdMD5);
        List<u70.b> listH = cVar.h();
        if (listH != null) {
            synchronized (this.f303f) {
                for (u70.b bVar : listH) {
                    if (bVar != null) {
                        int iE = bVar.e();
                        final BitStreamType bitStreamTypeQ0 = Q0(deviceIdMD5, iE, bitStreamType);
                        cVar.b(deviceIdMD5, iE, uVarR0.t(bVar, deviceIdMD5, bitStreamTypeQ0, audio).G(new df0.g() { // from class: ab0.f
                            @Override // df0.g
                            public final void accept(Object obj) throws Exception {
                                this.f240a.Z0(streamCallBack, deviceIdMD5, bitStreamTypeQ0, (Response) obj);
                            }
                        }).E(new df0.g() { // from class: ab0.g
                            @Override // df0.g
                            public final void accept(Object obj) {
                                streamCallBack.e(deviceIdMD5, bitStreamTypeQ0, false, -1);
                            }
                        }).L0());
                    }
                }
            }
        } else {
            v70.d.c("resolution", "no connection");
        }
    }

    @Override // jb0.e
    public void i(String deviceIdMD5, int connectionType, Exception e11) {
        if (connectionType == 17) {
            gb0.c.n(deviceIdMD5, Status.unknown);
        }
        if (16 == connectionType) {
            this.f299b.e(deviceIdMD5);
        }
        jb0.a aVarRemove = this.f305h.remove(deviceIdMD5);
        if (aVarRemove != null) {
            jb0.d dVarB = aVarRemove.b();
            if (dVarB != null) {
                dVarB.z();
            }
            aVarRemove.c(null);
        }
    }

    public void i0() {
        this.f299b.f();
    }

    @Override // z60.d
    public void j(String deviceIdMD5, int connectionType) {
        if (16 == connectionType) {
            this.f300c.h(deviceIdMD5);
        }
    }

    public void j0(String deviceIdMD5) {
        this.f299b.g(deviceIdMD5);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017 A[Catch: all -> 0x00d7, TryCatch #1 {, blocks: (B:5:0x0006, B:6:0x000d, B:8:0x0017, B:10:0x0020, B:11:0x0022, B:42:0x00d4, B:12:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x003a, B:20:0x0069, B:22:0x006f, B:23:0x0079, B:25:0x007f, B:29:0x0089, B:30:0x008d, B:32:0x0093, B:34:0x009f, B:37:0x00c6, B:38:0x00d0), top: B:50:0x0006, inners: #0 }] */
    @Override // vc0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void k(java.lang.String r12, int r13) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ab0.x.k(java.lang.String, int):void");
    }

    public void k0() {
        this.f300c.g();
    }

    @Override // uc0.e
    public void l(NatBean natBean) {
        if (natBean == null) {
            return;
        }
        final String deviceIdMD5 = natBean.getDeviceIdMD5();
        v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onVodConnectionFailure()");
        v70.d.e(this.f298a, "onVodVideoConnectionFailure " + deviceIdMD5);
        final vc0.f fVar = this.f304g.get(deviceIdMD5);
        if (fVar == null) {
            return;
        }
        if (fVar.i() != null && fVar.i().size() > 0) {
            vc0.e eVar = fVar.i().get(0);
            if (eVar.e() == 256 || eVar.e() == 17) {
                v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onVodConnectionFailure but stream connection is exist");
                return;
            }
        }
        synchronized (this.f304g) {
            if (MediaException.isSpecifiedError(fVar.c())) {
                return;
            }
            int errorCode = natBean.getErrorCode();
            if (MediaException.isSpecifiedError(errorCode)) {
                synchronized (this.f304g) {
                    fVar.n(errorCode);
                }
            }
            if (!MediaException.isSpecifiedError(errorCode)) {
                fVar.h().b(deviceIdMD5, new Exception("VOD Connection Failure!"));
                return;
            }
            if (-52435 == errorCode) {
                m40.c.B(deviceIdMD5, m40.c.f(), UriStreamType.SD_VOD).R0(jf0.a.c()).G(new df0.g() { // from class: ab0.j
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f249a.m1(deviceIdMD5, fVar, (Boolean) obj);
                    }
                }).E(new df0.g() { // from class: ab0.k
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        x.n1(fVar, deviceIdMD5, (Throwable) obj);
                    }
                }).L0();
                return;
            }
            fVar.h().b(deviceIdMD5, new MediaException(errorCode, "errorCode:" + errorCode));
        }
    }

    public void l0(String deviceIdMD5) {
        this.f300c.h(deviceIdMD5);
    }

    @Override // z60.d
    public void m(String deviceIdMD5, int connectionType, Exception e11) {
        if (connectionType == 17) {
            gb0.c.n(deviceIdMD5, Status.unknown);
        }
        if (16 == connectionType) {
            this.f300c.f(deviceIdMD5);
        }
        z60.c cVarRemove = this.f306i.remove(deviceIdMD5);
        if (cVarRemove != null) {
            z60.b bVarE = cVarRemove.e();
            if (bVarE != null) {
                bVarE.z();
            }
            cVarRemove.b();
            cVarRemove.j(null);
        }
    }

    public void m0() {
        this.f302e.e();
    }

    @Override // uc0.e
    public void n(uc0.d vodConnection) {
        ConnInfoCollect connInfoCollect;
        if (vodConnection != null) {
            int connectionType = vodConnection.getConnectionType();
            String connectionInfoCacheKey = StatisticsManager.getInstance().getConnectionInfoCacheKey(vodConnection.getDeviceIdMD5(), StatisticsStreamType.SD_VOD);
            ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
            if (connectionInfoVO == null) {
                connectionInfoVO = new ConnectionInfoVO();
                StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
            }
            List<NatStatistics> statistics = vodConnection.getStatistics();
            if (statistics != null) {
                for (NatStatistics natStatistics : statistics) {
                    OnceConnectionVO onceConnectionVO = new OnceConnectionVO();
                    onceConnectionVO.setSuccess(natStatistics.getFailureReason());
                    onceConnectionVO.setTraverseTime(Math.round(natStatistics.getPenetrationTime() / 1000.0f));
                    onceConnectionVO.setStopReason(-1);
                    if (connectionType == 16) {
                        connectionInfoVO.getP2pConnectionVO().addData(onceConnectionVO);
                    } else if (connectionType == 0) {
                        connectionInfoVO.getRelayConnectionVO().addData(onceConnectionVO);
                    } else if (connectionType == 17) {
                        connectionInfoVO.getUpnpConnectionVO().addData(onceConnectionVO);
                    }
                }
            }
            String deviceIdMD5 = vodConnection.getDeviceIdMD5();
            aa0.b p2pStatistics = vodConnection.getP2pStatistics();
            com.tplink.libtpp2prelay.bean.c relayStatistics = vodConnection.getRelayStatistics();
            if (connectionType == 16 && p2pStatistics != null) {
                ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PLAYBACK);
                if (connInfoCollect2 != null) {
                    CameraConnInfo cameraConnInfo = new CameraConnInfo();
                    cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                    cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                    cameraConnInfo.setFailTime(Long.valueOf(p2pStatistics.b()));
                    cameraConnInfo.setFailReason(p2pStatistics.a());
                    connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                    return;
                }
                return;
            }
            if (connectionType != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PLAYBACK)) == null) {
                return;
            }
            CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
            cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
            cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
            cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
            cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
            cameraConnInfo2.setFailTime(Long.valueOf(relayStatistics.b()));
            cameraConnInfo2.setFailReason(relayStatistics.a());
            connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
        }
    }

    public void n0(String deviceIdMD5) {
        this.f299b.g(deviceIdMD5);
    }

    @Override // u70.d
    public synchronized void o(final String deviceIdMD5, int connectionType, boolean retryFlag, Exception e11) {
        boolean zIsEmpty;
        boolean z11 = (e11 instanceof MediaException ? ((MediaException) e11).getErrorCode() : -1) == -52405;
        if (!z11) {
            if (connectionType == 17) {
                gb0.c.n(deviceIdMD5, Status.unknown);
            }
            if (16 == connectionType) {
                t70.f.n().C(deviceIdMD5, false);
                t70.f.n().A(deviceIdMD5, true);
            }
            if (256 == connectionType) {
                t70.f.n().B(deviceIdMD5, true);
            }
        } else if (16 == connectionType) {
            t70.f.n().C(deviceIdMD5, true);
        }
        final u70.c cVar = this.f303f.get(deviceIdMD5);
        if (cVar != null) {
            final List<u70.b> listH = cVar.h();
            if (listH != null) {
                synchronized (this.f303f) {
                    Iterator<u70.b> it = listH.iterator();
                    while (it.hasNext()) {
                        u70.b next = it.next();
                        if (next.e() == connectionType) {
                            next.H();
                            cVar.f(deviceIdMD5, next.e());
                            it.remove();
                            t70.f.n().j(deviceIdMD5, connectionType);
                        }
                    }
                    zIsEmpty = listH.isEmpty();
                }
                if (z11 && zIsEmpty) {
                    p0(deviceIdMD5);
                    if (cVar.i() != null) {
                        Iterator<u70.a> it2 = cVar.i().iterator();
                        while (it2.hasNext()) {
                            it2.next().b(deviceIdMD5, e11);
                        }
                    }
                }
                if (!z11) {
                    OnceConnectionVO onceConnectionVO = StatisticsManager.getInstance().getOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(deviceIdMD5, StatisticsStreamType.MIXED, connectionType));
                    if (onceConnectionVO != null) {
                        onceConnectionVO.setStopReason(StopReason.NETWORK_ERROR.value());
                    }
                }
                BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.PREVIEW);
                if (basicConnInfo != null) {
                    basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                    basicConnInfo.setStopReason(e11.toString());
                }
            }
            if (z11) {
                return;
            }
            if (retryFlag || 17 == connectionType || 256 == connectionType) {
                if (!cVar.j()) {
                    if (cVar.i() != null) {
                        Iterator<u70.a> it3 = cVar.i().iterator();
                        while (it3.hasNext()) {
                            it3.next().b(deviceIdMD5, new Exception("Create Live Stream Connection Failed"));
                        }
                    }
                    return;
                }
                cVar.m(false);
                if (e11.getMessage() != null && e11.getMessage().contains("unknown_psk_identity")) {
                    gb0.c.m(deviceIdMD5).R0(jf0.a.c()).B(new df0.a() { // from class: ab0.b
                        @Override // df0.a
                        public final void run() throws Exception {
                            this.f228a.h1(listH, cVar, deviceIdMD5);
                        }
                    }).L0();
                } else if (listH == null || listH.size() == 0) {
                    if (this.f313p != null) {
                        if (cVar.i() != null) {
                            Iterator<u70.a> it4 = cVar.i().iterator();
                            while (it4.hasNext()) {
                                it4.next().g(deviceIdMD5);
                            }
                        }
                        this.f313p.postDelayed(new Runnable() { // from class: ab0.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                x.i1(deviceIdMD5);
                            }
                        }, 2500L);
                    } else if (cVar.i() != null) {
                        Iterator<u70.a> it5 = cVar.i().iterator();
                        while (it5.hasNext()) {
                            it5.next().b(deviceIdMD5, new Exception("Create Live Stream Connection Failed"));
                        }
                    }
                }
            }
        }
    }

    public void o0() {
        this.f301d.c();
    }

    @Override // ib0.b
    public void p(final ib0.a connection) {
        String deviceIdMD5;
        jb0.a aVar;
        ConnInfoCollect connInfoCollect;
        if (connection == null || (aVar = this.f305h.get((deviceIdMD5 = connection.getDeviceIdMD5()))) == null) {
            return;
        }
        jb0.b bVarA = aVar.a();
        jb0.d dVarB = aVar.b();
        if (dVarB != null) {
            dVarB.z();
        }
        if (bVarA == null) {
            this.f299b.n(deviceIdMD5);
            return;
        }
        if (m40.c.x(deviceIdMD5)) {
            v0(connection, aVar, deviceIdMD5);
        } else {
            r0(connection, aVar, deviceIdMD5);
        }
        StatisticsManager statisticsManager = StatisticsManager.getInstance();
        String deviceIdMD52 = connection.getDeviceIdMD5();
        StatisticsStreamType statisticsStreamType = StatisticsStreamType.DOUBLE_TALK;
        String connectionInfoCacheKey = statisticsManager.getConnectionInfoCacheKey(deviceIdMD52, statisticsStreamType);
        ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
        if (connectionInfoVO == null) {
            connectionInfoVO = new ConnectionInfoVO();
            StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
        }
        List<NatStatistics> statistics = connection.getStatistics();
        if (statistics != null) {
            for (NatStatistics natStatistics : statistics) {
                OnceConnectionVO onceConnectionVO = new OnceConnectionVO();
                int failureReason = natStatistics.getFailureReason();
                onceConnectionVO.setSuccess(failureReason);
                onceConnectionVO.setTraverseTime(Math.round(natStatistics.getPenetrationTime() / 1000.0f));
                if (failureReason != 0) {
                    onceConnectionVO.setStopReason(-1);
                    if (connection.getConnectionType() == 16) {
                        connectionInfoVO.getP2pConnectionVO().addData(onceConnectionVO);
                    } else if (connection.getConnectionType() == 0) {
                        connectionInfoVO.getRelayConnectionVO().addData(onceConnectionVO);
                    }
                } else {
                    StatisticsManager.getInstance().insertOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(connection.getDeviceIdMD5(), StatisticsStreamType.DOUBLE_TALK, connection.getConnectionType()), onceConnectionVO);
                }
            }
        } else if (connection.getConnectionType() == 17) {
            OnceConnectionVO onceConnectionVO2 = new OnceConnectionVO();
            onceConnectionVO2.setSuccess(0);
            onceConnectionVO2.setTraverseTime(0);
            StatisticsManager.getInstance().insertOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(connection.getDeviceIdMD5(), statisticsStreamType, connection.getConnectionType()), onceConnectionVO2);
        }
        aa0.b p2pStatistics = connection.getP2pStatistics();
        com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
        if (connection.getConnectionType() == 16 && p2pStatistics != null) {
            ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.TALK);
            if (connInfoCollect2 != null) {
                CameraConnInfo cameraConnInfo = new CameraConnInfo();
                cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                cameraConnInfo.setSucTime(Long.valueOf(p2pStatistics.e()));
                connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                return;
            }
            return;
        }
        if (connection.getConnectionType() != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.TALK)) == null) {
            return;
        }
        CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
        cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
        cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
        cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
        cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
        cameraConnInfo2.setSucTime(Long.valueOf(relayStatistics.g()));
        connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
    }

    @Override // t70.e
    public void q(List<t70.d> list) {
        ConnInfoCollect connInfoCollect;
        if (list != null) {
            for (t70.d dVar : list) {
                int connectionType = dVar.getConnectionType();
                String connectionInfoCacheKey = StatisticsManager.getInstance().getConnectionInfoCacheKey(dVar.getDeviceIdMD5(), dVar.getStreamType() == 1 ? StatisticsStreamType.MIXED : dVar.getStreamType() == 3 ? StatisticsStreamType.VIDEO : StatisticsStreamType.AUDIO);
                ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
                if (connectionInfoVO == null) {
                    connectionInfoVO = new ConnectionInfoVO();
                    StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
                }
                List<NatStatistics> statistics = dVar.getStatistics();
                if (statistics != null) {
                    for (NatStatistics natStatistics : statistics) {
                        OnceConnectionVO onceConnectionVO = new OnceConnectionVO();
                        onceConnectionVO.setSuccess(natStatistics.getFailureReason());
                        onceConnectionVO.setTraverseTime(Math.round(natStatistics.getPenetrationTime() / 1000.0f));
                        onceConnectionVO.setStopReason(-1);
                        if (connectionType == 16) {
                            connectionInfoVO.getP2pConnectionVO().addData(onceConnectionVO);
                        } else if (connectionType == 0) {
                            connectionInfoVO.getRelayConnectionVO().addData(onceConnectionVO);
                        } else if (connectionType == 17) {
                            connectionInfoVO.getUpnpConnectionVO().addData(onceConnectionVO);
                        }
                    }
                }
                String deviceIdMD5 = dVar.getDeviceIdMD5();
                aa0.b p2pStatistics = dVar.getP2pStatistics();
                com.tplink.libtpp2prelay.bean.c relayStatistics = dVar.getRelayStatistics();
                if (connectionType == 16 && p2pStatistics != null) {
                    ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PREVIEW);
                    if (connInfoCollect2 != null) {
                        CameraConnInfo cameraConnInfo = new CameraConnInfo();
                        cameraConnInfo.setUsingPreConnect(Integer.valueOf(dVar.isP2PPreConnection() ? 1 : 0));
                        cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                        cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                        cameraConnInfo.setFailTime(Long.valueOf(p2pStatistics.b()));
                        cameraConnInfo.setFailReason(p2pStatistics.a());
                        connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                    }
                } else if (connectionType == 0 && relayStatistics != null && (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PREVIEW)) != null) {
                    CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
                    cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
                    cameraConnInfo2.setUsingPreConnect(Integer.valueOf(relayStatistics.h() ? 1 : 0));
                    cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
                    cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
                    cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
                    cameraConnInfo2.setFailTime(Long.valueOf(relayStatistics.b()));
                    cameraConnInfo2.setFailReason(relayStatistics.a());
                    connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
                }
            }
        }
    }

    @Override // t70.e
    public void r(NatBean natBean) {
        if (natBean == null) {
            return;
        }
        String deviceIdMD5 = natBean.getDeviceIdMD5();
        v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onLiveConnectionFailure");
        u70.c cVar = this.f303f.get(deviceIdMD5);
        if (cVar == null) {
            return;
        }
        if (cVar.h() != null && cVar.h().size() > 0) {
            u70.b bVar = cVar.h().get(0);
            if (bVar.e() == 256 || bVar.e() == 17) {
                v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onLiveConnectionFailure but stream connection is exist:");
                return;
            }
        }
        synchronized (this.f303f) {
            if (MediaException.isSpecifiedError(cVar.g())) {
                return;
            }
            int errorCode = natBean.getErrorCode();
            if (MediaException.isSpecifiedError(errorCode)) {
                synchronized (this.f303f) {
                    cVar.l(errorCode);
                }
            }
            if (!MediaException.isSpecifiedError(errorCode)) {
                if (cVar.i() != null) {
                    Iterator<u70.a> it = cVar.i().iterator();
                    while (it.hasNext()) {
                        it.next().b(deviceIdMD5, new Exception("Live Connection Failure!"));
                    }
                    return;
                }
                return;
            }
            if (cVar.i() != null) {
                Iterator<u70.a> it2 = cVar.i().iterator();
                while (it2.hasNext()) {
                    it2.next().b(deviceIdMD5, new MediaException(errorCode, "errorCode:" + errorCode));
                }
            }
        }
    }

    @Override // y60.b
    public void s(y60.a connection) {
        ConnInfoCollect connInfoCollect;
        String deviceIdMD5 = connection.getDeviceIdMD5();
        aa0.b p2pStatistics = connection.getP2pStatistics();
        com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
        if (connection.getConnectionType() == 16 && p2pStatistics != null) {
            ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.DOWNLOAD_IMAGE);
            if (connInfoCollect2 != null) {
                CameraConnInfo cameraConnInfo = new CameraConnInfo();
                cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                cameraConnInfo.setFailTime(Long.valueOf(p2pStatistics.b()));
                cameraConnInfo.setFailReason(p2pStatistics.a());
                connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                return;
            }
            return;
        }
        if (connection.getConnectionType() != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.DOWNLOAD_IMAGE)) == null) {
            return;
        }
        CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
        cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
        cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
        cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
        cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
        cameraConnInfo2.setFailTime(Long.valueOf(relayStatistics.b()));
        cameraConnInfo2.setFailReason(relayStatistics.a());
        connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
    }

    @Override // lb0.b
    public void t(List<lb0.a> connections) {
        mb0.a aVarA;
        lb0.a aVar = connections.get(0);
        mb0.c cVar = this.f308k.get(aVar.getDeviceIdMD5());
        if (cVar == null || (aVarA = cVar.a()) == null) {
            return;
        }
        aVarA.b(aVar.getDeviceIdMD5(), aVar.b());
    }

    @Override // t70.e
    public void u(List<t70.d> list) {
        String deviceIdMD5;
        u70.c cVar;
        String str;
        ConnInfoCollect connInfoCollect;
        boolean z11;
        v70.d.c(this.f298a, "Connection层直播穿透成功！");
        if (list == null || list.size() <= 0 || (cVar = this.f303f.get((deviceIdMD5 = list.get(0).getDeviceIdMD5()))) == null) {
            return;
        }
        synchronized (this.f303f) {
            cVar.l(0);
        }
        List<u70.a> listI = cVar.i();
        for (t70.d dVar : list) {
            int connectionType = dVar.getConnectionType();
            v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " connectionType " + connectionType);
            StatisticsStreamType statisticsStreamType = dVar.getStreamType() == 1 ? StatisticsStreamType.MIXED : dVar.getStreamType() == 3 ? StatisticsStreamType.VIDEO : StatisticsStreamType.AUDIO;
            String connectionInfoCacheKey = StatisticsManager.getInstance().getConnectionInfoCacheKey(dVar.getDeviceIdMD5(), statisticsStreamType);
            ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
            if (connectionInfoVO == null) {
                connectionInfoVO = new ConnectionInfoVO();
                StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
            }
            List<NatStatistics> statistics = dVar.getStatistics();
            if (statistics != null) {
                for (NatStatistics natStatistics : statistics) {
                    OnceConnectionVO onceConnectionVO = new OnceConnectionVO();
                    int failureReason = natStatistics.getFailureReason();
                    onceConnectionVO.setSuccess(failureReason);
                    String str2 = deviceIdMD5;
                    onceConnectionVO.setTraverseTime(Math.round(natStatistics.getPenetrationTime() / 1000.0f));
                    if (failureReason != 0) {
                        onceConnectionVO.setStopReason(-1);
                        if (connectionType == 16) {
                            connectionInfoVO.getP2pConnectionVO().addData(onceConnectionVO);
                        } else if (connectionType == 0) {
                            connectionInfoVO.getRelayConnectionVO().addData(onceConnectionVO);
                        }
                    } else {
                        StatisticsManager.getInstance().insertOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(dVar.getDeviceIdMD5(), statisticsStreamType, connectionType), onceConnectionVO);
                    }
                    deviceIdMD5 = str2;
                }
            }
            String str3 = deviceIdMD5;
            if (connectionType == 17) {
                OnceConnectionVO onceConnectionVO2 = new OnceConnectionVO();
                onceConnectionVO2.setSuccess(0);
                onceConnectionVO2.setTraverseTime(0);
                StatisticsManager.getInstance().insertOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(dVar.getDeviceIdMD5(), statisticsStreamType, dVar.getConnectionType()), onceConnectionVO2);
            }
            aa0.b p2pStatistics = dVar.getP2pStatistics();
            com.tplink.libtpp2prelay.bean.c relayStatistics = dVar.getRelayStatistics();
            if (connectionType != 16 || p2pStatistics == null) {
                str = str3;
                if (connectionType == 0 && relayStatistics != null && (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(str, StatStreamType.PREVIEW)) != null) {
                    CameraConnInfo cameraConnInfo = new CameraConnInfo();
                    cameraConnInfo.setRelayMode(Integer.valueOf(relayStatistics.e()));
                    cameraConnInfo.setUsingPreConnect(Integer.valueOf(relayStatistics.h() ? 1 : 0));
                    cameraConnInfo.setStartTime(Long.valueOf(relayStatistics.f()));
                    cameraConnInfo.setGetUrlTime(Long.valueOf(relayStatistics.c()));
                    cameraConnInfo.setPreparedTime(Long.valueOf(relayStatistics.d()));
                    cameraConnInfo.setSucTime(Long.valueOf(relayStatistics.g()));
                    connInfoCollect.addRelayConnInfoList(cameraConnInfo);
                }
            } else {
                str = str3;
                ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(str, StatStreamType.PREVIEW);
                if (connInfoCollect2 != null) {
                    CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
                    cameraConnInfo2.setUsingPreConnect(Integer.valueOf(dVar.isP2PPreConnection() ? 1 : 0));
                    cameraConnInfo2.setStartTime(Long.valueOf(p2pStatistics.d()));
                    cameraConnInfo2.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                    cameraConnInfo2.setSucTime(Long.valueOf(p2pStatistics.e()));
                    connInfoCollect2.addP2pConnInfoList(cameraConnInfo2);
                }
            }
            if (cVar.h() == null || cVar.h().size() <= 0) {
                z11 = false;
            } else {
                z11 = false;
                u70.b bVar = cVar.h().get(0);
                if (bVar.e() == 256 || bVar.e() == 17) {
                    v70.d.c(this.f298a, "设备：" + str + " onLiveConnectionSuccess but stream connection exist: " + connectionType);
                    t70.f.n().j(str, connectionType);
                    return;
                }
            }
            if (listI != null) {
                if (16 == dVar.getConnectionType() && m40.c.x(str)) {
                    w0(dVar, cVar, str);
                } else {
                    u0(dVar, cVar, str);
                }
            }
            deviceIdMD5 = str;
        }
        v70.d.c(this.f298a, "设备：" + deviceIdMD5 + " onLiveConnectionSuccess()");
    }

    @Override // vc0.g
    public synchronized void v(final String deviceIdMD5, int connectionType, boolean retryFlag, Exception e11) {
        Handler handler;
        boolean zIsEmpty;
        int errorCode = e11 instanceof MediaException ? ((MediaException) e11).getErrorCode() : -1;
        boolean z11 = errorCode == -52405 || errorCode == -52407 || errorCode == -52417;
        boolean z12 = errorCode == -52435;
        if (!z11) {
            if (connectionType == 17) {
                gb0.c.n(deviceIdMD5, Status.unknown);
            }
            if (16 == connectionType) {
                uc0.f.c().k(deviceIdMD5, false);
                uc0.f.c().j(deviceIdMD5, true);
            }
        } else if (16 == connectionType) {
            uc0.f.c().k(deviceIdMD5, true);
        }
        final vc0.f fVar = this.f304g.get(deviceIdMD5);
        if (fVar != null) {
            List<vc0.e> listI = fVar.i();
            if (listI != null) {
                synchronized (this.f304g) {
                    Iterator<vc0.e> it = listI.iterator();
                    while (it.hasNext()) {
                        vc0.e next = it.next();
                        if (next.e() == connectionType) {
                            next.D();
                            it.remove();
                            uc0.f.c().g(deviceIdMD5, connectionType);
                        }
                    }
                    zIsEmpty = listI.isEmpty();
                }
                if (z11 && zIsEmpty) {
                    fVar.h().b(deviceIdMD5, e11);
                }
                if (!z11) {
                    OnceConnectionVO onceConnectionVO = StatisticsManager.getInstance().getOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(deviceIdMD5, StatisticsStreamType.SD_VOD, connectionType));
                    if (onceConnectionVO != null) {
                        onceConnectionVO.setStopReason(StopReason.NETWORK_ERROR.value());
                    }
                }
                BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.PLAYBACK);
                if (basicConnInfo != null) {
                    basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
                    basicConnInfo.setStopReason(e11.toString());
                }
            }
            if (z11) {
                return;
            }
            if (retryFlag || 17 == connectionType) {
                if (!fVar.j()) {
                    vc0.d dVarH = fVar.h();
                    if (dVarH != null) {
                        dVarH.b(deviceIdMD5, new Exception("vod stream create failed"));
                    }
                    return;
                }
                fVar.q(false);
                if (z12) {
                    m40.c.B(deviceIdMD5, m40.c.f(), UriStreamType.SD_VOD).R0(jf0.a.c()).G(new df0.g() { // from class: ab0.p
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f271a.s1(deviceIdMD5, fVar, (Boolean) obj);
                        }
                    }).E(new df0.g() { // from class: ab0.q
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            x.t1(fVar, deviceIdMD5, (Throwable) obj);
                        }
                    }).L0();
                } else if (e11.getMessage() != null && e11.getMessage().contains("unknown_psk_identity")) {
                    gb0.c.m(deviceIdMD5).R0(jf0.a.c()).B(new df0.a() { // from class: ab0.r
                        @Override // df0.a
                        public final void run() throws Exception {
                            this.f276a.u1(deviceIdMD5);
                        }
                    }).L0();
                } else if ((listI == null || listI.size() == 0) && (handler = this.f313p) != null) {
                    handler.postDelayed(new Runnable() { // from class: ab0.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f278a.v1(deviceIdMD5);
                        }
                    }, 2500L);
                }
            }
        }
    }

    @Override // lb0.b
    public void w(lb0.a connection) {
        ConnInfoCollect connInfoCollect;
        if (connection != null) {
            String deviceIdMD5 = connection.getDeviceIdMD5();
            mb0.c cVar = this.f308k.get(deviceIdMD5);
            if (cVar != null) {
                mb0.a aVarA = cVar.a();
                mb0.b bVarB = cVar.b();
                if (bVarB != null) {
                    bVarB.y();
                }
                if (aVarA != null) {
                    z0(connection, cVar, deviceIdMD5);
                } else {
                    this.f302e.l(deviceIdMD5);
                }
            }
            aa0.b p2pStatistics = connection.getP2pStatistics();
            com.tplink.libtpp2prelay.bean.c relayStatistics = connection.getRelayStatistics();
            if (connection.getConnectionType() == 16 && p2pStatistics != null) {
                ConnInfoCollect connInfoCollect2 = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.UPLOAD_AUDIO);
                if (connInfoCollect2 != null) {
                    CameraConnInfo cameraConnInfo = new CameraConnInfo();
                    cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                    cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                    cameraConnInfo.setSucTime(Long.valueOf(p2pStatistics.e()));
                    connInfoCollect2.addP2pConnInfoList(cameraConnInfo);
                    return;
                }
                return;
            }
            if (connection.getConnectionType() != 0 || relayStatistics == null || (connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.UPLOAD_AUDIO)) == null) {
                return;
            }
            CameraConnInfo cameraConnInfo2 = new CameraConnInfo();
            cameraConnInfo2.setRelayMode(Integer.valueOf(relayStatistics.e()));
            cameraConnInfo2.setStartTime(Long.valueOf(relayStatistics.f()));
            cameraConnInfo2.setGetUrlTime(Long.valueOf(relayStatistics.c()));
            cameraConnInfo2.setPreparedTime(Long.valueOf(relayStatistics.d()));
            cameraConnInfo2.setSucTime(Long.valueOf(relayStatistics.g()));
            connInfoCollect.addRelayConnInfoList(cameraConnInfo2);
        }
    }

    public void w1() {
        x1(ClientType.IMAGE);
    }

    @Override // fc0.b
    public void x(List<fc0.a> connections) {
        gc0.a aVarI;
        fc0.a aVar = connections.get(0);
        gc0.c cVarRemove = this.f307j.remove(aVar.getDeviceIdMD5());
        if (cVarRemove == null || (aVarI = cVarRemove.i()) == null) {
            return;
        }
        if (aVar.a()) {
            aVarI.b(aVar.getDeviceIdMD5(), cVarRemove.d(), cVarRemove.h(), cVarRemove.e(), new MediaException(MediaException.CONNECTION_ERROR, "ConnectionFailure"));
        } else {
            aVarI.b(aVar.getDeviceIdMD5(), cVarRemove.d(), cVarRemove.h(), cVarRemove.e(), new Exception("ConnectionFailure"));
        }
    }

    @Override // jb0.e
    public void y(String deviceIdMD5, int connectionType) {
        if (16 == connectionType) {
            this.f299b.g(deviceIdMD5);
        }
    }

    public void y1() {
        this.f299b.m();
        Iterator<Map.Entry<String, jb0.a>> it = this.f305h.entrySet().iterator();
        while (it.hasNext()) {
            jb0.a value = it.next().getValue();
            jb0.d dVarB = value.b();
            if (dVarB != null) {
                dVarB.z();
            }
            value.c(null);
            value.d(null);
        }
        this.f305h.clear();
    }

    @Override // gc0.d
    public void z(String deviceIdMD5, int connectionType, Exception e11) {
        if (connectionType == 17) {
            gb0.c.n(deviceIdMD5, Status.unknown);
        }
        if (16 == connectionType) {
            this.f301d.b(deviceIdMD5);
        }
        gc0.c cVarRemove = this.f307j.remove(deviceIdMD5);
        if (cVarRemove != null) {
            if (cVarRemove.i() != null) {
                cVarRemove.i().b(deviceIdMD5, cVarRemove.d(), cVarRemove.h(), cVarRemove.e(), e11);
            }
            gc0.b bVarJ = cVarRemove.j();
            if (bVarJ != null) {
                bVarJ.B();
            }
            cVarRemove.b();
            cVarRemove.q(null);
            cVarRemove.r(null);
        }
    }

    public void z1(String deviceIdMD5) {
        if (deviceIdMD5 == null || TextUtils.equals(deviceIdMD5, this.f310m)) {
            return;
        }
        jb0.a aVarRemove = this.f305h.remove(deviceIdMD5);
        if (aVarRemove != null) {
            jb0.d dVarB = aVarRemove.b();
            if (dVarB != null) {
                dVarB.z();
            }
            aVarRemove.c(null);
        }
        this.f299b.n(deviceIdMD5);
        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(deviceIdMD5, StatStreamType.TALK);
        if (basicConnInfo != null) {
            basicConnInfo.setStopTime(Long.valueOf(System.currentTimeMillis()));
            basicConnInfo.setStopReason(AbstractAuthentication.cancel);
        }
    }
}
