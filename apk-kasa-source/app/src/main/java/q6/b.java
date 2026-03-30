package q6;

import android.media.MediaPlayer;
import android.view.View;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: InfoListener.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f87016b = LoggerFactory.getLogger(b.class.getSimpleName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f87017a;

    public b(View view) {
        this.f87017a = view;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
        Logger logger = f87016b;
        logger.trace("onInfo what={}, extra={}", Integer.valueOf(i11), Integer.valueOf(i12));
        if (i11 != 3) {
            return false;
        }
        logger.trace("[MEDIA_INFO_VIDEO_RENDERING_START] placeholder GONE");
        this.f87017a.setVisibility(8);
        return true;
    }
}
