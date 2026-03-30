package gc0;

/* JADX INFO: compiled from: VideoStreamCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void a(String deviceIDMD5, String tag, long startTime, long endTime);

    void b(String deviceIDMD5, String tag, long startTime, long endTime, Exception e11);

    void c(String deviceIDMD5, String tag, long startTime, long endTime, long framePtsMs, boolean isIframe, byte[] rawData);

    void d(String deviceIDMD5, String tag, long startTime, long endTime);
}
