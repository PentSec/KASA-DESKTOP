package com.tplink.libmediaapi.live.repo;

import com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpmediamanager.talk.TalkMediaBaseRepository;

/* JADX INFO: loaded from: classes6.dex */
public class TalkMediaRepository extends TalkMediaBaseRepository {
    private DoubleTalkStreamCallback doubleTalkStreamCallback;
    private final jb0.b doubleTalkStreamCallbackInner;

    public TalkMediaRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
        this.doubleTalkStreamCallbackInner = new jb0.b() { // from class: com.tplink.libmediaapi.live.repo.TalkMediaRepository.1
            @Override // jb0.b
            public void onDoubleTalkClose(String deviceIdMD5) {
                if (TalkMediaRepository.this.doubleTalkStreamCallback != null) {
                    TalkMediaRepository.this.doubleTalkStreamCallback.onDoubleTalkClose(deviceIdMD5);
                }
            }

            @Override // jb0.b
            public void onDoubleTalkCreateFailure(String deviceIdMD5, int status) {
                if (TalkMediaRepository.this.doubleTalkStreamCallback != null) {
                    TalkMediaRepository.this.doubleTalkStreamCallback.onDoubleTalkCreateFailure(deviceIdMD5, status);
                }
            }

            @Override // jb0.b
            public void onDoubleTalkCreateSuccess(String deviceIdMD5) {
                if (TalkMediaRepository.this.doubleTalkStreamCallback != null) {
                    TalkMediaRepository.this.doubleTalkStreamCallback.onDoubleTalkCreateSuccess(deviceIdMD5);
                }
            }

            @Override // jb0.b
            public void onDoubleTalkSendDataFailure(String deviceIdMD5, int errCode, Exception e11) {
                if (TalkMediaRepository.this.doubleTalkStreamCallback != null) {
                    TalkMediaRepository.this.doubleTalkStreamCallback.onDoubleTalkSendDataFailure(deviceIdMD5, errCode, e11);
                }
            }
        };
    }

    private hb0.e getClient() {
        return com.tplink.libtpmediamanager.b.f().e(this.deviceContext.getDeviceIdMd5());
    }

    public void addDoubleTalkStreamCallback(String deviceIdMD5, DoubleTalkStreamCallback callback) {
        this.doubleTalkStreamCallback = callback;
        com.tplink.libtpmediamanager.b.f().b(deviceIdMD5, this.doubleTalkStreamCallbackInner);
    }

    public void destroyAllDoubleTalkClient() {
        com.tplink.libtpmediamanager.b.f().c();
    }

    public void destroyDoubleTalkClient(String deviceIdMD5) {
        com.tplink.libtpmediamanager.b.f().d(deviceIdMD5);
    }

    public boolean isDoubleTalkAlive() {
        hb0.e client = getClient();
        return client != null && client.h();
    }

    public void muteRecordAudio(boolean mute) {
        hb0.e client = getClient();
        if (client != null) {
            client.r(mute);
        }
    }

    public void openDoubleTalkClient(String deviceIdMD5, String talkMode) {
        com.tplink.libtpmediamanager.b.f().i(deviceIdMD5, talkMode);
    }

    public void pauseSendAudio() {
        hb0.e client = getClient();
        if (client != null) {
            client.o();
        }
    }

    public void setMaxVolume(int maxVolume) {
        hb0.e client = getClient();
        if (client != null) {
            client.t(maxVolume);
        }
    }

    public void setVolume(int volume) {
        hb0.e client = getClient();
        if (client != null) {
            client.u(volume);
        }
    }

    public void startSendAudio() {
        hb0.e client = getClient();
        if (client != null) {
            client.v();
        }
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void loadCacheData() {
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void onCleared() {
    }
}
