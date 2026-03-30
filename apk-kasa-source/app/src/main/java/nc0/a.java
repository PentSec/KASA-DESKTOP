package nc0;

import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;

/* JADX INFO: compiled from: HlsMP4MuxEngine.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void a(StreamMediaData esBuffer);

    void destroy();

    void f(String mp4FileName);

    void flush();

    void g(lc0.c callback);
}
