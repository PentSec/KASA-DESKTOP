package ji;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import java.io.IOException;

/* JADX INFO: compiled from: VideoPlayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends p {
    private static final String A = "s";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Surface f80080y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t f80081z;

    public s(TPStreamingContext tPStreamingContext, Surface surface, q qVar, zd0.a aVar) {
        super(tPStreamingContext, qVar, aVar);
        this.f80080y = surface;
        this.f80081z = new u();
    }

    @Override // ji.p
    protected boolean d(MediaData mediaData) {
        MediaFormat mediaFormatL = fi.b.l(this.f80064a, mediaData);
        if (mediaFormatL == null) {
            return false;
        }
        return this.f80081z.a(this, mediaFormatL);
    }

    @Override // ji.p
    protected void e(int i11) {
        this.f80065b.releaseOutputBuffer(i11, true);
    }

    @Override // ji.p
    protected void m() {
        com.tplink.hellotp.util.r.b(A, "surface release");
        Surface surface = this.f80080y;
        if (surface != null) {
            surface.release();
            this.f80080y = null;
        }
    }

    boolean q(MediaFormat mediaFormat) throws IOException {
        if (!this.f80069f.get()) {
            return false;
        }
        com.tplink.hellotp.util.r.a(A, "using software decoder: " + this.f80075q);
        if (this.f80075q) {
            try {
                this.f80065b = MediaCodec.createByCodecName("OMX.google.h264.decoder");
            } catch (IOException e11) {
                com.tplink.hellotp.util.r.b(A, String.format("Failed to create software decoder - %s", e11.getMessage()));
                this.f80065b = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_AVC);
            }
        } else {
            this.f80065b = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_AVC);
        }
        this.f80065b.configure(mediaFormat, this.f80080y, (MediaCrypto) null, 0);
        this.f80065b.start();
        this.f80067d = this.f80065b.getInputBuffers();
        this.f80066c = new MediaCodec.BufferInfo();
        com.tplink.hellotp.util.r.a(A, String.format("VideoPlayer is initialized! %s", this.f80065b.getName()));
        return true;
    }

    @Override // ji.p
    protected void i(MediaData mediaData) {
    }

    @Override // ji.p
    protected void j(MediaData mediaData) {
    }

    @Override // ji.p
    protected void f() {
    }

    @Override // ji.p
    protected void g() {
    }
}
