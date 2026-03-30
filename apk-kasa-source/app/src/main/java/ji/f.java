package ji;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: compiled from: AudioPlayerModernImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f80052a = "f";

    f() {
    }

    @Override // ji.e
    @RequiresApi(api = 21)
    public boolean a(d dVar, MediaFormat mediaFormat) {
        try {
            return dVar.r(mediaFormat);
        } catch (MediaCodec.CodecException e11) {
            com.tplink.hellotp.util.r.b(f80052a, "MediaCodec.CodecException errorCode = " + e11.getErrorCode());
            com.tplink.hellotp.util.r.b(f80052a, com.tplink.hellotp.util.r.d(e11));
            com.tplink.hellotp.util.r.b(f80052a, "MediaCodec.CodecException isRecoverable = " + e11.isRecoverable() + " isTransient = " + e11.isTransient() + " DiagnosticInfo = " + e11.getDiagnosticInfo());
            return false;
        } catch (IOException e12) {
            com.tplink.hellotp.util.r.b(f80052a, com.tplink.hellotp.util.r.d(e12));
            return false;
        }
    }
}
