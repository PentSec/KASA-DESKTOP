package ii;

import androidx.annotation.NonNull;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MediaBufferQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public class g<T extends MediaData> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<T> f78351g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f78352h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78345a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean[] f78346b = new boolean[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f78347c = new long[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f78348d = new long[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long[] f78349e = new long[2];

    public g(int i11) {
        this.f78350f = i11;
    }

    private void b(T t11) {
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= this.f78351g.size()) {
                break;
            }
            if (t11.getPtsUs() < this.f78351g.get(i11).getPtsUs()) {
                this.f78351g.add(i11, t11);
                z11 = true;
                break;
            }
            i11++;
        }
        if (!z11) {
            this.f78351g.add(t11);
        }
        if (this.f78351g.size() > this.f78350f) {
            this.f78345a = true;
        }
    }

    private void d() {
        this.f78351g.clear();
        this.f78345a = false;
        Arrays.fill(this.f78346b, false);
        Arrays.fill(this.f78347c, 0L);
        Arrays.fill(this.f78348d, 0L);
        Arrays.fill(this.f78349e, 0L);
    }

    public void a() {
        synchronized (this.f78352h) {
            d();
        }
    }

    public void c(@NonNull T t11) {
        synchronized (this.f78352h) {
            if (MediaDataFormat.VIDEO_H264 == t11.getMediaDataFormat()) {
                long jAbs = Math.abs(t11.getPtsUs() - this.f78349e[0]);
                if (this.f78349e[0] > 0 && jAbs > 1000000) {
                    this.f78346b[0] = true;
                }
                if (!this.f78345a && this.f78346b[0]) {
                    d();
                    return;
                }
                boolean[] zArr = this.f78346b;
                if (zArr[0]) {
                    zArr[0] = false;
                    this.f78347c[0] = t11.getPtsUs() - this.f78348d[0];
                }
                this.f78349e[0] = t11.getPtsUs();
                t11.setPtsUs(t11.getPtsUs() - this.f78347c[0]);
                this.f78348d[0] = t11.getPtsUs();
                b(t11);
            } else {
                long jAbs2 = Math.abs(t11.getPtsUs() - this.f78349e[1]);
                if (this.f78349e[1] > 0 && jAbs2 > 1000000) {
                    this.f78346b[1] = true;
                }
                if (!this.f78345a && this.f78346b[1]) {
                    d();
                    return;
                }
                boolean[] zArr2 = this.f78346b;
                if (zArr2[1]) {
                    zArr2[1] = false;
                    this.f78347c[1] = t11.getPtsUs() - this.f78348d[1];
                }
                this.f78349e[1] = t11.getPtsUs();
                t11.setPtsUs(t11.getPtsUs() - this.f78347c[1]);
                this.f78348d[1] = t11.getPtsUs();
                b(t11);
            }
        }
    }

    public T e() {
        synchronized (this.f78352h) {
            if (this.f78351g.size() > (this.f78345a ? 0 : this.f78350f)) {
                return this.f78351g.remove(0);
            }
            return null;
        }
    }
}
