package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import k2.y;

/* JADX INFO: compiled from: SampleDataQueue.java */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.b f5758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f5760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f5761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f5762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f5763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f5764g;

    /* JADX INFO: compiled from: SampleDataQueue.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public s3.a f5768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public a f5769e;

        public a(long startPosition, int allocationLength) {
            this.f5765a = startPosition;
            this.f5766b = startPosition + ((long) allocationLength);
        }

        public a a() {
            this.f5768d = null;
            a aVar = this.f5769e;
            this.f5769e = null;
            return aVar;
        }

        public void b(s3.a allocation, a next) {
            this.f5768d = allocation;
            this.f5769e = next;
            this.f5767c = true;
        }

        public int c(long absolutePosition) {
            return ((int) (absolutePosition - this.f5765a)) + this.f5768d.f88608b;
        }
    }

    public t(s3.b allocator) {
        this.f5758a = allocator;
        int iE = allocator.e();
        this.f5759b = iE;
        this.f5760c = new d0(32);
        a aVar = new a(0L, iE);
        this.f5761d = aVar;
        this.f5762e = aVar;
        this.f5763f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f5767c) {
            a aVar2 = this.f5763f;
            boolean z11 = aVar2.f5767c;
            int i11 = (z11 ? 1 : 0) + (((int) (aVar2.f5765a - aVar.f5765a)) / this.f5759b);
            s3.a[] aVarArr = new s3.a[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                aVarArr[i12] = aVar.f5768d;
                aVar = aVar.a();
            }
            this.f5758a.d(aVarArr);
        }
    }

    private static a d(a allocationNode, long absolutePosition) {
        while (absolutePosition >= allocationNode.f5766b) {
            allocationNode = allocationNode.f5769e;
        }
        return allocationNode;
    }

    private void g(int length) {
        long j11 = this.f5764g + ((long) length);
        this.f5764g = j11;
        a aVar = this.f5763f;
        if (j11 == aVar.f5766b) {
            this.f5763f = aVar.f5769e;
        }
    }

    private int h(int length) {
        a aVar = this.f5763f;
        if (!aVar.f5767c) {
            aVar.b(this.f5758a.c(), new a(this.f5763f.f5766b, this.f5759b));
        }
        return Math.min(length, (int) (this.f5763f.f5766b - this.f5764g));
    }

    private static a i(a allocationNode, long absolutePosition, ByteBuffer target, int length) {
        a aVarD = d(allocationNode, absolutePosition);
        while (length > 0) {
            int iMin = Math.min(length, (int) (aVarD.f5766b - absolutePosition));
            target.put(aVarD.f5768d.f88607a, aVarD.c(absolutePosition), iMin);
            length -= iMin;
            absolutePosition += (long) iMin;
            if (absolutePosition == aVarD.f5766b) {
                aVarD = aVarD.f5769e;
            }
        }
        return aVarD;
    }

    private static a j(a allocationNode, long absolutePosition, byte[] target, int length) {
        a aVarD = d(allocationNode, absolutePosition);
        int i11 = length;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarD.f5766b - absolutePosition));
            System.arraycopy(aVarD.f5768d.f88607a, aVarD.c(absolutePosition), target, length - i11, iMin);
            i11 -= iMin;
            absolutePosition += (long) iMin;
            if (absolutePosition == aVarD.f5766b) {
                aVarD = aVarD.f5769e;
            }
        }
        return aVarD;
    }

    private static a k(a allocationNode, DecoderInputBuffer buffer, v.b extrasHolder, d0 scratch) {
        long j11 = extrasHolder.f5797b;
        int iJ = 1;
        scratch.L(1);
        a aVarJ = j(allocationNode, j11, scratch.d(), 1);
        long j12 = j11 + 1;
        byte b11 = scratch.d()[0];
        boolean z11 = (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
        int i11 = b11 & 127;
        com.google.android.exoplayer2.decoder.b bVar = buffer.f4382a;
        byte[] bArr = bVar.f4389a;
        if (bArr == null) {
            bVar.f4389a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j12, bVar.f4389a, i11);
        long j13 = j12 + ((long) i11);
        if (z11) {
            scratch.L(2);
            aVarJ2 = j(aVarJ2, j13, scratch.d(), 2);
            j13 += 2;
            iJ = scratch.J();
        }
        int i12 = iJ;
        int[] iArr = bVar.f4392d;
        if (iArr == null || iArr.length < i12) {
            iArr = new int[i12];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = bVar.f4393e;
        if (iArr3 == null || iArr3.length < i12) {
            iArr3 = new int[i12];
        }
        int[] iArr4 = iArr3;
        if (z11) {
            int i13 = i12 * 6;
            scratch.L(i13);
            aVarJ2 = j(aVarJ2, j13, scratch.d(), i13);
            j13 += (long) i13;
            scratch.P(0);
            for (int i14 = 0; i14 < i12; i14++) {
                iArr2[i14] = scratch.J();
                iArr4[i14] = scratch.H();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = extrasHolder.f5796a - ((int) (j13 - extrasHolder.f5797b));
        }
        y.a aVar = (y.a) s0.j(extrasHolder.f5798c);
        bVar.c(i12, iArr2, iArr4, aVar.f80562b, bVar.f4389a, aVar.f80561a, aVar.f80563c, aVar.f80564d);
        long j14 = extrasHolder.f5797b;
        int i15 = (int) (j13 - j14);
        extrasHolder.f5797b = j14 + ((long) i15);
        extrasHolder.f5796a -= i15;
        return aVarJ2;
    }

    private static a l(a allocationNode, DecoderInputBuffer buffer, v.b extrasHolder, d0 scratch) {
        if (buffer.i()) {
            allocationNode = k(allocationNode, buffer, extrasHolder, scratch);
        }
        if (!buffer.hasSupplementalData()) {
            buffer.g(extrasHolder.f5796a);
            return i(allocationNode, extrasHolder.f5797b, buffer.f4383b, extrasHolder.f5796a);
        }
        scratch.L(4);
        a aVarJ = j(allocationNode, extrasHolder.f5797b, scratch.d(), 4);
        int iH = scratch.H();
        extrasHolder.f5797b += 4;
        extrasHolder.f5796a -= 4;
        buffer.g(iH);
        a aVarI = i(aVarJ, extrasHolder.f5797b, buffer.f4383b, iH);
        extrasHolder.f5797b += (long) iH;
        int i11 = extrasHolder.f5796a - iH;
        extrasHolder.f5796a = i11;
        buffer.l(i11);
        return i(aVarI, extrasHolder.f5797b, buffer.f4386e, extrasHolder.f5796a);
    }

    public void b(long absolutePosition) {
        a aVar;
        if (absolutePosition == -1) {
            return;
        }
        while (true) {
            aVar = this.f5761d;
            if (absolutePosition < aVar.f5766b) {
                break;
            }
            this.f5758a.a(aVar.f5768d);
            this.f5761d = this.f5761d.a();
        }
        if (this.f5762e.f5765a < aVar.f5765a) {
            this.f5762e = aVar;
        }
    }

    public void c(long totalBytesWritten) {
        this.f5764g = totalBytesWritten;
        if (totalBytesWritten != 0) {
            a aVar = this.f5761d;
            if (totalBytesWritten != aVar.f5765a) {
                while (this.f5764g > aVar.f5766b) {
                    aVar = aVar.f5769e;
                }
                a aVar2 = aVar.f5769e;
                a(aVar2);
                a aVar3 = new a(aVar.f5766b, this.f5759b);
                aVar.f5769e = aVar3;
                if (this.f5764g == aVar.f5766b) {
                    aVar = aVar3;
                }
                this.f5763f = aVar;
                if (this.f5762e == aVar2) {
                    this.f5762e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f5761d);
        a aVar4 = new a(this.f5764g, this.f5759b);
        this.f5761d = aVar4;
        this.f5762e = aVar4;
        this.f5763f = aVar4;
    }

    public long e() {
        return this.f5764g;
    }

    public void f(DecoderInputBuffer buffer, v.b extrasHolder) {
        l(this.f5762e, buffer, extrasHolder, this.f5760c);
    }

    public void m(DecoderInputBuffer buffer, v.b extrasHolder) {
        this.f5762e = l(this.f5762e, buffer, extrasHolder, this.f5760c);
    }

    public void n() {
        a(this.f5761d);
        a aVar = new a(0L, this.f5759b);
        this.f5761d = aVar;
        this.f5762e = aVar;
        this.f5763f = aVar;
        this.f5764g = 0L;
        this.f5758a.b();
    }

    public void o() {
        this.f5762e = this.f5761d;
    }

    public int p(s3.f input, int length, boolean allowEndOfInput) throws IOException {
        int iH = h(length);
        a aVar = this.f5763f;
        int i11 = input.read(aVar.f5768d.f88607a, aVar.c(this.f5764g), iH);
        if (i11 != -1) {
            g(i11);
            return i11;
        }
        if (allowEndOfInput) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(d0 buffer, int length) {
        while (length > 0) {
            int iH = h(length);
            a aVar = this.f5763f;
            buffer.j(aVar.f5768d.f88607a, aVar.c(this.f5764g), iH);
            length -= iH;
            g(iH);
        }
    }
}
