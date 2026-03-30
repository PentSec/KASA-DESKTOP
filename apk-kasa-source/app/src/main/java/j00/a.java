package j00;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.audio.s;
import com.google.android.exoplayer2.audio.y;
import com.google.android.exoplayer2.drm.x;
import com.tplink.libbaseui.base.utils.hls.Mp3DecoderException;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;

/* JADX INFO: compiled from: ExoPlayerAudioRender.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends y<c> {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    c f79708i1;

    public a(@Nullable Handler handler, @Nullable s sVar, AudioSink audioSink) {
        super(handler, sVar, audioSink);
    }

    @Override // com.google.android.exoplayer2.audio.y
    protected int f0(Format format) {
        return MediaMimeType.AUDIO_MPEG.equals(format.f4038q) ? 4 : 0;
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return "ExoPlayerAudioRender";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.audio.y
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public c S(Format format, x xVar) throws Mp3DecoderException {
        c cVar = new c(c.f79710t);
        this.f79708i1 = cVar;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.audio.y
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public Format W(c cVar) {
        return new Format.b().e0(MediaMimeType.AUDIO_RAW).H(cVar.y()).f0(cVar.A()).Y(cVar.z()).E();
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.n1
    public int z() throws ExoPlaybackException {
        return 0;
    }

    public a(@Nullable Handler handler, @Nullable s sVar, AudioProcessor... audioProcessorArr) {
        this(handler, sVar, new DefaultAudioSink(null, audioProcessorArr));
    }
}
