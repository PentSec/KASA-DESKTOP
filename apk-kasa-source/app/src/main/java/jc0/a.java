package jc0;

import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;

/* JADX INFO: compiled from: StreamEncodeWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements lc0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private nc0.b f79949a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f79950b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private lc0.b f79951c;

    private StreamMediaData d(AudioFrame frame) {
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.format = DataFormat.AUDIO_MP2T;
        streamMediaData.mimeType = MediaMimeType.AUDIO_RAW;
        streamMediaData.samplesRate = frame.getSampleFrequency();
        streamMediaData.channels = 1;
        streamMediaData.rawData = frame.getRaw();
        streamMediaData.playTimeMs = frame.getTimestamp();
        streamMediaData.ptsUs = frame.getPtsUs();
        streamMediaData.dtsUs = frame.getPtsUs();
        return streamMediaData;
    }

    private boolean i() {
        lc0.b bVar = this.f79951c;
        return bVar == null || bVar.h();
    }

    public void a() {
        synchronized (this.f79950b) {
            if (this.f79949a != null) {
                if (!i() && !this.f79949a.c()) {
                    this.f79949a.destroy();
                    b bVar = new b(1, 1);
                    this.f79949a = bVar;
                    bVar.j(this);
                } else if (i() && this.f79949a.c()) {
                    this.f79949a.destroy();
                    b bVar2 = new b(1, 0);
                    this.f79949a = bVar2;
                    bVar2.j(this);
                }
            }
        }
    }

    @Override // lc0.a
    public void b(String timestamp, String filePath) {
        lc0.b bVar = this.f79951c;
        if (bVar != null) {
            bVar.b(timestamp, filePath);
        }
    }

    public void c() {
        synchronized (this.f79950b) {
            nc0.b bVar = this.f79949a;
            if (bVar != null) {
                bVar.destroy();
                this.f79949a = null;
            }
        }
    }

    @Override // lc0.a
    public void e(int errorCode, String timestamp, String filePath) {
        lc0.b bVar = this.f79951c;
        if (bVar != null) {
            bVar.e(errorCode, timestamp, filePath);
        }
    }

    public void f(AudioFrame audioFrame) {
        synchronized (this.f79950b) {
            nc0.b bVar = this.f79949a;
            if (bVar != null) {
                bVar.a(d(audioFrame));
            }
        }
    }

    public void g(StreamMediaData mediaData) {
        synchronized (this.f79950b) {
            nc0.b bVar = this.f79949a;
            if (bVar != null) {
                bVar.a(mediaData);
            }
        }
    }

    public void h() {
        synchronized (this.f79950b) {
            if (this.f79949a == null) {
                b bVar = new b(1, 0);
                this.f79949a = bVar;
                bVar.j(this);
            }
        }
    }

    public void j() {
        synchronized (this.f79950b) {
            if (this.f79949a == null) {
                if (i()) {
                    this.f79949a = new b(1, 0);
                } else {
                    this.f79949a = new b(1, 1);
                }
                this.f79949a.j(this);
            }
        }
    }

    public void k(lc0.b encoderCallback) {
        this.f79951c = encoderCallback;
    }

    public void l() {
        synchronized (this.f79950b) {
            nc0.b bVar = this.f79949a;
            if (bVar != null) {
                bVar.e();
            }
        }
    }

    public void m() {
        synchronized (this.f79950b) {
            nc0.b bVar = this.f79949a;
            if (bVar != null) {
                bVar.i();
            }
        }
    }

    @Override // lc0.a
    public void recordProgress(long recordTime) {
        lc0.b bVar = this.f79951c;
        if (bVar != null) {
            bVar.recordProgress(recordTime);
        }
    }
}
