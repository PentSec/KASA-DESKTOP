package g50;

import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;

/* JADX INFO: compiled from: VideoSync.java */
/* JADX INFO: loaded from: classes6.dex */
public interface c {
    void a();

    int b();

    void c(boolean isRealTime);

    void d(h50.a clock);

    void e(int ratio);

    void g(YUVBuffer buffer);

    void i(j50.b callback);

    void pause();

    void reset();

    void start();
}
