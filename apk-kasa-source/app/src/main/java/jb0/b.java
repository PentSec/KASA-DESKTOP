package jb0;

/* JADX INFO: compiled from: DoubleTalkStreamCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void onDoubleTalkClose(String deviceIdMD5);

    void onDoubleTalkCreateFailure(String deviceIdMD5, int status);

    void onDoubleTalkCreateSuccess(String deviceIdMD5);

    void onDoubleTalkSendDataFailure(String deviceIdMD5, int errCode, Exception e11);
}
