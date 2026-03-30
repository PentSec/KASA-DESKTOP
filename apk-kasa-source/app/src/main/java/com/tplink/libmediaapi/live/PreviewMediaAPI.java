package com.tplink.libmediaapi.live;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.live.repo.PreviewMediaRepository;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediamanager.PreviewDisplayManager;
import com.tplink.libtpmediamanager.RelayTimerManager;
import com.tplink.libtpmediamanager.b;
import com.tplink.libtpmediamanager.base.d;
import java.util.List;
import t70.f;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewMediaAPI {
    public static void addSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).addSteamDisplayCommonCallback(streamDisplayCommonCallback);
    }

    public static void allDisplayScreenshotPreview() {
        PreviewDisplayManager.k().j();
    }

    public static void clearCommonCallback(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).clearCommonCallback();
    }

    public static void commitNatStatistics(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).commitNatStatistics();
    }

    public static void destroyAllDisplayAndStream() {
        for (String str : PreviewDisplayManager.k().l()) {
            stopDisplay(str);
            clearCommonCallback(str);
        }
        PreviewDisplayManager.k().u();
    }

    public static void destroyAllDisplayAndStreamExcept(String deviceIDMD5) {
        if (deviceIDMD5 == null) {
            destroyAllDisplayAndStream();
        } else {
            for (String str : PreviewDisplayManager.k().l()) {
                if (!deviceIDMD5.equals(str)) {
                    stopDisplay(str);
                    clearCommonCallback(str);
                }
            }
        }
        PreviewDisplayManager.k().u();
    }

    public static void destroyAllDoubleTalkClient() {
        b.f().c();
    }

    public static void disableRelayTimer() {
        RelayTimerManager.INSTANCE.disableRelayTimer();
    }

    public static void enableRelayTimer() {
        RelayTimerManager.INSTANCE.enableRelayTimer();
    }

    public static int getConnectType(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return -1;
        }
        return ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).getConnectType();
    }

    public static List<String> getPlayingDevices() {
        return PreviewDisplayManager.k().l();
    }

    public static boolean isPlayingProperly(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).isPlayingProperly();
    }

    public static void muteAudio(String deviceIdMD5, boolean isMute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).muteAudio(deviceIdMD5, isMute);
    }

    public static void muteVolume(String deviceIdMD5, boolean isMute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).muteVolume(deviceIdMD5, isMute);
    }

    public static void onDetectPipePause() {
        f.n().r();
    }

    public static void onDetectPipeResume() {
        f.n().s();
    }

    public static void onNetworkChanged() {
        f.n().y();
        uc0.f.c().h();
        f.n().p();
        f.n().u();
        uc0.f.c().d();
    }

    public static void previewScreenShot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).previewScreenShot();
    }

    public static void releaseStream(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).releaseStream(deviceIdMD5);
    }

    public static void removeSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).removeSteamDisplayCommonCallback(streamDisplayCommonCallback);
    }

    public static void setOnSurfaceClickListener(String deviceIdMD5, View.OnClickListener listener) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).setOnSurfaceClickListener(listener);
    }

    public static void setOnSurfaceLongClickListener(String deviceIdMD5, View.OnLongClickListener longClickListener) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).setOnSurfaceLongClickListener(longClickListener);
    }

    public static void setPlayInPreviewPage(boolean preview) {
        RelayTimerManager.INSTANCE.setPlayInPreviewPage(preview);
    }

    public static void snapshot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).snapshot();
    }

    public static void startLiveStreamDisplay(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).startLiveStreamDisplay(deviceIdMD5, container, resolutionType);
    }

    public static void stopDisplay(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).stopDisplay(deviceIdMD5);
    }

    public static void addSteamDisplayCommonCallback(String deviceIdMD5, int index, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).addSteamDisplayCommonCallback(index, streamDisplayCommonCallback);
    }

    public static void previewScreenShot(String deviceIdMD5, MutableLiveData<x40.f<String>> result) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((PreviewMediaRepository) d.b(deviceIdMD5, PreviewMediaRepository.class)).previewCapture(result);
    }
}
