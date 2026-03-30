package com.tplink.libmediaapi.live.repo;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediamanager.DummyDisplayManager;
import com.tplink.libtpmediamanager.PreviewDisplayManager;
import com.tplink.libtpmediamanager.StreamDisplayManager;
import com.tplink.libtpmediastatistics.StatisticsManager;
import com.tplink.libtpmediastatistics.bean.StatisticsCameraDevice;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewMediaRepository extends com.tplink.libtpmediamanager.base.b {
    private final oc0.a commonCallback;
    private final ArrayList<WeakReference<StreamDisplayCommonCallback>> streamDisplayCommonCallbacks;

    /* JADX INFO: renamed from: com.tplink.libmediaapi.live.repo.PreviewMediaRepository$1, reason: invalid class name */
    class AnonymousClass1 implements oc0.a {
        AnonymousClass1() {
        }

        @Override // oc0.a
        public void changeVideoBitStreamType(final String deviceIDMD5, final BitStreamType bitStreamType, final boolean success, final int errorCode) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.a1
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).changeVideoBitStreamType(deviceIDMD5, bitStreamType, success, errorCode);
                }
            });
        }

        @Override // oc0.a
        public void displayDestroy() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new c());
        }

        @Override // oc0.a
        public void displayNetworkSpeed(final float kBs) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.t0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).displayNetworkSpeed(kBs);
                }
            });
        }

        @Override // oc0.a
        public void framePerSecond(final String deviceIDMD5, final int fps) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.b1
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).framePerSecond(deviceIDMD5, fps);
                }
            });
        }

        @Override // oc0.a
        public void hideLoadingView() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new s());
        }

        @Override // oc0.a
        public void onSnapshotComplete(final String uri) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.y0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onSnapshotComplete(uri);
                }
            });
        }

        @Override // oc0.a
        public void onStreamFinish() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new o());
        }

        @Override // oc0.a
        public void onVisionScaleChanged(final float scaleRadio) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.w0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onVisionScaleChanged(scaleRadio);
                }
            });
        }

        @Override // oc0.a
        public void playFatalException(final Exception e11) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.u0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).playFatalException(e11);
                }
            });
        }

        @Override // oc0.a
        public void recordFailed(final int errorCode) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.z0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordFailed(errorCode);
                }
            });
        }

        @Override // oc0.a
        public void recordProgress(final long recordTime) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.v0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordProgress(recordTime);
                }
            });
        }

        @Override // oc0.a
        public void recordStart() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new r());
        }

        @Override // oc0.a
        public void recordStop() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new n());
        }

        @Override // oc0.a
        public void recordSuccess(final int recordDuration, final String filePath) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.r0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordSuccess(recordDuration, filePath);
                }
            });
        }

        @Override // oc0.a
        public void relayPreviewTimeLimit(final int timeoutSeconds) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.x0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).relayPreviewTimeLimit(timeoutSeconds);
                }
            });
        }

        @Override // oc0.a
        public void retryResolutions(final BitStreamType bitStreamType) {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.s0
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).retryResolutions(bitStreamType);
                }
            });
        }

        @Override // oc0.a
        public void showLoadingView() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new k());
        }

        @Override // oc0.a
        public void startHoldToTalk() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new a());
        }

        @Override // oc0.a
        public void stopHoldToTalk() {
            PreviewMediaRepository previewMediaRepository = PreviewMediaRepository.this;
            previewMediaRepository.iterate(previewMediaRepository.streamDisplayCommonCallbacks, new m());
        }
    }

    public PreviewMediaRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
        this.streamDisplayCommonCallbacks = new ArrayList<>();
        this.commonCallback = new AnonymousClass1();
    }

    private s70.v getClient() {
        return PreviewDisplayManager.k().m(this.deviceContext.getDeviceIdMd5());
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

    public void clearCommonCallback() {
        this.streamDisplayCommonCallbacks.clear();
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

    public int getConnectType() {
        s70.v client = getClient();
        if (client == null) {
            return -1;
        }
        return client.P();
    }

    public boolean isPlayingProperly() {
        s70.v client = getClient();
        return client != null && client.U().get();
    }

    public void muteAudio(String deviceIdMD5, boolean isMute) {
        PreviewDisplayManager.k().p(deviceIdMD5, isMute);
    }

    public void muteVolume(String deviceIdMD5, boolean isMute) {
        PreviewDisplayManager.k().q(deviceIdMD5, isMute);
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

    public void snapshot() {
        s70.v client = getClient();
        if (client != null) {
            client.x0();
        }
    }

    public void startLiveStreamDisplay(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType) {
        PreviewDisplayManager.k().s(deviceIdMD5, container, resolutionType, StreamDisplayManager.l().q(deviceIdMD5) || DummyDisplayManager.j().l(deviceIdMD5));
    }

    public void stopDisplay(String deviceIdMD5) {
        if (!(StreamDisplayManager.l().q(deviceIdMD5) || DummyDisplayManager.j().l(deviceIdMD5))) {
            ab0.x.P0().C1(deviceIdMD5);
        }
        PreviewDisplayManager.k().t(deviceIdMD5);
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

    @Override // com.tplink.libtpmediamanager.base.b
    public void onCleared() {
    }
}
