package com.tplink.libmediaapi.live;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableLong;
import com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.live.repo.DummyMediaRepository;
import com.tplink.libmediaapi.live.repo.TalkMediaRepository;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediamanager.DummyDisplayManager;
import com.tplink.libtpmediamanager.b;
import com.tplink.libtpmediamanager.base.d;

/* JADX INFO: loaded from: classes6.dex */
public class DummyMediaAPI {
    public static void addDoubleTalkStreamCallback(String deviceIdMD5, DoubleTalkStreamCallback callback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).addDoubleTalkStreamCallback(deviceIdMD5, callback);
    }

    public static void addSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).addSteamDisplayCommonCallback(streamDisplayCommonCallback);
    }

    public static void clearCommonCallback(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).clearCommonCallback();
    }

    public static void destroyAllDoubleTalkClient() {
        b.f().c();
    }

    public static void destroyDoubleTalkClient(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).destroyDoubleTalkClient(deviceIdMD5);
    }

    public static int getConnectType(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return -1;
        }
        return ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).getConnectType();
    }

    public static ObservableLong getRecordDuration(String deviceIdMD5) {
        return TextUtils.isEmpty(deviceIdMD5) ? new ObservableLong() : ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).getRecordDuration();
    }

    public static boolean isDoubleTalkClientAlive(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).isDoubleTalkAlive();
    }

    public static boolean isPlayingProperly(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).isPlayingProperly();
    }

    public static boolean isRecording(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).isRecording();
    }

    public static boolean lockLiveStreamAudio() {
        return DummyDisplayManager.j().m();
    }

    public static void muteAudio(String deviceIdMD5, boolean isMute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).muteAudio(deviceIdMD5, isMute);
    }

    public static void muteRecordAudio(String deviceIdMD5, boolean mute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).muteRecordAudio(mute);
    }

    public static void muteVolume(String deviceIdMD5, boolean isMute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).muteVolume(deviceIdMD5, isMute);
    }

    public static void notifyAudioProcess(String deviceIdMD5, boolean useAec) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).notifyAudioProcess(useAec);
    }

    public static void openDoubleTalkClient(String deviceIdMD5, String talkMode) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).openDoubleTalkClient(deviceIdMD5, talkMode);
    }

    public static void pauseSendAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).pauseSendAudio();
    }

    public static void previewScreenShot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).previewScreenShot();
    }

    public static void releaseStream(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).releaseStream(deviceIdMD5);
    }

    public static void removeSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).removeSteamDisplayCommonCallback(streamDisplayCommonCallback);
    }

    public static void setDisableTouchEvent(String deviceIdMD5, boolean disable) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).setDisableTouchEvent(disable);
    }

    public static void setMaxVolume(String deviceIdMD5, int maxVolume) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).setMaxVolume(maxVolume);
    }

    public static void setOnSurfaceClickListener(String deviceIdMD5, View.OnClickListener listener) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).setOnSurfaceClickListener(listener);
    }

    public static void setOnSurfaceLongClickListener(String deviceIdMD5, View.OnLongClickListener longClickListener) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).setOnSurfaceLongClickListener(longClickListener);
    }

    public static void setVolume(String deviceIdMD5, int volume) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).setVolume(volume);
    }

    public static void snapshot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).snapshot();
    }

    public static void startLiveStreamDisplay(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).startLiveStreamDisplay(deviceIdMD5, container, resolutionType);
    }

    public static void startRecord(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).startRecord();
    }

    public static void startSendAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).startSendAudio();
    }

    public static void stopDisplay(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).stopDisplay(deviceIdMD5);
    }

    public static void stopRecord(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).stopRecord();
    }

    public static boolean unlockLiveStreamAudio() {
        return DummyDisplayManager.j().s();
    }

    public static void addSteamDisplayCommonCallback(String deviceIdMD5, int index, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((DummyMediaRepository) d.b(deviceIdMD5, DummyMediaRepository.class)).addSteamDisplayCommonCallback(index, streamDisplayCommonCallback);
    }
}
