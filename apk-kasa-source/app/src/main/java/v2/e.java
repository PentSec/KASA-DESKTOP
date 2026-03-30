package v2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleMetadataDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements a {
    @Override // v2.a
    @Nullable
    public final Metadata a(c inputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(inputBuffer.f4383b);
        com.google.android.exoplayer2.util.a.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (inputBuffer.isDecodeOnly()) {
            return null;
        }
        return b(inputBuffer, byteBuffer);
    }

    @Nullable
    protected abstract Metadata b(c inputBuffer, ByteBuffer buffer);
}
