package t90;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;

/* JADX INFO: compiled from: SubDevRequestData.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z3.c("deviceId")
    private String f90021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z3.c("relay_server")
    private String f90022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z3.c("stream_type")
    private int f90023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z3.c("start_time")
    private String f90024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z3.c("event_type")
    private List<Integer> f90025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @z3.c(RtspHeaders.Values.MODE)
    private String f90026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @z3.c("playerId")
    private String f90027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @z3.c("resolution")
    private String f90028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z3.c("audio_type")
    private String f90029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String f90030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @z3.c("audio_file_id")
    private String f90031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @z3.c("pre_connection")
    private Integer f90032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @z3.c("token")
    private String f90033m;

    public void a(String audioID) {
        this.f90031k = audioID;
    }

    public void b(String audioType) {
        this.f90029i = audioType;
    }

    public void c(String deviceId) {
        this.f90021a = deviceId;
    }

    public void d(List<Integer> eventType) {
        this.f90025e = eventType;
    }

    public void e(String mode) {
        this.f90026f = mode;
    }

    public void f(String name) {
        this.f90030j = name;
    }

    public void g(String playerId) {
        this.f90027g = playerId;
    }

    public void h(int preConnection) {
        this.f90032l = Integer.valueOf(preConnection);
    }

    public void i(String relayServer) {
        this.f90022b = relayServer;
    }

    public void j(String resolution) {
        this.f90028h = resolution;
    }

    public void k(String startTime) {
        this.f90024d = startTime;
    }

    public void l(int streamType) {
        this.f90023c = streamType;
    }

    public void m(String token) {
        this.f90033m = token;
    }
}
