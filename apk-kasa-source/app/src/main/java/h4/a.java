package h4;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final GmsLogger f77031c = new GmsLogger("StreamingFormatChecker", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList<Long> f77032a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f77033b = -1;

    @KeepForSdk
    public void a(g4.a aVar) {
        if (aVar.d() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f77032a.add(Long.valueOf(jElapsedRealtime));
        if (this.f77032a.size() > 5) {
            this.f77032a.removeFirst();
        }
        if (this.f77032a.size() != 5 || jElapsedRealtime - this.f77032a.peekFirst().longValue() >= 5000) {
            return;
        }
        long j11 = this.f77033b;
        if (j11 == -1 || jElapsedRealtime - j11 >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f77033b = jElapsedRealtime;
            f77031c.w("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
