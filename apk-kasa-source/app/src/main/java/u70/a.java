package u70;

import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;

/* JADX INFO: compiled from: LiveStreamCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void a(String deviceIdMD5, int connectType);

    void b(String deviceIdMD5, Exception e11);

    void c(String deviceIdMD5, BitStreamType bitStreamType);

    void d(String deviceIdMD5, boolean isRunning);

    void e(String deviceIdMD5, BitStreamType bitStreamType, boolean success, int errorCode);

    void f(String deviceIdMD5, byte[] rawData, int connectionType);

    void g(String deviceIdMD5);

    void h(String deviceIdMD5, BitStreamType bitStreamType);

    void i(String deviceIdMD5, boolean inLensMask);
}
