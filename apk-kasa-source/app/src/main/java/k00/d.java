package k00;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.util.p0;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import u3.x;

/* JADX INFO: compiled from: ExoPlayerVideoRenderer.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends u3.b {

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private static final String f80411n4 = "d";

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @Nullable
    private c f80412m4;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private final int f80413p3;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private final int f80414v3;

    public d(long j11, @Nullable Handler handler, @Nullable x xVar, int i11) {
        this(j11, handler, xVar, i11, 4, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u3.b
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public c T(Format format, @Nullable com.google.android.exoplayer2.drm.x xVar) throws DecoderException {
        p0.a("createVideoDecoder");
        int i11 = format.f4039r;
        if (i11 == -1) {
            i11 = 2073600;
        }
        this.f80412m4 = new c(this.f80413p3, this.f80414v3, i11, format);
        p0.c();
        return this.f80412m4;
    }

    @Override // u3.b
    protected com.google.android.exoplayer2.decoder.e Q(String str, Format format, Format format2) {
        return format.equals(format2) ? new com.google.android.exoplayer2.decoder.e(getName(), format, format2, 1, 128) : super.Q(str, format, format2);
    }

    @Override // u3.b
    protected void X() throws ExoPlaybackException {
        super.X();
        c cVar = this.f80412m4;
        if (cVar != null) {
            cVar.F();
        }
    }

    @Override // com.google.android.exoplayer2.n1
    public int a(Format format) throws ExoPlaybackException {
        return n1.l((MediaMimeType.VIDEO_AVC.equals(format.f4038q) || MediaMimeType.VIDEO_HEVC.equals(format.f4038q)) ? 4 : 0, 16, 0);
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return f80411n4;
    }

    @Override // u3.b
    protected void q0(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j11, Format format) throws DecoderException {
        if (videoDecoderOutputBuffer.mode == 0 && videoDecoderOutputBuffer.yuvStrides == null) {
            V(videoDecoderOutputBuffer);
        } else {
            super.q0(videoDecoderOutputBuffer, j11, format);
        }
    }

    @Override // u3.b
    protected void r0(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface) throws DecoderException {
        c cVar = this.f80412m4;
        if (cVar != null) {
            cVar.J(videoDecoderOutputBuffer, surface);
        }
        videoDecoderOutputBuffer.release();
    }

    @Override // u3.b
    protected void t0(int i11) {
        c cVar = this.f80412m4;
        if (cVar != null) {
            cVar.K(i11);
        }
    }

    public d(long j11, @Nullable Handler handler, @Nullable x xVar, int i11, int i12, int i13) {
        super(j11, handler, xVar, i11);
        this.f80413p3 = i12;
        this.f80414v3 = i13;
    }
}
