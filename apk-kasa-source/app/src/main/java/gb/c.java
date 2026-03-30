package gb;

import androidx.exifinterface.media.ExifInterface;
import androidx.work.PeriodicWorkRequest;
import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;
import com.tplink.libtpstreampreconnect.bean.KasaIotConfig;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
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
import com.tplinkra.iot.devices.lock.AbstractLock;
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

/* JADX INFO: compiled from: TPP2PStreamingClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0003EHK\u0018\u0000 !2\u00020\u0001:\u0001RB!\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010'\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J#\u0010\u000b\u001a\u00020\u0006\"\b\b\u0000\u0010\t*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0014J\u0012\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0006\u0010\u001b\u001a\u00020\u0004J\u0018\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u0006J\u0018\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\u0006J\u0006\u0010\"\u001a\u00020\u0006J\u0006\u0010#\u001a\u00020\u0006R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010;\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00107R\u0018\u0010=\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010?R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010?R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010IR\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010L¨\u0006S"}, d2 = {"Lgb/c;", "Lcom/tplinkra/camera/network/TPHttpStreamingClient;", "", "w", "", "B", "Lpf0/j;", "D", "Lcom/tplink/libtpstreampreconnect/bean/BaseConnection;", ExifInterface.GPS_DIRECTION_TRUE, "connection", "y", "(Lcom/tplink/libtpstreampreconnect/bean/BaseConnection;)V", "x", "Lcom/tplinkra/camera/network/MediaStreamResponse;", AbstractLight.connect, "close", "detect", "C", "", "getHeaders", "getUrl", "Lcom/tplinkra/iot/devices/camera/impl/StreamNetworkType;", "f", "Lcom/tplinkra/camera/network/TPStreamingContext;", "tpStreamingContext", "setTpStreamingContext", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isForce", "isPreConnect", "s", "u", "t", "z", "r", "v", "Lgb/b;", "k", "Lgb/b;", "streamConnectionCallback", "Lcom/tplinkra/iot/devices/DeviceContext;", "l", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "m", "childDeviceContext", "n", "Z", "isLiveOrVod", "", "o", "J", "p2pPreparedTimestamp", "Ljava/util/concurrent/atomic/AtomicBoolean;", "p", "Ljava/util/concurrent/atomic/AtomicBoolean;", "p2pPreparing", "q", "isP2pConnected", "isDetectConnection", "Ljava/lang/String;", "p2pIp", "", "I", "p2pPort", "p2pId", "", "Ljava/lang/Object;", AbstractLock.MODULE, "gb/c$f", "Lgb/c$f;", "liveConnectionCallback", "gb/c$g", "Lgb/c$g;", "vodConnectionCallback", "gb/c$e", "Lgb/c$e;", "doubleTalkConnectionCallback", "Lcom/tplinkra/iot/IOTContext;", "iotContext", "<init>", "(Lcom/tplinkra/camera/network/TPStreamingContext;Lcom/tplinkra/iot/IOTContext;Lgb/b;)V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends TPHttpStreamingClient {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final gb.b streamConnectionCallback;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private DeviceContext childDeviceContext;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean isLiveOrVod;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long p2pPreparedTimestamp;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean p2pPreparing;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private AtomicBoolean isP2pConnected;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private AtomicBoolean isDetectConnection;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String p2pIp;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int p2pPort;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int p2pId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final f liveConnectionCallback;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final g vodConnectionCallback;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final e doubleTalkConnectionCallback;
    private static final String A = c.class.getSimpleName();

    /* JADX INFO: compiled from: TPP2PStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"gb/c$b", "Leb0/a;", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t70.d f76530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f76531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f76532c;

        b(t70.d dVar, c cVar, boolean z11) {
            this.f76530a = dVar;
            this.f76531b = cVar;
            this.f76532c = z11;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f76530a.setIp(natBean.getIp());
            this.f76530a.setPort(natBean.getPort());
            this.f76530a.setPortId(natBean.getPortId());
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f76530a);
            this.f76531b.liveConnectionCallback.u(arrayList);
            this.f76531b.p2pPreparing.set(false);
            this.f76531b.isP2pConnected.set(true);
            com.tplink.common.j.a(c.A, "#P2P live connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f76531b).f72265b.getDeviceContext().getDeviceModel() + "; isPreConnect: " + this.f76532c + "; Success: true; port:" + this.f76530a.getPort());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            j.h(natBean, "natBean");
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f76530a);
            this.f76531b.liveConnectionCallback.q(arrayList);
            this.f76531b.p2pPreparing.set(false);
            this.f76531b.isP2pConnected.set(false);
            com.tplink.common.j.a(c.A, "#P2P live connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f76531b).f72265b.getDeviceContext().getDeviceModel() + "; isPreConnect: " + this.f76532c + "; Success: false");
        }
    }

    /* JADX INFO: renamed from: gb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPP2PStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"gb/c$c", "Leb0/a;", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0500c implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ib0.a f76533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f76534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f76535c;

        C0500c(ib0.a aVar, c cVar, boolean z11) {
            this.f76533a = aVar;
            this.f76534b = cVar;
            this.f76535c = z11;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f76533a.setIp(natBean.getIp());
            this.f76533a.setPort(natBean.getPort());
            this.f76533a.setPortId(natBean.getPortId());
            this.f76534b.doubleTalkConnectionCallback.p(this.f76533a);
            this.f76534b.p2pPreparing.set(false);
            this.f76534b.isP2pConnected.set(true);
            com.tplink.common.j.a(c.A, "#P2P speaker connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f76534b).f72265b.getDeviceContext().getDeviceModel() + "; isPreConnect: " + this.f76535c + "; Success: true; port:" + this.f76533a.getPort());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            j.h(natBean, "natBean");
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f76533a);
            this.f76534b.doubleTalkConnectionCallback.C(arrayList);
            this.f76534b.p2pPreparing.set(false);
            this.f76534b.isP2pConnected.set(false);
            com.tplink.common.j.a(c.A, "#P2P speaker connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f76534b).f72265b.getDeviceContext().getDeviceModel() + "; isPreConnect: " + this.f76535c + "; Success: false");
        }
    }

    /* JADX INFO: compiled from: TPP2PStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"gb/c$d", "Leb0/a;", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ uc0.d f76536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f76537b;

        d(uc0.d dVar, c cVar) {
            this.f76536a = dVar;
            this.f76537b = cVar;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f76536a.setIp(natBean.getIp());
            this.f76536a.setPort(natBean.getPort());
            this.f76536a.setPortId(natBean.getPortId());
            this.f76537b.vodConnectionCallback.e(this.f76536a);
            this.f76537b.p2pPreparing.set(false);
            this.f76537b.isP2pConnected.set(true);
            com.tplink.common.j.a(c.A, "#P2P vod connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f76537b).f72265b.getDeviceContext().getDeviceModel() + "; Success: true; port:" + this.f76536a.getPort());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            j.h(natBean, "natBean");
            this.f76537b.vodConnectionCallback.n(this.f76536a);
            this.f76537b.p2pPreparing.set(false);
            this.f76537b.isP2pConnected.set(false);
            com.tplink.common.j.a(c.A, "#P2P vod connect result# DeviceModel: " + ((TPHttpStreamingClient) this.f76537b).f72265b.getDeviceContext().getDeviceModel() + "; Success: false");
        }
    }

    /* JADX INFO: compiled from: TPP2PStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"gb/c$e", "Lib0/b;", "Lib0/a;", "connection", "Lpf0/j;", "p", "", "connections", "C", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements ib0.b {
        e() {
        }

        @Override // ib0.b
        public void C(List<ib0.a> list) {
            c.this.x();
        }

        @Override // ib0.b
        public void f(ib0.a aVar) {
            c.this.x();
        }

        @Override // ib0.b
        public void p(ib0.a aVar) {
            c.this.y(aVar);
        }
    }

    /* JADX INFO: compiled from: TPP2PStreamingClient.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"gb/c$f", "Lt70/e;", "", "Lt70/d;", "connections", "Lpf0/j;", "u", "q", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "r", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements t70.e {
        f() {
        }

        @Override // t70.e
        public void q(List<t70.d> list) {
            c.this.x();
        }

        @Override // t70.e
        public void r(NatBean natBean) {
            c.this.x();
        }

        @Override // t70.e
        public void u(List<t70.d> list) {
            c.this.y(list != null ? list.get(0) : null);
        }
    }

    /* JADX INFO: compiled from: TPP2PStreamingClient.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"gb/c$g", "Luc0/e;", "Luc0/d;", "connection", "Lpf0/j;", "e", "Lcom/tplink/libtpstreampreconnect/bean/NatBean;", "natBean", "l", "n", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements uc0.e {
        g() {
        }

        @Override // uc0.e
        public void e(uc0.d dVar) {
            c.this.y(dVar);
        }

        @Override // uc0.e
        public void l(NatBean natBean) {
            c.this.x();
        }

        @Override // uc0.e
        public void n(uc0.d dVar) {
            c.this.x();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TPStreamingContext tPStreamingContext, IOTContext iotContext, gb.b streamConnectionCallback) {
        super(tPStreamingContext, iotContext);
        j.h(iotContext, "iotContext");
        j.h(streamConnectionCallback, "streamConnectionCallback");
        this.streamConnectionCallback = streamConnectionCallback;
        this.isLiveOrVod = true;
        this.p2pPreparing = new AtomicBoolean(false);
        this.isP2pConnected = new AtomicBoolean(false);
        this.isDetectConnection = new AtomicBoolean(false);
        this.p2pPort = -1;
        this.p2pId = -1;
        this.lock = new Object();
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
        this.liveConnectionCallback = new f();
        this.vodConnectionCallback = new g();
        this.doubleTalkConnectionCallback = new e();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean B() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.p2pId     // Catch: java.lang.Throwable -> L18
            if (r1 < 0) goto L15
            java.lang.String r1 = r2.p2pIp     // Catch: java.lang.Throwable -> L18
            boolean r1 = com.tplinkra.common.utils.TextUtils.a(r1)     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L15
            int r1 = r2.p2pPort     // Catch: java.lang.Throwable -> L18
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
        throw new UnsupportedOperationException("Method not decompiled: gb.c.B():boolean");
    }

    private final void D() {
        this.p2pPreparedTimestamp = System.currentTimeMillis();
    }

    private final String w() {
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
    public final void x() {
        this.p2pPreparing.set(false);
        this.isP2pConnected.set(false);
        gb.b bVar = this.streamConnectionCallback;
        TPStreamingContext tpStreamingContext = this.f72264a;
        j.g(tpStreamingContext, "tpStreamingContext");
        IOTContext iotContext = this.f72265b;
        j.g(iotContext, "iotContext");
        bVar.a(tpStreamingContext, iotContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends BaseConnection> void y(T connection) {
        int portId;
        String ip2;
        synchronized (this.lock) {
            if (connection != null) {
                try {
                    portId = connection.getPortId();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                portId = -1;
            }
            this.p2pId = portId;
            if (connection == null || (ip2 = connection.getIp()) == null) {
                ip2 = "";
            }
            this.p2pIp = ip2;
            this.p2pPort = connection != null ? connection.getPort() : -1;
            pf0.j jVar = pf0.j.f86523a;
        }
        this.p2pPreparing.set(false);
        this.isP2pConnected.set(true);
        this.p2pPreparedTimestamp = System.currentTimeMillis();
    }

    public final boolean A() {
        return this.isP2pConnected.get() && System.currentTimeMillis() - this.p2pPreparedTimestamp <= PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
    }

    public final void C(boolean z11) {
        this.isDetectConnection.set(z11);
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public void close() {
        super.close();
        if (!this.isDetectConnection.get()) {
            com.tplink.common.j.a(A, "closeP2P " + this.p2pId);
            r();
            return;
        }
        if (this.isP2pConnected.get() && B()) {
            com.tplink.common.j.a(A, "updateP2PPreparedTime " + System.currentTimeMillis() + ", p2pId: " + this.p2pId);
            D();
        }
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() throws InterruptedException {
        MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("Unable to connect"), f());
        if (!A()) {
            while (!this.isP2pConnected.get()) {
                if (this.f72264a.getStreamType() == StreamType.SPEAKER) {
                    t(true, false);
                } else if (this.isLiveOrVod) {
                    s(true, false);
                } else {
                    u();
                }
                while (this.p2pPreparing.get()) {
                    Thread.sleep(200L);
                }
                if (!this.isP2pConnected.get()) {
                    return mediaStreamResponse;
                }
            }
        }
        if (getUrl().length() > 0) {
            mediaStreamResponse = super.connect();
            j.g(mediaStreamResponse, "super.connect()");
        }
        com.tplink.common.j.a(A, "stream connect result:" + mediaStreamResponse.getResponseStatus());
        if (mediaStreamResponse.getResponseStatus() == IOTResponseStatus.SUCCESS) {
            this.p2pPreparedTimestamp = System.currentTimeMillis();
        }
        return mediaStreamResponse;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.P2P;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        d(map, this.deviceContext);
        if (this.f72264a.getStreamType() == StreamType.SPEAKER) {
            map.put("Host", this.p2pIp + ':' + this.p2pPort);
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
        String str2 = this.p2pIp;
        if ((str2 == null || str2.length() == 0) || this.p2pPort <= 0) {
            return "";
        }
        StreamType streamType = this.f72264a.getStreamType();
        StreamType streamType2 = StreamType.SPEAKER;
        String str3 = SSLClient.HTTPS_PREFIX;
        if (streamType == streamType2) {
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
                str3 = SSLClient.HTTP_PREFIX;
            }
        } else {
            TPStreamingContext tPStreamingContext2 = this.f72264a;
            if (org.apache.commons.lang.b.d(tPStreamingContext2 != null ? Boolean.valueOf(tPStreamingContext2.d()) : null) && this.isLiveOrVod) {
                str = "/https/stream/mixed";
            } else if (this.isLiveOrVod) {
                str = "/stream/mixed";
                str3 = SSLClient.HTTP_PREFIX;
            } else {
                str = "/vod/data/mixstream";
            }
        }
        StringBuilder sb2 = new StringBuilder(str3 + this.p2pIp + ':' + this.p2pPort + str);
        String strW = w();
        if (strW.length() > 0) {
            sb2.append("?");
            sb2.append(strW);
        }
        String string = sb2.toString();
        j.g(string, "urlBuilder.toString()");
        return string;
    }

    public final void r() {
        v();
        this.p2pPreparedTimestamp = 0L;
        this.p2pPreparing.set(false);
        this.isP2pConnected.set(false);
        synchronized (this.lock) {
            this.p2pId = -1;
            this.p2pIp = "";
            this.p2pPort = -1;
            pf0.j jVar = pf0.j.f86523a;
        }
    }

    public final void s(boolean z11, boolean z12) {
        if (A() || this.p2pPreparing.get()) {
            com.tplink.common.j.a(A, "P2P skip connect, isP2pPrepared:" + A() + ", p2pPreparing:" + this.p2pPreparing.get());
            return;
        }
        this.p2pPreparing.set(true);
        this.isP2pConnected.set(false);
        com.tplink.common.j.a(A, "P2P live connecting... DeviceModel:" + this.f72265b.getDeviceContext().getDeviceModel());
        String deviceId = this.f72265b.getDeviceContext().getDeviceId();
        j.g(deviceId, "iotContext.deviceContext.deviceId");
        t70.d dVar = new t70.d(a30.g.a(deviceId), 16, 1, DeviceModel.fromValue(this.f72265b.getDeviceContext().getDeviceModel()));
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
        dVar.setKasaIotConfig(kasaIotConfig);
        db0.a.d().a(dVar, new b(dVar, this, z12));
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public void setTpStreamingContext(TPStreamingContext tPStreamingContext) {
        super.setTpStreamingContext(tPStreamingContext);
    }

    public final void t(boolean z11, boolean z12) {
        if (!z11 && (A() || this.p2pPreparing.get())) {
            com.tplink.common.j.a(A, "P2P Speaker skip connect, isP2pPrepared:" + A() + ", p2pPreparing:" + this.p2pPreparing.get());
            return;
        }
        this.p2pPreparing.set(true);
        this.isP2pConnected.set(false);
        com.tplink.common.j.a(A, "P2P Speaker connecting... DeviceModel:" + this.f72265b.getDeviceContext().getDeviceModel());
        String deviceId = this.f72265b.getDeviceContext().getDeviceId();
        j.g(deviceId, "iotContext.deviceContext.deviceId");
        ib0.a aVar = new ib0.a(a30.g.a(deviceId), DeviceModel.fromValue(this.f72265b.getDeviceContext().getDeviceModel()));
        aVar.setKasaDeviceConnection(true);
        aVar.setConnectionType(16);
        Boolean supportFullDuplexAudio = this.f72265b.getDeviceContext().getDeviceNewFeature().getSupportFullDuplexAudio();
        j.g(supportFullDuplexAudio, "iotContext.deviceContext…re.supportFullDuplexAudio");
        aVar.setTalkMode(supportFullDuplexAudio.booleanValue() ? TalkMode.AEC : TalkMode.HALP_DUPLEX);
        KasaIotConfig kasaIotConfig = new KasaIotConfig();
        kasaIotConfig.setAppVersion(this.f72265b.getUserContext().getApp().getAppVersion());
        kasaIotConfig.setAppTerminalID(this.f72265b.getUserContext().getTerminalId());
        kasaIotConfig.setAccountUsername(this.f72265b.getUserContext().getEmail());
        kasaIotConfig.setAccountToken(this.f72265b.getUserContext().getAccountToken());
        kasaIotConfig.setDeviceId(this.f72265b.getDeviceContext().getDeviceId());
        kasaIotConfig.setMacAddress(this.f72265b.getDeviceContext().getDeviceAddress());
        kasaIotConfig.setServerUrl(this.f72265b.getDeviceContext().getAppServerUrl());
        kasaIotConfig.setAppServerUrl(this.f72265b.getDeviceContext().getAppServerUrl());
        aVar.setKasaIotConfig(kasaIotConfig);
        db0.a.d().a(aVar, new C0500c(aVar, this, z12));
    }

    public final void u() {
        if (A() || this.p2pPreparing.get()) {
            com.tplink.common.j.a(A, "P2P skip connect, isP2pPrepared:" + A() + ", p2pPreparing:" + this.p2pPreparing.get());
            return;
        }
        this.p2pPreparing.set(true);
        this.isP2pConnected.set(false);
        com.tplink.common.j.a(A, "P2P vod connecting... DeviceModel:" + this.f72265b.getDeviceContext().getDeviceModel());
        String deviceId = this.f72265b.getDeviceContext().getDeviceId();
        j.g(deviceId, "iotContext.deviceContext.deviceId");
        uc0.d dVar = new uc0.d(a30.g.a(deviceId), DeviceModel.fromValue(this.f72265b.getDeviceContext().getDeviceModel()));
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
        dVar.setKasaIotConfig(kasaIotConfig);
        db0.a.d().a(dVar, new d(dVar, this));
    }

    public final void v() {
        db0.a.d().b(this.p2pId, null);
    }

    public final void z() {
        synchronized (this.lock) {
            this.p2pIp = "";
            this.p2pPort = -1;
            pf0.j jVar = pf0.j.f86523a;
        }
    }
}
