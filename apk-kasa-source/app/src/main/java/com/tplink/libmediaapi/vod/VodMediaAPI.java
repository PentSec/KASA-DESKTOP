package com.tplink.libmediaapi.vod;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback;
import com.tplink.libmediaapi.common.apicallback.VodStreamDisplayCallback;
import com.tplink.libmediaapi.vod.repo.VodMediaRepository;
import com.tplink.libtpmediamanager.RelayTimerManager;
import com.tplink.libtpmediamanager.base.d;
import v60.a;
import x40.f;

/* JADX INFO: loaded from: classes6.dex */
public class VodMediaAPI {
    public static void addSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).addSteamDisplayCommonCallback(deviceIdMD5, streamDisplayCommonCallback);
    }

    public static void bindCallingVariable(@Nullable ObservableBoolean isCalling) {
        RelayTimerManager.INSTANCE.bindCallingVariable(isCalling);
    }

    public static void bindRecordingVariable(@Nullable ObservableBoolean isRecording) {
        RelayTimerManager.INSTANCE.bindRecordingVariable(isRecording);
    }

    public static void changeVodPlayRate(String deviceIdMD5, String scale, long currentPlayTime) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).changeVodPlayRate(deviceIdMD5, scale, currentPlayTime);
    }

    public static void clearPlayerCache(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).clearPlayerCache();
    }

    public static void disableRelayTimer() {
        RelayTimerManager.INSTANCE.disableRelayTimer();
    }

    public static void downloadImageIntoView(x60.d info, ImageView view, int placeDrawable) {
        if (info == null || TextUtils.isEmpty(info.b())) {
            return;
        }
        ((VodMediaRepository) d.b(info.b(), VodMediaRepository.class)).downloadImageIntoView(info, view, placeDrawable);
    }

    public static void enableRelayTimer() {
        RelayTimerManager.INSTANCE.enableRelayTimer();
    }

    public static void filterVodStreamDisplay(String deviceIdMD5, int userId, long playTimestamp, String scale, @NonNull int[] eventType) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).filterVodStreamDisplay(deviceIdMD5, userId, playTimestamp, scale, eventType);
    }

    public static ObservableBoolean getCallingObservable() {
        return RelayTimerManager.INSTANCE.getCallingObservable();
    }

    public static int getMultiDeviceTimeoutSeconds() {
        RelayTimerManager relayTimerManager = RelayTimerManager.INSTANCE;
        return 120;
    }

    public static ObservableBoolean getRecordingObservable() {
        return RelayTimerManager.INSTANCE.getRecordingObservable();
    }

    public static int getSingleDeviceTimeoutSeconds() {
        RelayTimerManager relayTimerManager = RelayTimerManager.INSTANCE;
        return 300;
    }

    public static boolean isFlushing(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).isFlushing();
    }

    public static boolean isStreamAlive(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        return ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).isStreamAlive(deviceIdMD5);
    }

    public static void muteAudio(String deviceIdMD5, boolean mute) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).muteAudio(mute);
    }

    public static void pauseDisplay(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).pauseDisplay();
    }

    public static void releaseDownloadImage() {
        a.b().c();
    }

    public static void releaseStream(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).releaseStream(deviceIdMD5);
    }

    public static void resumeDisplay(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).resumeDisplay();
    }

    public static void seekVodStreamDisplay(String deviceIdMD5, int userId, long playTimestamp, String scale) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).seekVodStreamDisplay(deviceIdMD5, userId, playTimestamp, scale);
    }

    public static void setDisableTouchEvent(String deviceIdMD5, boolean disable) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).setDisableTouchEvent(disable);
    }

    public static void setPlayInPreviewPage(boolean preview) {
        RelayTimerManager.INSTANCE.setPlayInPreviewPage(preview);
    }

    public static void setStreamControlNotificationCallback(String deviceIdMD5, StreamNotificationCallback notificationCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).setStreamControlNotificationCallback(deviceIdMD5, notificationCallback);
    }

    public static void setVodStreamDisplayCallback(String deviceIdMD5, VodStreamDisplayCallback vodStreamDisplayCallback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).setVodStreamDisplayCallback(vodStreamDisplayCallback);
    }

    public static void snapshot(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).snapshot();
    }

    public static void snapshotTmp(String deviceIdMD5, MutableLiveData<f<Pair<Bitmap, String>>> result) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).snapshotTmp(result);
    }

    public static void startRecord(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).startRecord();
    }

    public static void startVodStreamDisplay(String deviceIdMD5, ViewGroup container, long playTimestamp, int userId, int[] eventType, String scale) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).startVodStreamDisplay(deviceIdMD5, container, playTimestamp, userId, eventType, scale);
    }

    public static void stopDisplay(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).stopDisplay(deviceIdMD5);
    }

    public static void stopRecord(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).stopRecord();
    }

    public static void snapshot(String deviceIdMD5, MutableLiveData<f<Pair<Bitmap, String>>> result) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).snapshot(result);
    }

    public static void startVodStreamDisplay(String deviceIdMD5, ViewGroup container, long playTimestamp, int userId, int[] eventType, String scale, boolean supportFilter) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((VodMediaRepository) d.b(deviceIdMD5, VodMediaRepository.class)).startVodStreamDisplay(deviceIdMD5, container, playTimestamp, userId, eventType, scale, supportFilter);
    }
}
