package com.tplink.libmediaapi.live;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableLong;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libmediaapi.common.apicallback.DoubleTalkStreamCallback;
import com.tplink.libmediaapi.common.apicallback.OnConnectionTypeChangeListener;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayPanoramaCallback;
import com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback;
import com.tplink.libmediaapi.live.repo.LiveMediaRepository;
import com.tplink.libmediaapi.live.repo.TalkMediaRepository;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediamanager.ConnectionTypeManager;
import com.tplink.libtpmediamanager.RelayTimerManager;
import com.tplink.libtpmediamanager.StreamDisplayManager;
import com.tplink.libtpmediamanager.b;
import com.tplink.libtpmediamanager.base.d;
import f20.a;
import java.util.List;
import t70.f;

/* JADX INFO: loaded from: classes6.dex */
public class LiveMediaAPI {
    public static void addDoubleTalkStreamCallback(String deviceIdMD5, DoubleTalkStreamCallback callback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).addDoubleTalkStreamCallback(deviceIdMD5, callback);
    }

    public static void addPanoramaCallback(String deviceIdMD5, StreamDisplayPanoramaCallback streamDisplayPanoramaCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).addPanoramaCallback(streamDisplayPanoramaCallback);
    }

    public static void addSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).addSteamDisplayCommonCallback(streamDisplayCommonCallback);
    }

    public static void allDisplayScreenshotPreview() {
        StreamDisplayManager.l().j();
    }

    public static void bindCallingVariable(@Nullable ObservableBoolean isCalling) {
        RelayTimerManager.INSTANCE.bindCallingVariable(isCalling);
    }

    public static void bindRecordingVariable(@Nullable ObservableBoolean isRecording) {
        RelayTimerManager.INSTANCE.bindRecordingVariable(isRecording);
    }

    public static void changePreviewResolutions(String deviceIdMD5, BitStreamType resolution, String audio) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).changePreviewResolutions(deviceIdMD5, resolution, audio);
    }

    public static void clearCommonCallback(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).clearCommonCallback();
    }

    public static List<Object> commitModifyStatistics(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return null;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).commitModifyStatistics(deviceIdMD5);
    }

    public static void commitNatStatistics(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).commitNatStatistics();
    }

    public static void createLiveRelayPreConnection(String deviceIdMD5) {
        f.n().l(deviceIdMD5);
    }

    public static void destroyAllDisplayAndStream() {
        for (String str : StreamDisplayManager.l().m()) {
            stopDisplay(str);
            clearCommonCallback(str);
        }
        StreamDisplayManager.l().y();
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

    public static void disableRelayTimer() {
        RelayTimerManager.INSTANCE.disableRelayTimer();
    }

    public static void enableRelayTimer() {
        RelayTimerManager.INSTANCE.enableRelayTimer();
    }

    public static void enableSnapPanorama(String deviceIdMD5, boolean enable) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).enableSnapPanorama(enable);
    }

    public static ObservableBoolean getCallingObservable() {
        return RelayTimerManager.INSTANCE.getCallingObservable();
    }

    public static int getConnectType(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return -1;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).getConnectType();
    }

    public static int getConnectionType(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return -1;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).getConnectionType(deviceIdMD5);
    }

    public static int getMultiDeviceTimeoutSeconds() {
        RelayTimerManager relayTimerManager = RelayTimerManager.INSTANCE;
        return 120;
    }

    public static List<String> getPlayingDevices() {
        return StreamDisplayManager.l().m();
    }

    public static ObservableLong getRecordDuration(String deviceIdMD5) {
        return TextUtils.isEmpty(deviceIdMD5) ? new ObservableLong() : ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).getRecordDuration();
    }

    public static ObservableBoolean getRecordingObservable() {
        return RelayTimerManager.INSTANCE.getRecordingObservable();
    }

    public static int getSingleDeviceTimeoutSeconds() {
        RelayTimerManager relayTimerManager = RelayTimerManager.INSTANCE;
        return 300;
    }

    public static boolean hasClientPlayingProperly() {
        return StreamDisplayManager.l().p();
    }

    public static boolean hasDoubleTalkClientAlive() {
        return b.f().g();
    }

    public static boolean isDoubleTalkClientAlive(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).isDoubleTalkAlive();
    }

    public static boolean isPanoramaing(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).isPanoramaing();
    }

    public static boolean isPlayingProperly(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).isPlayingProperly();
    }

    public static boolean isRecording(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).isRecording();
    }

    public static ObservableBoolean isRecordingObservable(String deviceIdMD5) {
        return TextUtils.isEmpty(deviceIdMD5) ? new ObservableBoolean() : ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).isRecordingObservable();
    }

    public static void keepDoubleTalk(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).keepDoubleTalk(deviceIdMD5);
    }

    public static float locatePosition(int angle, int x11, int width) {
        return LiveMediaRepository.locatePosition(angle, x11, width);
    }

    public static boolean lockLiveStreamAudio() {
        return StreamDisplayManager.l().r();
    }

    public static void muteAudio(String deviceIdMD5, boolean isMute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).muteAudio(deviceIdMD5, isMute);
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
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).muteVolume(deviceIdMD5, isMute);
    }

    public static void notifyAudioProcess(String deviceIdMD5, boolean useAec) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).notifyAudioProcess(useAec);
    }

    public static void onDetectPipeCleanup() {
        f.n().q();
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

    public static void openDoubleTalkClient(String deviceIdMD5, String talkMode) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).openDoubleTalkClient(deviceIdMD5, talkMode);
    }

    public static void pause(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).pause();
    }

    public static void pauseSendAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).pauseSendAudio();
    }

    public static void previewCapture(String deviceIdMD5, MutableLiveData<x40.f<String>> result) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).previewCapture(result);
    }

    public static void previewScreenShot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).previewScreenShot();
    }

    public static void releaseStream(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).releaseStream(deviceIdMD5);
    }

    public static void removePanoramaCallback(String deviceIdMD5, StreamDisplayPanoramaCallback streamDisplayPanoramaCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).removePanoramaCallback(streamDisplayPanoramaCallback);
    }

    public static void removeSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).removeSteamDisplayCommonCallback(streamDisplayCommonCallback);
    }

    public static void resetPipeErrorStatus() {
        f.n().y();
        uc0.f.c().h();
    }

    public static void resume(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).resume();
    }

    public static void setConnectionTypeListener(OnConnectionTypeChangeListener listener) {
        if (listener != null) {
            ConnectionTypeManager.INSTANCE.setListener(new a(listener));
        } else {
            ConnectionTypeManager.INSTANCE.setListener(null);
        }
    }

    public static void setConnectionTypeListenerEnable(boolean isEnable) {
        ConnectionTypeManager.INSTANCE.setEnabled(isEnable);
    }

    public static void setDetectRegionOption(String deviceIdMD5, boolean option) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).setDetectRegionOption(option);
    }

    public static void setDisableTouchEvent(String deviceIdMD5, boolean disable) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).setDisableTouchEvent(disable);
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
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).setOnSurfaceClickListener(listener);
    }

    public static void setOnSurfaceLongClickListener(String deviceIdMD5, View.OnLongClickListener longClickListener) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).setOnSurfaceLongClickListener(longClickListener);
    }

    public static void setPlayInPreviewPage(boolean preview) {
        RelayTimerManager.INSTANCE.setPlayInPreviewPage(preview);
    }

    public static void setStreamControlNotificationCallback(String deviceIdMD5, StreamNotificationCallback notificationCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).setStreamControlNotificationCallback(deviceIdMD5, notificationCallback);
    }

    public static void setUseDetectTextLabel(String deviceIdMD5, boolean option) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).setUseDetectTextLabel(option);
    }

    public static void setVolume(String deviceIdMD5, int volume) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((TalkMediaRepository) d.b(deviceIdMD5, TalkMediaRepository.class)).setVolume(volume);
    }

    public static void snapshot(String deviceIdMD5, MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).snapshot(result);
    }

    public static void snapshotTmp(String deviceIdMD5, MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).snapshotTmp(result);
    }

    public static void startHoldToTalk(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).startHoldToTalk();
    }

    public static void startLiveStreamDisplay(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).startLiveStreamDisplay(deviceIdMD5, container, resolutionType);
    }

    public static boolean startPanorama(String deviceIdMD5, int number, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).startPanorama(number, angle, fov, k11, d11, capturePanoramic);
    }

    public static void startRecord(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).startRecord();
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
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).stopDisplay(deviceIdMD5);
    }

    public static void stopHoldToTalk(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).stopHoldToTalk();
    }

    public static void stopKeepDoubleTalk(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).stopKeepDoubleTalk(deviceIdMD5);
    }

    public static void stopNetworkStatics(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).stopNetworkStatics();
    }

    public static void stopPanorama(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).stopPanorama();
    }

    public static void stopRecord(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).stopRecord();
    }

    public static boolean unlockLiveStreamAudio() {
        return StreamDisplayManager.l().z();
    }

    public static void updateAudioVolume(String deviceIdMD5, float volume) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).updateAudioVolume(volume);
    }

    public static void addSteamDisplayCommonCallback(String deviceIdMD5, int index, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).addSteamDisplayCommonCallback(index, streamDisplayCommonCallback);
    }

    public static void snapshot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).snapshot();
    }

    public static boolean startPanorama(String deviceIdMD5, int number, int angle, float fov, double[] k11, double[] d11) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((LiveMediaRepository) d.b(deviceIdMD5, LiveMediaRepository.class)).startPanorama(number, angle, fov, k11, d11, false);
    }
}
