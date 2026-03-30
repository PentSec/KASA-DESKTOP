package qa0;

import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;

/* JADX INFO: compiled from: RenderOutputEngineCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void a(YUVBuffer yuvBuffer);

    void f(int programId, String uri);

    void g(int programId, String uri);

    void i();

    void onVisionScaleChanged(float scaleRadio);
}
