package lc0;

/* JADX INFO: compiled from: EncoderCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void b(String timestamp, String filePath);

    void e(int errorCode, String timestamp, String filePath);

    boolean h();

    void recordProgress(long recordTime);
}
