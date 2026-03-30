package i3;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.decoder.f;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.s0;
import h3.h;
import h3.i;
import i3.e;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: CeaDecoder.java */
/* JADX INFO: loaded from: classes.dex */
abstract class e implements h3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f77755a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<i> f77756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue<b> f77757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private b f77758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f77759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f77760f;

    /* JADX INFO: compiled from: CeaDecoder.java */
    private static final class b extends h implements Comparable<b> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f77761k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            if (isEndOfStream() != other.isEndOfStream()) {
                return isEndOfStream() ? 1 : -1;
            }
            long j11 = this.f4385d - other.f4385d;
            if (j11 == 0) {
                j11 = this.f77761k - other.f77761k;
                if (j11 == 0) {
                    return 0;
                }
            }
            return j11 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CeaDecoder.java */
    static final class c extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.a<c> f77762c;

        public c(f.a<c> owner) {
            this.f77762c = owner;
        }

        @Override // com.google.android.exoplayer2.decoder.f
        public final void release() {
            this.f77762c.a(this);
        }
    }

    public e() {
        for (int i11 = 0; i11 < 10; i11++) {
            this.f77755a.add(new b());
        }
        this.f77756b = new ArrayDeque<>();
        for (int i12 = 0; i12 < 2; i12++) {
            this.f77756b.add(new c(new f.a() { // from class: i3.d
                @Override // com.google.android.exoplayer2.decoder.f.a
                public final void a(com.google.android.exoplayer2.decoder.f fVar) {
                    this.f77754a.n((e.c) fVar);
                }
            }));
        }
        this.f77757c = new PriorityQueue<>();
    }

    private void m(b inputBuffer) {
        inputBuffer.clear();
        this.f77755a.add(inputBuffer);
    }

    @Override // h3.f
    public void b(long positionUs) {
        this.f77759e = positionUs;
    }

    protected abstract h3.e e();

    protected abstract void f(h inputBuffer);

    @Override // com.google.android.exoplayer2.decoder.c
    public void flush() {
        this.f77760f = 0L;
        this.f77759e = 0L;
        while (!this.f77757c.isEmpty()) {
            m((b) s0.j(this.f77757c.poll()));
        }
        b bVar = this.f77758d;
        if (bVar != null) {
            m(bVar);
            this.f77758d = null;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public h a() throws SubtitleDecoderException {
        com.google.android.exoplayer2.util.a.g(this.f77758d == null);
        if (this.f77755a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f77755a.pollFirst();
        this.f77758d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i c() throws SubtitleDecoderException {
        if (this.f77756b.isEmpty()) {
            return null;
        }
        while (!this.f77757c.isEmpty() && ((b) s0.j(this.f77757c.peek())).f4385d <= this.f77759e) {
            b bVar = (b) s0.j(this.f77757c.poll());
            if (bVar.isEndOfStream()) {
                i iVar = (i) s0.j(this.f77756b.pollFirst());
                iVar.addFlag(4);
                m(bVar);
                return iVar;
            }
            f(bVar);
            if (k()) {
                h3.e eVarE = e();
                i iVar2 = (i) s0.j(this.f77756b.pollFirst());
                iVar2.f(bVar.f4385d, eVarE, LocationRequestCompat.PASSIVE_INTERVAL);
                m(bVar);
                return iVar2;
            }
            m(bVar);
        }
        return null;
    }

    @Nullable
    protected final i i() {
        return this.f77756b.pollFirst();
    }

    protected final long j() {
        return this.f77759e;
    }

    protected abstract boolean k();

    @Override // com.google.android.exoplayer2.decoder.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(h inputBuffer) throws SubtitleDecoderException {
        com.google.android.exoplayer2.util.a.a(inputBuffer == this.f77758d);
        b bVar = (b) inputBuffer;
        if (bVar.isDecodeOnly()) {
            m(bVar);
        } else {
            long j11 = this.f77760f;
            this.f77760f = 1 + j11;
            bVar.f77761k = j11;
            this.f77757c.add(bVar);
        }
        this.f77758d = null;
    }

    protected void n(i outputBuffer) {
        outputBuffer.clear();
        this.f77756b.add(outputBuffer);
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public void release() {
    }
}
