package f3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DataChunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f75641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f75642k;

    public c(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec, int type, Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, @Nullable byte[] data) {
        c cVar;
        byte[] bArr;
        super(dataSource, dataSpec, type, trackFormat, trackSelectionReason, trackSelectionData, -9223372036854775807L, -9223372036854775807L);
        if (data == null) {
            bArr = s0.f6674f;
            cVar = this;
        } else {
            cVar = this;
            bArr = data;
        }
        cVar.f75641j = bArr;
    }

    private void i(int limit) {
        byte[] bArr = this.f75641j;
        if (bArr.length < limit + 16384) {
            this.f75641j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException {
        try {
            this.f75640i.a(this.f75633b);
            int i11 = 0;
            int i12 = 0;
            while (i11 != -1 && !this.f75642k) {
                i(i12);
                i11 = this.f75640i.read(this.f75641j, i12, 16384);
                if (i11 != -1) {
                    i12 += i11;
                }
            }
            if (!this.f75642k) {
                g(this.f75641j, i12);
            }
        } finally {
            s0.m(this.f75640i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void c() {
        this.f75642k = true;
    }

    protected abstract void g(byte[] data, int limit) throws IOException;

    public byte[] h() {
        return this.f75641j;
    }
}
