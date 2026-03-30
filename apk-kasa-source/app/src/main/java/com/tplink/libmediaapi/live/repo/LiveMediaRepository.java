package com.tplink.libmediaapi.live.repo;

import android.graphics.Bitmap;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableLong;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libmediaapi.common.apicallback.OnConnectionTypeChangeListener;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayPanoramaCallback;
import com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.MotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;
import com.tplink.libtpmediamanager.ConnectionTypeManager;
import com.tplink.libtpmediamanager.DummyDisplayManager;
import com.tplink.libtpmediamanager.PreviewDisplayManager;
import com.tplink.libtpmediamanager.StreamDisplayManager;
import com.tplink.libtpmediamanager.live.LiveMediaBaseRepository;
import com.tplink.libtpmediastatistics.StatisticsManager;
import com.tplink.libtpmediastatistics.bean.StatisticsCameraDevice;
import com.tplink.libtpmediastatistics.stat.BasicConnInfo;
import com.tplink.libtpmediastatistics.stat.ConnInfoCollect;
import com.tplink.libtpmediastatistics.stat.ConnectResult;
import com.tplink.libtpmediastatistics.stat.StatInstance;
import com.tplink.libtpmediastatistics.stat.StatStreamType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LiveMediaRepository extends LiveMediaBaseRepository {
    private final oc0.a commonCallback;
    private final oc0.b panoramaCallback;
    private final ArrayList<WeakReference<StreamDisplayPanoramaCallback>> panoramaCallbacks;
    private final ArrayList<WeakReference<StreamDisplayCommonCallback>> streamDisplayCommonCallbacks;
    private StreamNotificationCallback streamNotificationCallback;

    /* JADX INFO: renamed from: com.tplink.libmediaapi.live.repo.LiveMediaRepository$1, reason: invalid class name */
    class AnonymousClass1 implements oc0.a {
        AnonymousClass1() {
        }

        @Override // oc0.a
        public void changeVideoBitStreamType(final String deviceIDMD5, final BitStreamType bitStreamType, final boolean success, final int errorCode) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.k0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).changeVideoBitStreamType(deviceIDMD5, bitStreamType, success, errorCode);
                }
            });
        }

        @Override // oc0.a
        public void displayDestroy() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.e0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).displayDestroy();
                }
            });
        }

        @Override // oc0.a
        public void displayNetworkSpeed(final float kBs) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.i0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).displayNetworkSpeed(kBs);
                }
            });
        }

        @Override // oc0.a
        public void framePerSecond(final String deviceIDMD5, final int fps) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.m0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).framePerSecond(deviceIDMD5, fps);
                }
            });
        }

        @Override // oc0.a
        public void hideLoadingView() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.x
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).hideLoadingView();
                }
            });
        }

        @Override // oc0.a
        public void onSnapshotComplete(final String uri) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.b0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onSnapshotComplete(uri);
                }
            });
        }

        @Override // oc0.a
        public void onStreamFinish() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.c0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onStreamFinish();
                }
            });
        }

        @Override // oc0.a
        public void onVisionScaleChanged(final float scaleRadio) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.g0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onVisionScaleChanged(scaleRadio);
                }
            });
        }

        @Override // oc0.a
        public void playFatalException(final Exception e11) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.z
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).playFatalException(e11);
                }
            });
        }

        @Override // oc0.a
        public void recordFailed(final int errorCode) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.h0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordFailed(errorCode);
                }
            });
        }

        @Override // oc0.a
        public void recordProgress(final long recordTime) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.d0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordProgress(recordTime);
                }
            });
        }

        @Override // oc0.a
        public void recordStart() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.a0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordStart();
                }
            });
        }

        @Override // oc0.a
        public void recordStop() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.w
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordStop();
                }
            });
        }

        @Override // oc0.a
        public void recordSuccess(final int recordDuration, final String filePath) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.j0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordSuccess(recordDuration, filePath);
                }
            });
        }

        @Override // oc0.a
        public void relayPreviewTimeLimit(final int timeoutSeconds) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.f0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).relayPreviewTimeLimit(timeoutSeconds);
                }
            });
        }

        @Override // oc0.a
        public void retryResolutions(final BitStreamType bitStreamType) {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.l0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).retryResolutions(bitStreamType);
                }
            });
        }

        @Override // oc0.a
        public void showLoadingView() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.v
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).showLoadingView();
                }
            });
        }

        @Override // oc0.a
        public void startHoldToTalk() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.y
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).startHoldToTalk();
                }
            });
        }

        @Override // oc0.a
        public void stopHoldToTalk() {
            LiveMediaRepository liveMediaRepository = LiveMediaRepository.this;
            liveMediaRepository.iterate(liveMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.n0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).stopHoldToTalk();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.tplink.libmediaapi.live.repo.LiveMediaRepository$2, reason: invalid class name */
    class AnonymousClass2 implements oc0.b {
        AnonymousClass2() {
        }

        @Override // oc0.b
        public void onPanoFailed(final int errorCode, final String msg) {
            LiveMediaRepository.iteratePanorama(LiveMediaRepository.this.panoramaCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.q0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayPanoramaCallback) obj).onPanoFailed(errorCode, msg);
                }
            });
        }

        @Override // oc0.b
        public void onPanoProcess(final int width, final int height, final int stride, final float progress) {
            LiveMediaRepository.iteratePanorama(LiveMediaRepository.this.panoramaCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.o0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayPanoramaCallback) obj).onPanoProcess(width, height, stride, progress);
                }
            });
        }

        @Override // oc0.b
        public void onPanoSuccess(final String imagePath, final int angle, final int width, final int height, final boolean isCapture) {
            LiveMediaRepository.iteratePanorama(LiveMediaRepository.this.panoramaCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.p0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayPanoramaCallback) obj).onPanoSuccess(imagePath, angle, width, height, isCapture);
                }
            });
        }
    }

    public LiveMediaRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
        this.streamDisplayCommonCallbacks = new ArrayList<>();
        this.panoramaCallbacks = new ArrayList<>();
        this.commonCallback = new AnonymousClass1();
        this.panoramaCallback = new AnonymousClass2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iterate(ArrayList<WeakReference<StreamDisplayCommonCallback>> streamDisplayCommonCallbacks, w70.a<StreamDisplayCommonCallback> callBackIterator) {
        if (streamDisplayCommonCallbacks == null || streamDisplayCommonCallbacks.size() <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < streamDisplayCommonCallbacks.size()) {
            WeakReference<StreamDisplayCommonCallback> weakReference = streamDisplayCommonCallbacks.get(i11);
            if (weakReference.get() != null) {
                callBackIterator.a(weakReference.get());
                i11++;
            } else {
                streamDisplayCommonCallbacks.remove(i11);
            }
        }
    }

    public static void iteratePanorama(ArrayList<WeakReference<StreamDisplayPanoramaCallback>> panoramaCallbacks, w70.a<StreamDisplayPanoramaCallback> callBackIterator) {
        if (panoramaCallbacks == null || panoramaCallbacks.size() <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < panoramaCallbacks.size()) {
            WeakReference<StreamDisplayPanoramaCallback> weakReference = panoramaCallbacks.get(i11);
            if (weakReference.get() != null) {
                callBackIterator.a(weakReference.get());
                i11++;
            } else {
                panoramaCallbacks.remove(i11);
            }
        }
    }

    public static float locatePosition(int angle, int x11, int width) {
        return s70.v.X(angle, x11, width);
    }

    public void addPanoramaCallback(StreamDisplayPanoramaCallback streamDisplayPanoramaCallback) {
        if (streamDisplayPanoramaCallback != null) {
            for (int size = this.panoramaCallbacks.size() - 1; size >= 0; size--) {
                StreamDisplayPanoramaCallback streamDisplayPanoramaCallback2 = this.panoramaCallbacks.get(size).get();
                if (streamDisplayPanoramaCallback2 != null && streamDisplayPanoramaCallback2.equals(streamDisplayPanoramaCallback)) {
                    return;
                }
            }
            this.panoramaCallbacks.add(new WeakReference<>(streamDisplayPanoramaCallback));
        }
        s70.v client = getClient();
        if (client != null) {
            client.D(this.panoramaCallback);
        }
    }

    public void addSteamDisplayCommonCallback(StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (streamDisplayCommonCallback != null) {
            for (int size = this.streamDisplayCommonCallbacks.size() - 1; size >= 0; size--) {
                StreamDisplayCommonCallback streamDisplayCommonCallback2 = this.streamDisplayCommonCallbacks.get(size).get();
                if (streamDisplayCommonCallback2 != null && streamDisplayCommonCallback2.equals(streamDisplayCommonCallback)) {
                    return;
                }
            }
            this.streamDisplayCommonCallbacks.add(new WeakReference<>(streamDisplayCommonCallback));
        }
        s70.v client = getClient();
        if (client != null) {
            client.F(this.commonCallback);
        }
    }

    public void allDisplayScreenshotPreview() {
        StreamDisplayManager.l().j();
    }

    public void changePreviewResolutions(String deviceIdMD5, BitStreamType resolution, String audio) {
        StreamDisplayManager.l().k(deviceIdMD5, resolution, null);
    }

    public void clearCommonCallback() {
        this.streamDisplayCommonCallbacks.clear();
    }

    public List<Object> commitModifyStatistics(String deviceIdMD5) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, StatStreamType>> it = StatStreamType.entrySet().iterator();
        while (it.hasNext()) {
            StatStreamType value = it.next().getValue();
            BasicConnInfo basicConnInfoRemoveBasicConnInfo = StatInstance.getInstance().removeBasicConnInfo(deviceIdMD5, value);
            ConnInfoCollect connInfoCollectRemoveConnInfoCollect = StatInstance.getInstance().removeConnInfoCollect(deviceIdMD5, value);
            if (basicConnInfoRemoveBasicConnInfo != null) {
                ConnectResult rVar = ConnectResult.parser(basicConnInfoRemoveBasicConnInfo);
                if (connInfoCollectRemoveConnInfoCollect != null) {
                    rVar.setLocalConnInfoList(connInfoCollectRemoveConnInfoCollect.getLocalConnInfoList());
                    rVar.setUpnpConnInfoList(connInfoCollectRemoveConnInfoCollect.getUpnpConnInfoList());
                    rVar.setP2pConnInfoList(connInfoCollectRemoveConnInfoCollect.getP2pConnInfoList());
                    rVar.setRelayConnInfoList(connInfoCollectRemoveConnInfoCollect.getRelayConnInfoList());
                }
                arrayList.add(rVar);
            }
        }
        return arrayList;
    }

    public void commitNatStatistics() {
        TPMediaDeviceContext tPMediaDeviceContext = this.deviceContext;
        if (tPMediaDeviceContext == null || tPMediaDeviceContext.getDevice() == null) {
            return;
        }
        StatisticsCameraDevice statisticsCameraDevice = new StatisticsCameraDevice();
        statisticsCameraDevice.setDeviceId(this.deviceContext.getDevice().getDeviceId());
        statisticsCameraDevice.setModel(this.deviceContext.getDevice().getModel());
        statisticsCameraDevice.setLocalOnly(this.deviceContext.getDevice().isDeviceLocal());
        statisticsCameraDevice.setDeviceIdMD5(this.deviceContext.getDevice().getDeviceIdMd5());
        statisticsCameraDevice.setSoftwareVersion(this.deviceContext.getDevice().getSoftwareVer());
        StatisticsManager.getInstance().sendFeedback(statisticsCameraDevice);
    }

    public void enableSnapPanorama(boolean enable) {
        s70.v client = getClient();
        if (client != null) {
            client.O(enable);
        }
    }

    public int getConnectType() {
        s70.v client = getClient();
        if (client == null) {
            return -1;
        }
        return client.P();
    }

    public int getConnectionType(String deviceIdMD5) {
        return ConnectionTypeManager.INSTANCE.get(deviceIdMD5);
    }

    public List<String> getPlayingDevices() {
        return StreamDisplayManager.l().m();
    }

    public ObservableLong getRecordDuration() {
        s70.v client = getClient();
        return client == null ? new ObservableLong() : client.Q();
    }

    public boolean isPanoramaing() {
        s70.v client = getClient();
        if (client != null) {
            return client.T();
        }
        return false;
    }

    public boolean isPlayingProperly() {
        s70.v client = getClient();
        return client != null && client.U().get();
    }

    public boolean isRecording() {
        s70.v client = getClient();
        return client != null && client.V().get();
    }

    public ObservableBoolean isRecordingObservable() {
        s70.v client = getClient();
        if (client == null) {
            return null;
        }
        return client.V();
    }

    public void keepDoubleTalk(String deviceIdMD5) {
        ab0.x.P0().Y0(deviceIdMD5);
    }

    public boolean lockLiveStreamAudio() {
        return StreamDisplayManager.l().r();
    }

    public void muteAudio(String deviceIdMD5, boolean isMute) {
        StreamDisplayManager.l().s(deviceIdMD5, isMute);
    }

    public void muteVolume(String deviceIdMD5, boolean isMute) {
        StreamDisplayManager.l().t(deviceIdMD5, isMute);
    }

    public void notifyAudioProcess(boolean useAec) {
        s70.v client = getClient();
        if (client != null) {
            client.Z(useAec);
        }
    }

    public void pause() {
        s70.v client = getClient();
        if (client != null) {
            client.e0();
        }
    }

    public void previewCapture(MutableLiveData<x40.f<String>> result) {
        s70.v client = getClient();
        if (client != null) {
            client.g0(result);
        }
    }

    public void previewScreenShot() {
        s70.v client = getClient();
        if (client != null) {
            client.h0();
        }
    }

    public void releaseStream(String deviceIdMD5) {
        ab0.x.P0().C1(deviceIdMD5);
    }

    public void removePanoramaCallback(StreamDisplayPanoramaCallback streamDisplayPanoramaCallback) {
        s70.v client;
        boolean z11 = true;
        if (streamDisplayPanoramaCallback != null) {
            int size = this.panoramaCallbacks.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (streamDisplayPanoramaCallback.equals(this.panoramaCallbacks.get(size).get())) {
                    this.panoramaCallbacks.set(size, new WeakReference<>(null));
                    break;
                }
                size--;
            }
        }
        int size2 = this.panoramaCallbacks.size() - 1;
        while (true) {
            if (size2 < 0) {
                break;
            }
            if (this.panoramaCallbacks.get(size2).get() != null) {
                z11 = false;
                break;
            }
            size2--;
        }
        if (!z11 || (client = getClient()) == null) {
            return;
        }
        client.i0(this.panoramaCallback);
    }

    public void removeSteamDisplayCommonCallback(StreamDisplayCommonCallback streamDisplayCommonCallback) {
        s70.v client;
        boolean z11 = true;
        if (streamDisplayCommonCallback != null) {
            int size = this.streamDisplayCommonCallbacks.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (streamDisplayCommonCallback.equals(this.streamDisplayCommonCallbacks.get(size).get())) {
                    this.streamDisplayCommonCallbacks.set(size, new WeakReference<>(null));
                    break;
                }
                size--;
            }
        }
        int size2 = this.streamDisplayCommonCallbacks.size() - 1;
        while (true) {
            if (size2 < 0) {
                break;
            }
            if (this.streamDisplayCommonCallbacks.get(size2).get() != null) {
                z11 = false;
                break;
            }
            size2--;
        }
        if (!z11 || (client = getClient()) == null) {
            return;
        }
        client.j0(this.commonCallback);
    }

    public void resume() {
        s70.v client = getClient();
        if (client != null) {
            client.k0();
        }
    }

    public void setConnectionTypeListener(OnConnectionTypeChangeListener listener) {
        if (listener != null) {
            ConnectionTypeManager.INSTANCE.setListener(new f20.a(listener));
        } else {
            ConnectionTypeManager.INSTANCE.setListener(null);
        }
    }

    public void setConnectionTypeListenerEnable(boolean isEnable) {
        ConnectionTypeManager.INSTANCE.setEnabled(isEnable);
    }

    public void setDetectRegionOption(boolean option) {
        s70.v client = getClient();
        if (client != null) {
            client.q0(option);
        }
    }

    public void setDisableTouchEvent(boolean disable) {
        s70.v client = getClient();
        if (client != null) {
            client.r0(disable);
        }
    }

    public void setOnSurfaceClickListener(View.OnClickListener listener) {
        s70.v client = getClient();
        if (client != null) {
            client.t0(listener);
        }
    }

    public void setOnSurfaceLongClickListener(View.OnLongClickListener listener) {
        s70.v client = getClient();
        if (client != null) {
            client.u0(listener);
        }
    }

    public void setStreamControlNotificationCallback(String deviceIdMD5, StreamNotificationCallback notificationCallback) {
        this.streamNotificationCallback = notificationCallback;
        StreamDisplayManager.l().u(deviceIdMD5, new com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback() { // from class: com.tplink.libmediaapi.live.repo.LiveMediaRepository.3
            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveDeviceLockedInfo(String deviceIdMD52, DeviceLockedInfo deviceLockedInfo) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onReceiveDeviceLockedInfo(deviceIdMD52, deviceLockedInfo);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveLensMaskInfo(String deviceIdMD52, boolean lensMaskStatus) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onReceiveLensMaskInfo(deviceIdMD52, lensMaskStatus);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveMotorStatus(String deviceIdMD52, MotorStatus status) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onReceiveMotorStatus(deviceIdMD52, status);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveStreamFinish(String deviceIdMD52, String reason) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onReceiveStreamFinish(deviceIdMD52, reason);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveStreamStatus(String deviceIdMD52, StreamStatus status) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onReceiveStreamStatus(deviceIdMD52, status);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveWhiteLampInfo(String deviceIdMD52, WhiteLampInfo whiteLampInfo) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onReceiveWhiteLampInfo(deviceIdMD52, whiteLampInfo);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onStreamBitrateChange(String deviceIdMD52, int bitrate, int reason) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onStreamBitrateChange(deviceIdMD52, bitrate, reason);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onStreamResolutionChange(String deviceIdMD52, String resolution) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.onStreamResolutionChange(deviceIdMD52, resolution);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void updatePatrolAction(String deviceIdMD52, boolean isPatrolling) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.updatePatrolAction(deviceIdMD52, isPatrolling);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void updatePatrolPoint(String deviceIdMD52, int index) {
                if (LiveMediaRepository.this.streamNotificationCallback != null) {
                    LiveMediaRepository.this.streamNotificationCallback.updatePatrolPoint(deviceIdMD52, index);
                }
            }
        });
    }

    public void setUseDetectTextLabel(boolean option) {
        s70.v client = getClient();
        if (client != null) {
            client.w0(option);
        }
    }

    public void snapshot(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        s70.v client = getClient();
        if (client != null) {
            client.y0(result);
        }
    }

    public void snapshotTmp(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        s70.v client = getClient();
        if (client != null) {
            client.z0(result);
        }
    }

    public void startHoldToTalk() {
        s70.v client = getClient();
        if (client != null) {
            tc0.b.a(client.R(), new w70.a() { // from class: com.tplink.libmediaapi.live.repo.u
                @Override // w70.a
                public final void a(Object obj) {
                    ((oc0.a) obj).startHoldToTalk();
                }
            });
        }
    }

    public void startLiveStreamDisplay(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType) {
        StreamDisplayManager.l().w(deviceIdMD5, container, resolutionType, DummyDisplayManager.j().l(deviceIdMD5) || PreviewDisplayManager.k().o(deviceIdMD5));
    }

    public boolean startPanorama(int number, int angle, float fov, double[] k11, double[] d11, boolean capturePanoramic) {
        s70.v client = getClient();
        if (client != null) {
            return client.B0(number, angle, fov, k11, d11, capturePanoramic);
        }
        return false;
    }

    public void startRecord() {
        s70.v client = getClient();
        if (client != null) {
            client.C0();
        }
    }

    public void stopDisplay(String deviceIdMD5) {
        boolean zL = DummyDisplayManager.j().l(deviceIdMD5);
        if (!(zL || PreviewDisplayManager.k().o(deviceIdMD5))) {
            ab0.x.P0().C1(deviceIdMD5);
        }
        if (!zL) {
            ab0.x.P0().z1(deviceIdMD5);
        }
        StreamDisplayManager.l().x(deviceIdMD5);
    }

    public void stopHoldToTalk() {
        s70.v client = getClient();
        if (client != null) {
            tc0.b.a(client.R(), new w70.a() { // from class: com.tplink.libmediaapi.live.repo.t
                @Override // w70.a
                public final void a(Object obj) {
                    ((oc0.a) obj).stopHoldToTalk();
                }
            });
        }
    }

    public void stopKeepDoubleTalk(String deviceIdMD5) {
        ab0.x.P0().V1(deviceIdMD5);
    }

    public void stopNetworkStatics() {
        s70.v client = getClient();
        if (client != null) {
            client.D0();
        }
    }

    public void stopPanorama() {
        s70.v client = getClient();
        if (client != null) {
            client.E0();
        }
    }

    public void stopRecord() {
        s70.v client = getClient();
        if (client != null) {
            client.F0();
        }
    }

    public boolean unlockLiveStreamAudio() {
        return StreamDisplayManager.l().z();
    }

    public void updateAudioVolume(float volume) {
        s70.v client = getClient();
        if (client != null) {
            client.H0(volume);
        }
    }

    public void snapshot() {
        s70.v client = getClient();
        if (client != null) {
            client.x0();
        }
    }

    public void addSteamDisplayCommonCallback(int index, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (streamDisplayCommonCallback != null) {
            for (int size = this.streamDisplayCommonCallbacks.size() - 1; size >= 0; size--) {
                StreamDisplayCommonCallback streamDisplayCommonCallback2 = this.streamDisplayCommonCallbacks.get(size).get();
                if (streamDisplayCommonCallback2 != null && streamDisplayCommonCallback2.equals(streamDisplayCommonCallback)) {
                    return;
                }
            }
            this.streamDisplayCommonCallbacks.add(index, new WeakReference<>(streamDisplayCommonCallback));
        }
        s70.v client = getClient();
        if (client != null) {
            client.E(index, this.commonCallback);
        }
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void loadCacheData() {
    }
}
