package pa0;

import android.view.View;
import android.view.ViewGroup;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;

/* JADX INFO: compiled from: TPRenderOutputEngine.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void A();

    void B();

    void C(boolean disable);

    void D();

    void E(ViewGroup container);

    boolean F();

    int b();

    void c();

    void clear();

    void d();

    void e();

    void h(qa0.a callback);

    void j(float volume);

    void k(View.OnLongClickListener listener);

    void l(boolean option);

    void m(int vodFatePlayRate);

    void n(boolean isOn);

    void o(boolean muteAudio);

    void q();

    void r();

    void reset();

    void s(boolean option);

    void t(YUVBuffer yuvBuffer, boolean isLiveStream);

    void u(boolean muteVolume);

    void w(View.OnClickListener listener);

    void x(boolean flushing);

    void y(AudioFrame audioFrame);

    void z(YUVBuffer yuvBuffer, boolean isLiveStream, int vodFatePlayRate);
}
