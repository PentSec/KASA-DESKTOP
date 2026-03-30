package mb0;

/* JADX INFO: compiled from: UsrAudioStreamCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void a(String deviceIdMD5, String audioFileId, String audioFileIndex);

    void b(String deviceIdMD5, int status);

    void c(String deviceIdMD5);

    void e(String deviceIdMD5, int errCode, Exception e11);

    void f(String deviceIdMD5, int processedLen);
}
