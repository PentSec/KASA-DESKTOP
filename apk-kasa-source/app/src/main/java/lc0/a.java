package lc0;

/* JADX INFO: compiled from: Callback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void b(String timestamp, String filePath);

    void e(int errorCode, String timestamp, String filePath);

    void recordProgress(long recordTime);
}
