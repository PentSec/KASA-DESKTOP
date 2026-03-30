package ji;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: VideoPlayerModernImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f80082a = "u";

    u() {
    }

    @Override // ji.t
    @RequiresApi(api = 21)
    public boolean a(s sVar, MediaFormat mediaFormat) {
        try {
            return sVar.q(mediaFormat);
        } catch (MediaCodec.CodecException e11) {
            com.tplink.hellotp.util.r.b(f80082a, "MediaCodec.CodecException errorCode = " + e11.getErrorCode());
            com.tplink.hellotp.util.r.b(f80082a, com.tplink.hellotp.util.r.d(e11));
            com.tplink.hellotp.util.r.b(f80082a, "MediaCodec.CodecException isRecoverable = " + e11.isRecoverable() + " isTransient = " + e11.isTransient() + " DiagnosticInfo = " + e11.getDiagnosticInfo());
            return false;
        } catch (Exception e12) {
            com.tplink.hellotp.util.r.b(f80082a, com.tplink.hellotp.util.r.d(e12));
            return false;
        }
    }
}
