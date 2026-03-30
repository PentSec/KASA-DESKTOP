package hc0;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;

/* JADX INFO: compiled from: VideoInputEngine.java */
/* JADX INFO: loaded from: classes6.dex */
public interface d {
    boolean B();

    void C(boolean enable);

    void D();

    void a(@NonNull YUVBuffer buffer);

    void b();

    void clear();

    void destroy();

    void f(StreamMediaData esBuffer);

    void g();

    void h(boolean hardware);

    void i(boolean useNs);

    boolean j();

    boolean k();

    void l(boolean isLegacyModel);

    void m(ic0.a callback);

    void n(boolean isRunning);

    void o(ic0.c callback);

    void p(r40.b speedCallback);

    void q(ic0.b panoramaCallback);

    void t(r40.a fpsCallback);

    boolean u(int panoramaNum, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic);

    void v(int mime);

    void x(boolean useHs);

    long y();

    void z(boolean useAec);
}
