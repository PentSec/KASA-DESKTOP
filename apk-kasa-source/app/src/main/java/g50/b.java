package g50;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;

/* JADX INFO: compiled from: AudioSync.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void a();

    void c(boolean isRealTime);

    void d(h50.a clock);

    void f(@NonNull AudioFrame frame);

    void h(j50.a callback);

    void pause();

    void reset();

    void start();
}
