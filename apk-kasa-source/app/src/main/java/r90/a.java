package r90;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX INFO: compiled from: CustomParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String f87773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z3.c("audio_type")
    private String f87774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z3.c("audio_file_id")
    private String f87775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z3.c(RtspHeaders.Values.MODE)
    private String f87776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z3.c("event_type")
    private int[] f87777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @z3.c("vod_time")
    private Long f87778f;

    public void a(String audioFileId) {
        this.f87775c = audioFileId;
    }

    public void b(String audioMode) {
        this.f87776d = audioMode;
    }

    public void c(String audioType) {
        this.f87774b = audioType;
    }

    public void d(String name) {
        this.f87773a = name;
    }

    public void e(Long vodTime) {
        this.f87778f = vodTime;
    }
}
