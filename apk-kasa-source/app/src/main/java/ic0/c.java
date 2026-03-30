package ic0;

import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;

/* JADX INFO: compiled from: OutputCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface c {
    void k(YUVBuffer yuvBuffer, boolean isLiveStream);

    void m(StreamMediaData mediaData);

    void o(AudioFrame audioFrame);

    void p(StreamMediaData mediaData);
}
