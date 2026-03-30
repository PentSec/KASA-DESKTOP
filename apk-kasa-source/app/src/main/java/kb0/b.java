package kb0;

/* JADX INFO: compiled from: UsrAudioCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void onAudioSendFailure(String deviceIdMD5, int errCode, Exception e11);

    void onAudioSendFinish(String deviceIdMD5);

    void onCreateFailure(String deviceIdMD5, int status);

    void onCreateSuccess(String deviceIdMD5, String audioFileId, String audioFileIndex);

    void onUsrAudioPlay(String deviceIdMD5, int playTimeMs);

    void onUsrAudioRecordCreate(String deviceIdMD5, String audioPath);

    void onUsrAudioRecordProgress(String deviceIdMD5, int recordTimeMs);
}
