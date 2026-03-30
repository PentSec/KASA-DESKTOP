package db;

import a30.g;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;
import com.tplink.libtpstreampreconnect.bean.KasaIotConfig;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPHttpStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.FrameType;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import com.tplinkra.iot.devices.light.AbstractLight;
import com.tplinkra.iot.exceptions.GeneralException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: TPProxyLocalStreamingClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002IL\u0018\u0000 \r2\u00020\u00012\u00020\u0002:\u0001SB!\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010P\u001a\u00020O\u0012\u0006\u0010.\u001a\u00020+¢\u0006\u0004\bQ\u0010RJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J#\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\n*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\u0012\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0006\u0010\u001d\u001a\u00020\u0007J\u0006\u0010\u001e\u001a\u00020\fJ\u0006\u0010\u001f\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\fJ\u0006\u0010!\u001a\u00020\fJ\u0006\u0010\"\u001a\u00020\u0007J\u0006\u0010#\u001a\u00020\fJ\u0006\u0010$\u001a\u00020\fJ$\u0010*\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\n\u0010)\u001a\u00060'j\u0002`(H\u0016R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010>\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00106R\u0018\u0010A\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010@R\u0016\u0010C\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010BR\u0016\u0010D\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010BR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010FR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010FR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010M¨\u0006T"}, d2 = {"Ldb/c;", "Lcom/tplinkra/camera/network/TPHttpStreamingClient;", "Lo90/a;", "", "w", "", "x", "", "C", "Lcom/tplink/libtpstreampreconnect/bean/BaseConnection;", ExifInterface.GPS_DIRECTION_TRUE, "connection", "Lpf0/j;", "z", "(Lcom/tplink/libtpstreampreconnect/bean/BaseConnection;)V", "errorCode", "y", "q", "Lcom/tplinkra/camera/network/MediaStreamResponse;", AbstractLight.connect, "close", "", "getHeaders", "getUrl", "Lcom/tplinkra/iot/devices/camera/impl/StreamNetworkType;", "f", "Lcom/tplinkra/camera/network/TPStreamingContext;", "tpStreamingContext", "setTpStreamingContext", "B", "v", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "s", "t", "D", "r", "u", "opid", "status", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "c", "Ldb/b;", "k", "Ldb/b;", "proxyConnectionCallback", "Lcom/tplinkra/iot/devices/DeviceContext;", "l", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "m", "childDeviceContext", "n", "Z", "isLiveOrVod", "Ljava/util/concurrent/atomic/AtomicBoolean;", "o", "Ljava/util/concurrent/atomic/AtomicBoolean;", "proxyPreparing", "p", "proxyConnected", "isProxyWorking", "isConnectError", "Ljava/lang/String;", "proxyIp", "I", "proxyPort", "proxyId", "", "Ljava/lang/Object;", "natLock", "connectLock", "db/c$d", "Ldb/c$d;", "liveConnectionCallback", "db/c$e", "Ldb/c$e;", "vodConnectionCallback", "Lcom/tplinkra/iot/IOTContext;", "iotContext", "<init>", "(Lcom/tplinkra/camera/network/TPStreamingContext;Lcom/tplinkra/iot/IOTContext;Ldb/b;)V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends TPHttpStreamingClient implements o90.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final db.b proxyConnectionCallback;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private DeviceContext childDeviceContext;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean isLiveOrVod;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean proxyPreparing;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private AtomicBoolean proxyConnected;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isProxyWorking;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isConnectError;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String proxyIp;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int proxyPort;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int proxyId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Object natLock;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Object connectLock;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final d liveConnectionCallback;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final e vodConnectionCallback;
    private static final String A = c.class.getSimpleName();

    /* JADX INFO: compiled from: TPProxyLocalStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"db/c$b", "Leb0/a;", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t70.d f74579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f74580b;

        b(t70.d dVar, c cVar) {
            this.f74579a = dVar;
            this.f74580b = cVar;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f74579a.setIp(natBean.getIp());
            this.f74579a.setPort(natBean.getPort());
            this.f74579a.setPortId(natBean.getPortId());
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f74579a);
            this.f74580b.liveConnectionCallback.u(arrayList);
            this.f74580b.proxyPreparing.set(false);
            this.f74580b.proxyConnected.set(true);
            com.tplink.common.j.a(c.A, "#Local Proxy live connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f74580b).f72265b.getDeviceContext().getDeviceModel() + "; isPreConnect: true; Success: true; port:" + this.f74579a.getPort());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f74580b.liveConnectionCallback.r(natBean);
            this.f74580b.proxyPreparing.set(false);
            this.f74580b.proxyConnected.set(false);
            com.tplink.common.j.a(c.A, "#Local Proxy live connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f74580b).f72265b.getDeviceContext().getDeviceModel() + "; isPreConnect: true; Success: false");
        }
    }

    /* JADX INFO: renamed from: db.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPProxyLocalStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"db/c$c", "Leb0/a;", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0444c implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ uc0.d f74581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f74582b;

        C0444c(uc0.d dVar, c cVar) {
            this.f74581a = dVar;
            this.f74582b = cVar;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f74581a.setIp(natBean.getIp());
            this.f74581a.setPort(natBean.getPort());
            this.f74581a.setPortId(natBean.getPortId());
            this.f74582b.vodConnectionCallback.e(this.f74581a);
            this.f74582b.proxyPreparing.set(false);
            this.f74582b.proxyConnected.set(true);
            com.tplink.common.j.a(c.A, "#Local Proxy vod connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f74582b).f72265b.getDeviceContext().getDeviceModel() + "; Success: true; port:" + this.f74581a.getPort());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f74582b.vodConnectionCallback.l(natBean);
            this.f74582b.proxyPreparing.set(false);
            this.f74582b.proxyConnected.set(false);
            com.tplink.common.j.a(c.A, "#Local Proxy vod connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f74582b).f72265b.getDeviceContext().getDeviceModel() + "; Success: false");
        }
    }

    /* JADX INFO: compiled from: TPProxyLocalStreamingClient.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"db/c$d", "Lt70/e;", "", "Lt70/d;", "connections", "Lpf0/j;", "u", "q", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "r", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements t70.e {
        d() {
        }

        @Override // t70.e
        public void q(List<t70.d> list) {
            c.this.y(-1);
        }

        @Override // t70.e
        public void r(NatBean natBean) {
            if (natBean != null) {
                c.this.y(natBean.getErrorCode());
            }
        }

        @Override // t70.e
        public void u(List<t70.d> list) {
            c.this.z(list != null ? list.get(0) : null);
        }
    }

    /* JADX INFO: compiled from: TPProxyLocalStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"db/c$e", "Luc0/e;", "Luc0/d;", "connection", "Lpf0/j;", "e", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "l", "n", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements uc0.e {
        e() {
        }

        @Override // uc0.e
        public void e(uc0.d dVar) {
            c.this.z(dVar);
        }

        @Override // uc0.e
        public void l(NatBean natBean) {
            if (natBean != null) {
                c.this.y(natBean.getErrorCode());
            }
        }

        @Override // uc0.e
        public void n(uc0.d dVar) {
            c.this.y(-1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TPStreamingContext tPStreamingContext, IOTContext iotContext, db.b proxyConnectionCallback) {
        super(tPStreamingContext, iotContext);
        j.h(iotContext, "iotContext");
        j.h(proxyConnectionCallback, "proxyConnectionCallback");
        this.proxyConnectionCallback = proxyConnectionCallback;
        this.isLiveOrVod = true;
        this.proxyPreparing = new AtomicBoolean(false);
        this.proxyConnected = new AtomicBoolean(false);
        this.proxyPort = -1;
        this.proxyId = -1;
        this.natLock = new Object();
        this.connectLock = new Object();
        DeviceContext deviceContext = iotContext.getDeviceContext();
        j.g(deviceContext, "iotContext.deviceContext");
        this.deviceContext = deviceContext;
        if (DeviceFactory.isClassBChildDevice(this.f72265b.getDeviceContext())) {
            DeviceContext deviceContext2 = this.deviceContext;
            this.childDeviceContext = deviceContext2;
            if (deviceContext2.getParentDeviceContext() != null) {
                DeviceContext parentDeviceContext = this.deviceContext.getParentDeviceContext();
                j.g(parentDeviceContext, "deviceContext.parentDeviceContext");
                this.deviceContext = parentDeviceContext;
            }
        }
        this.isLiveOrVod = (tPStreamingContext != null ? tPStreamingContext.getStreamType() : null) != StreamType.VIDEO_ON_DEMAND;
        this.liveConnectionCallback = new d();
        this.vodConnectionCallback = new e();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean C() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.natLock
            monitor-enter(r0)
            int r1 = r2.proxyId     // Catch: java.lang.Throwable -> L18
            if (r1 < 0) goto L15
            java.lang.String r1 = r2.proxyIp     // Catch: java.lang.Throwable -> L18
            boolean r1 = com.tplinkra.common.utils.TextUtils.a(r1)     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L15
            int r1 = r2.proxyPort     // Catch: java.lang.Throwable -> L18
            if (r1 <= 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            monitor-exit(r0)
            return r1
        L18:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: db.c.C():boolean");
    }

    private final void q() {
        com.tplink.common.j.a(A, "check connection, isProxyWorking: " + this.isProxyWorking);
        if (D() || A()) {
            return;
        }
        close();
    }

    private final int w() {
        if (StreamType.SPEAKER == this.f72264a.getStreamType()) {
            return 18443;
        }
        return StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType() ? 17443 : 19443;
    }

    private final String x() {
        StringBuilder sb2 = new StringBuilder();
        DeviceContext deviceContext = this.childDeviceContext;
        if (deviceContext != null && DeviceFactory.isClassBChildDevice(deviceContext)) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("deviceId=");
            sb2.append(deviceContext.getDeviceId());
        }
        if (this.f72264a.getStreamType() == StreamType.SPEAKER) {
            String playerId = getStreamingContext().getPlayerId();
            j.g(playerId, "playerId");
            if (playerId.length() > 0) {
                sb2.append("&playerId=");
                sb2.append(playerId);
            }
        } else {
            if (!TextUtils.a(this.f72264a.getVideo())) {
                sb2.append("video=");
                sb2.append(this.f72264a.getVideo());
            }
            VideoResolution resolution = this.f72264a.getResolution();
            if (resolution != null) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append("resolution=");
                sb2.append(resolution.getValue());
            }
            String audio = this.f72264a.getAudio();
            j.g(audio, "tpStreamingContext.audio");
            if (audio.length() > 0) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append("audio=");
                sb2.append(this.f72264a.getAudio());
            }
            if (!this.isLiveOrVod) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append("start_time=");
                sb2.append(this.f72264a.getCvrStartTime() / ((long) 1000));
            }
        }
        String string = sb2.toString();
        j.g(string, "parameterBuilder.toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(int i11) {
        this.proxyPreparing.set(false);
        this.proxyConnected.set(false);
        if (503 != i11) {
            db.b bVar = this.proxyConnectionCallback;
            TPStreamingContext tpStreamingContext = this.f72264a;
            j.g(tpStreamingContext, "tpStreamingContext");
            IOTContext iotContext = this.f72265b;
            j.g(iotContext, "iotContext");
            bVar.b(tpStreamingContext, iotContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends BaseConnection> void z(T connection) {
        int portId;
        String ip2;
        synchronized (this.natLock) {
            if (connection != null) {
                try {
                    portId = connection.getPortId();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                portId = -1;
            }
            this.proxyId = portId;
            if (connection == null || (ip2 = connection.getIp()) == null) {
                ip2 = "";
            }
            this.proxyIp = ip2;
            this.proxyPort = connection != null ? connection.getPort() : -1;
            pf0.j jVar = pf0.j.f86523a;
        }
        this.proxyPreparing.set(false);
        this.proxyConnected.set(true);
        if (this.proxyId >= 0) {
            db0.a.d().e(this.proxyId, this);
        }
    }

    public final boolean A() {
        return this.proxyConnected.get() && C() && db0.a.d().c(this.proxyId) >= 0;
    }

    public final boolean B() {
        return this.proxyPreparing.get();
    }

    public final boolean D() {
        boolean z11;
        synchronized (this.connectLock) {
            z11 = this.isProxyWorking;
        }
        return z11;
    }

    @Override // o90.a
    public void c(int i11, int i12, Exception e11) {
        j.h(e11, "e");
        com.tplink.common.j.a(A, "onConnStatus: " + i12 + ", error: " + e11);
        if (i11 < 0 || i11 != this.proxyId || i12 >= 0) {
            return;
        }
        q();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public void close() {
        super.close();
        com.tplink.common.j.a(A, "closeP2P " + this.proxyId);
        r();
        if (!this.isConnectError) {
            db.b bVar = this.proxyConnectionCallback;
            TPStreamingContext tpStreamingContext = this.f72264a;
            j.g(tpStreamingContext, "tpStreamingContext");
            IOTContext iotContext = this.f72265b;
            j.g(iotContext, "iotContext");
            bVar.a(tpStreamingContext, iotContext);
        }
        this.isConnectError = false;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() {
        MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("Unable to connect"), f());
        if (!this.proxyConnected.get()) {
            return mediaStreamResponse;
        }
        synchronized (this.connectLock) {
            this.isProxyWorking = true;
            if (getUrl().length() > 0) {
                mediaStreamResponse = super.connect();
                j.g(mediaStreamResponse, "super.connect()");
            }
            com.tplink.common.j.a(A, "stream connect result:" + mediaStreamResponse.getResponseStatus());
            if (mediaStreamResponse.getResponseStatus() != IOTResponseStatus.SUCCESS) {
                this.isProxyWorking = false;
                this.isConnectError = true;
            }
            pf0.j jVar = pf0.j.f86523a;
        }
        return mediaStreamResponse;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.PROXY_LOCAL;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        d(map, this.deviceContext);
        if (this.f72264a.getStreamType() == StreamType.SPEAKER) {
            map.put("Host", this.proxyIp + ':' + this.proxyPort);
            map.put("X-APP-ID", "SASDFJKLWEIO12378945");
            map.put("Content-Type", "multipart/x-mixed-replace;boundary=audio-boundary--");
        } else {
            if (this.f72264a.getFrameType() == FrameType.IFRAME) {
                map.put("streamType", "I-Frame");
            }
            if (!this.isLiveOrVod) {
                String playerId = this.f72264a.getPlayerId();
                j.g(playerId, "tpStreamingContext.playerId");
                map.put("X-PLAYER-ID", playerId);
            }
        }
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public String getUrl() {
        String str;
        String str2 = this.proxyIp;
        if ((str2 == null || str2.length() == 0) || this.proxyPort <= 0) {
            return "";
        }
        if (this.f72264a.getStreamType() == StreamType.SPEAKER) {
            TPStreamingContext tPStreamingContext = this.f72264a;
            if (org.apache.commons.lang.b.d(tPStreamingContext != null ? Boolean.valueOf(tPStreamingContext.d()) : null)) {
                p pVar = p.f81172a;
                Locale locale = Locale.US;
                String audio = this.f72264a.getAudio();
                j.g(audio, "tpStreamingContext.audio");
                String lowerCase = audio.toLowerCase();
                j.g(lowerCase, "this as java.lang.String).toLowerCase()");
                str = String.format(locale, "/https/speaker/audio/%sblock", Arrays.copyOf(new Object[]{lowerCase}, 1));
                j.g(str, "format(locale, format, *args)");
            } else {
                p pVar2 = p.f81172a;
                Locale locale2 = Locale.US;
                String audio2 = this.f72264a.getAudio();
                j.g(audio2, "tpStreamingContext.audio");
                String lowerCase2 = audio2.toLowerCase();
                j.g(lowerCase2, "this as java.lang.String).toLowerCase()");
                str = String.format(locale2, "/speaker/audio/%sblock", Arrays.copyOf(new Object[]{lowerCase2}, 1));
                j.g(str, "format(locale, format, *args)");
            }
        } else {
            TPStreamingContext tPStreamingContext2 = this.f72264a;
            str = (org.apache.commons.lang.b.d(tPStreamingContext2 != null ? Boolean.valueOf(tPStreamingContext2.d()) : null) && this.isLiveOrVod) ? "/https/stream/mixed" : !this.isLiveOrVod ? "/vod/data/mixstream" : "/stream/mixed";
        }
        StringBuilder sb2 = new StringBuilder(SSLClient.HTTP_PREFIX + this.proxyIp + ':' + this.proxyPort + str);
        String strX = x();
        if (strX.length() > 0) {
            sb2.append("?");
            sb2.append(strX);
        }
        String string = sb2.toString();
        j.g(string, "urlBuilder.toString()");
        return string;
    }

    public final void r() {
        u();
        this.proxyPreparing.set(false);
        this.proxyConnected.set(false);
        synchronized (this.connectLock) {
            this.isProxyWorking = false;
            pf0.j jVar = pf0.j.f86523a;
        }
        synchronized (this.natLock) {
            this.proxyId = -1;
            this.proxyIp = "";
            this.proxyPort = -1;
        }
    }

    public final void s() {
        if (this.proxyConnected.get() || this.proxyPreparing.get()) {
            com.tplink.common.j.a(A, "proxy skip connect, proxyConnected:" + this.proxyConnected.get() + ", proxyPreparing:" + this.proxyPreparing.get());
            return;
        }
        this.proxyPreparing.set(true);
        this.proxyConnected.set(false);
        com.tplink.common.j.a(A, "Local Proxy live connecting... DeviceModel:" + this.f72265b.getDeviceContext().getDeviceModel());
        String deviceId = this.f72265b.getDeviceContext().getDeviceId();
        j.g(deviceId, "iotContext.deviceContext.deviceId");
        t70.d dVar = new t70.d(g.a(deviceId), 16, 1, DeviceModel.fromValue(this.f72265b.getDeviceContext().getDeviceModel()));
        dVar.setKasaDeviceConnection(true);
        KasaIotConfig kasaIotConfig = new KasaIotConfig();
        kasaIotConfig.setAppVersion(this.f72265b.getUserContext().getApp().getAppVersion());
        kasaIotConfig.setAppTerminalID(this.f72265b.getUserContext().getTerminalId());
        kasaIotConfig.setAccountUsername(this.f72265b.getUserContext().getEmail());
        kasaIotConfig.setAccountToken(this.f72265b.getUserContext().getAccountToken());
        kasaIotConfig.setDeviceId(this.f72265b.getDeviceContext().getDeviceId());
        kasaIotConfig.setMacAddress(this.f72265b.getDeviceContext().getDeviceAddress());
        kasaIotConfig.setServerUrl(this.f72265b.getDeviceContext().getAppServerUrl());
        kasaIotConfig.setAppServerUrl(this.f72265b.getDeviceContext().getAppServerUrl());
        kasaIotConfig.setLocalProxy(true);
        kasaIotConfig.setAuthorization(e(this.f72265b.getDeviceContext()));
        kasaIotConfig.setHostIP(this.deviceContext.getIPAddress());
        kasaIotConfig.setPort(w());
        dVar.setKasaIotConfig(kasaIotConfig);
        db0.a.d().a(dVar, new b(dVar, this));
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public void setTpStreamingContext(TPStreamingContext tPStreamingContext) {
        super.setTpStreamingContext(tPStreamingContext);
    }

    public final void t() {
        if (this.proxyConnected.get() || this.proxyPreparing.get()) {
            com.tplink.common.j.a(A, "Proxy skip connect, proxyConnected:" + this.proxyConnected.get() + ", proxyPreparing:" + this.proxyPreparing.get());
            return;
        }
        this.proxyPreparing.set(true);
        this.proxyConnected.set(false);
        com.tplink.common.j.a(A, "Proxy vod connecting... DeviceModel:" + this.f72265b.getDeviceContext().getDeviceModel());
        String deviceId = this.f72265b.getDeviceContext().getDeviceId();
        j.g(deviceId, "iotContext.deviceContext.deviceId");
        uc0.d dVar = new uc0.d(g.a(deviceId), DeviceModel.fromValue(this.f72265b.getDeviceContext().getDeviceModel()));
        dVar.setKasaDeviceConnection(true);
        dVar.setConnectionType(16);
        dVar.setBitStreamType(BitStreamType.MAIN_HD);
        dVar.setStartTime(getStreamingContext().getCvrStartTime() / ((long) 1000));
        dVar.setEndTime(0L);
        KasaIotConfig kasaIotConfig = new KasaIotConfig();
        kasaIotConfig.setAppVersion(this.f72265b.getUserContext().getApp().getAppVersion());
        kasaIotConfig.setAppTerminalID(this.f72265b.getUserContext().getTerminalId());
        kasaIotConfig.setAccountUsername(this.f72265b.getUserContext().getEmail());
        kasaIotConfig.setAccountToken(this.f72265b.getUserContext().getAccountToken());
        kasaIotConfig.setDeviceId(this.f72265b.getDeviceContext().getDeviceId());
        kasaIotConfig.setMacAddress(this.f72265b.getDeviceContext().getDeviceAddress());
        kasaIotConfig.setServerUrl(this.f72265b.getDeviceContext().getAppServerUrl());
        kasaIotConfig.setAppServerUrl(this.f72265b.getDeviceContext().getAppServerUrl());
        kasaIotConfig.setLocalProxy(true);
        kasaIotConfig.setAuthorization(e(this.f72265b.getDeviceContext()));
        kasaIotConfig.setHostIP(this.deviceContext.getIPAddress());
        kasaIotConfig.setPort(w());
        dVar.setKasaIotConfig(kasaIotConfig);
        db0.a.d().a(dVar, new C0444c(dVar, this));
    }

    public final void u() {
        db0.a.d().b(this.proxyId, null);
    }

    public final void v() {
        this.proxyConnected.set(false);
    }
}
