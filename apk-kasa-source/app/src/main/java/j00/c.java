package j00;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.f;
import com.google.android.exoplayer2.decoder.g;
import com.google.android.exoplayer2.decoder.h;
import com.tplink.libbaseui.base.utils.hls.Mp3DecoderException;
import x40.e;

/* JADX INFO: compiled from: ExoPlayerMp3Decoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends g<DecoderInputBuffer, h, DecoderException> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f79710t = "c";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f79711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private y40.g f79712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f79713p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile int f79714q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile int f79715r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f79716s;

    protected c(String str) {
        super(new DecoderInputBuffer[100], new h[100]);
        this.f79713p = new e();
        this.f79711n = str;
        this.f79712o = new y40.g(65536);
        this.f79716s = 2;
    }

    public int A() {
        return this.f79714q;
    }

    @Override // com.google.android.exoplayer2.decoder.g
    protected DecoderInputBuffer g() {
        return new DecoderInputBuffer(1);
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public String getName() {
        return this.f79711n;
    }

    @Override // com.google.android.exoplayer2.decoder.g
    protected DecoderException i(Throwable th2) {
        return new Mp3DecoderException("Unexpected decode error", th2);
    }

    @Override // com.google.android.exoplayer2.decoder.g, com.google.android.exoplayer2.decoder.c
    public void release() {
        super.release();
        y40.g gVar = this.f79712o;
        if (gVar != null) {
            gVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public h h() {
        return new h(new f.a() { // from class: j00.b
            @Override // com.google.android.exoplayer2.decoder.f.a
            public final void a(f fVar) {
                this.f79709a.r((h) fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.g
    @Nullable
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public DecoderException j(DecoderInputBuffer decoderInputBuffer, h hVar, boolean z11) {
        if (z11) {
            this.f79712o.f();
            this.f79712o = new y40.g(65536);
        }
        byte[] bArr = new byte[decoderInputBuffer.f4383b.remaining()];
        decoderInputBuffer.f4383b.get(bArr);
        if (!this.f79712o.b()) {
            int iD = this.f79713p.d(bArr, 0);
            this.f79715r = this.f79713p.f(bArr, 0);
            this.f79714q = this.f79713p.l(bArr, 0);
            this.f79712o.e(this.f79714q, iD, this.f79715r);
        }
        byte[] bArrA = this.f79712o.a(bArr);
        if (bArrA == null) {
            hVar.setFlags(Integer.MIN_VALUE);
            return null;
        }
        int length = bArrA.length;
        hVar.f(decoderInputBuffer.f4385d, length).put(bArrA);
        hVar.f4432b.position(0);
        hVar.f4432b.limit(length);
        return null;
    }

    public int y() {
        return this.f79715r;
    }

    public int z() {
        return this.f79716s;
    }
}
