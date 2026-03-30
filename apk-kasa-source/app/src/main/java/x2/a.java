package x2;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.util.d0;
import java.nio.ByteBuffer;
import java.util.Arrays;
import v2.c;
import v2.e;

/* JADX INFO: compiled from: EventMessageDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {
    @Override // v2.e
    protected Metadata b(c inputBuffer, ByteBuffer buffer) {
        return new Metadata(c(new d0(buffer.array(), buffer.limit())));
    }

    public EventMessage c(d0 emsgData) {
        return new EventMessage((String) com.google.android.exoplayer2.util.a.e(emsgData.x()), (String) com.google.android.exoplayer2.util.a.e(emsgData.x()), emsgData.w(), emsgData.w(), Arrays.copyOfRange(emsgData.d(), emsgData.e(), emsgData.f()));
    }
}
