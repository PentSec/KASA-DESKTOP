package k00;

import android.opengl.GLSurfaceView;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ExoYUVGLRenderer.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends g {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicReference<VideoDecoderOutputBuffer> f80429w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ByteBuffer[] f80430x;

    public f(GLSurfaceView gLSurfaceView) {
        super(gLSurfaceView);
        this.f80429w = new AtomicReference<>();
        this.f80430x = new ByteBuffer[3];
    }

    @Override // k00.g
    public void a(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f80429w.getAndSet(videoDecoderOutputBuffer);
        super.a(videoDecoderOutputBuffer);
    }
}
