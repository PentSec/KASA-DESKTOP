package h3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.f;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends com.google.android.exoplayer2.decoder.g<h, i, SubtitleDecoderException> implements f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f77017n;

    protected c(String name) {
        super(new h[2], new i[2]);
        this.f77017n = name;
        u(1024);
    }

    protected abstract e A(byte[] data, int size, boolean reset) throws SubtitleDecoderException;

    @Override // com.google.android.exoplayer2.decoder.c
    public final String getName() {
        return this.f77017n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final h g() {
        return new h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final i h() {
        return new d(new f.a() { // from class: h3.b
            @Override // com.google.android.exoplayer2.decoder.f.a
            public final void a(com.google.android.exoplayer2.decoder.f fVar) {
                this.f77016a.r((i) fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException i(Throwable error) {
        return new SubtitleDecoderException("Unexpected decode error", error);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.decoder.g
    @Nullable
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException j(h inputBuffer, i outputBuffer, boolean reset) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(inputBuffer.f4383b);
            outputBuffer.f(inputBuffer.f4385d, A(byteBuffer.array(), byteBuffer.limit(), reset), inputBuffer.f77020i);
            outputBuffer.clearFlag(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e11) {
            return e11;
        }
    }

    @Override // h3.f
    public void b(long positionUs) {
    }
}
