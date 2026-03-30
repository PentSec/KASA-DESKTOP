package v3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: CameraMotionRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final DecoderInputBuffer f91135r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d0 f91136s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f91137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private a f91138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f91139x;

    public b() {
        super(6);
        this.f91135r = new DecoderInputBuffer(1);
        this.f91136s = new d0();
    }

    @Nullable
    private float[] Q(ByteBuffer data) {
        if (data.remaining() != 16) {
            return null;
        }
        this.f91136s.N(data.array(), data.limit());
        this.f91136s.P(data.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i11 = 0; i11 < 3; i11++) {
            fArr[i11] = Float.intBitsToFloat(this.f91136s.q());
        }
        return fArr;
    }

    private void R() {
        a aVar = this.f91138w;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void H() {
        R();
    }

    @Override // com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) {
        this.f91139x = Long.MIN_VALUE;
        R();
    }

    @Override // com.google.android.exoplayer2.g
    protected void N(Format[] formats, long startPositionUs, long offsetUs) {
        this.f91137v = offsetUs;
    }

    @Override // com.google.android.exoplayer2.n1
    public int a(Format format) {
        return "application/x-camera-motion".equals(format.f4038q) ? n1.u(4) : n1.u(0);
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean c() {
        return h();
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.j1.b
    public void j(int messageType, @Nullable Object message) throws ExoPlaybackException {
        if (messageType == 7) {
            this.f91138w = (a) message;
        } else {
            super.j(messageType, message);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public void m(long positionUs, long elapsedRealtimeUs) {
        while (!h() && this.f91139x < 100000 + positionUs) {
            this.f91135r.clear();
            if (O(D(), this.f91135r, 0) != -4 || this.f91135r.isEndOfStream()) {
                return;
            }
            DecoderInputBuffer decoderInputBuffer = this.f91135r;
            this.f91139x = decoderInputBuffer.f4385d;
            if (this.f91138w != null && !decoderInputBuffer.isDecodeOnly()) {
                this.f91135r.h();
                float[] fArrQ = Q((ByteBuffer) s0.j(this.f91135r.f4383b));
                if (fArrQ != null) {
                    ((a) s0.j(this.f91138w)).d(this.f91139x - this.f91137v, fArrQ);
                }
            }
        }
    }
}
