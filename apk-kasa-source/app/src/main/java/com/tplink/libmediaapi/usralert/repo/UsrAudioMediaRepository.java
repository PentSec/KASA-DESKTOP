package com.tplink.libmediaapi.usralert.repo;

import com.tplink.libmediaapi.common.apicallback.UsrAudioCallback;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpmediamanager.base.b;
import com.tplink.libtpmediamanager.h;
import kb0.l;

/* JADX INFO: loaded from: classes6.dex */
public class UsrAudioMediaRepository extends b {
    private UsrAudioCallback usrAudioCallback;
    private final kb0.b usrAudioCallbackInner;

    public UsrAudioMediaRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
        this.usrAudioCallbackInner = new kb0.b() { // from class: com.tplink.libmediaapi.usralert.repo.UsrAudioMediaRepository.1
            @Override // kb0.b
            public void onAudioSendFailure(String deviceIdMD5, int errCode, Exception e11) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onAudioSendFailure(deviceIdMD5, errCode, e11);
                }
            }

            @Override // kb0.b
            public void onAudioSendFinish(String deviceIdMD5) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onAudioSendFinish(deviceIdMD5);
                }
            }

            @Override // kb0.b
            public void onCreateFailure(String deviceIdMD5, int status) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onCreateFailure(deviceIdMD5, status);
                }
            }

            @Override // kb0.b
            public void onCreateSuccess(String deviceIdMD5, String audioFileId, String audioFileIndex) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onCreateSuccess(deviceIdMD5, audioFileId, audioFileIndex);
                }
            }

            @Override // kb0.b
            public void onUsrAudioPlay(String deviceIdMD5, int playTimeMs) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onUsrAudioPlay(deviceIdMD5, playTimeMs);
                }
            }

            @Override // kb0.b
            public void onUsrAudioRecordCreate(String deviceIdMD5, String audioPath) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onUsrAudioRecordCreate(deviceIdMD5, audioPath);
                }
            }

            @Override // kb0.b
            public void onUsrAudioRecordProgress(String deviceIdMD5, int recordTimeMs) {
                if (UsrAudioMediaRepository.this.usrAudioCallback != null) {
                    UsrAudioMediaRepository.this.usrAudioCallback.onUsrAudioRecordProgress(deviceIdMD5, recordTimeMs);
                }
            }
        };
    }

    private l getClient() {
        return h.d().e(this.deviceContext.getDeviceIdMd5());
    }

    public void createUsrAudioClient(String deviceIdMD5, String audioFilePath) {
        h.d().b(deviceIdMD5, audioFilePath);
    }

    public void deleteRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.C();
        }
    }

    public void destroyUsrAudioClient(String deviceIdMD5) {
        this.usrAudioCallback = null;
        h.d().c(deviceIdMD5);
    }

    public void openUsrAudioClient(String deviceIdMD5, String name, String type, String audioFilePath) {
        h.d().f(deviceIdMD5, name, type, audioFilePath);
    }

    public void pausePlayRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.O();
        }
    }

    public void reopenUsrAudioClient(String deviceIdMD5, String name, String type, String audioID) {
        h.d().g(deviceIdMD5, name, type, audioID);
    }

    public void resumePlayRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.R();
        }
    }

    public void setUsrAudioStreamCallback(String deviceIdMD5, UsrAudioCallback callback) {
        this.usrAudioCallback = callback;
        h.d().a(deviceIdMD5, this.usrAudioCallbackInner);
    }

    public void startPlayRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.W();
        }
    }

    public void startRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.X();
        }
    }

    public void startSendAudio() {
        l client = getClient();
        if (client != null) {
            client.Y();
        }
    }

    public void stopPlayRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.Z();
        }
    }

    public void stopRecordAudio() {
        l client = getClient();
        if (client != null) {
            client.a0();
        }
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void loadCacheData() {
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void onCleared() {
    }
}
