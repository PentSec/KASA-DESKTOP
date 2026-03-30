package bc0;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;

/* JADX INFO: compiled from: VideoDecoder.java */
/* JADX INFO: loaded from: classes6.dex */
public interface g {
    void a(@NonNull YUVBuffer buffer);

    void b();

    void destroy();

    int f(StreamMediaData streamMediaData);

    void g(c listener);
}
