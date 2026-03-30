package com.tplink.libmediaapi.live.repo;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableLong;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediamanager.DummyDisplayManager;
import com.tplink.libtpmediamanager.PreviewDisplayManager;
import com.tplink.libtpmediamanager.StreamDisplayManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DummyMediaRepository extends com.tplink.libtpmediamanager.base.b {
    private final oc0.a commonCallback;
    private final ArrayList<WeakReference<StreamDisplayCommonCallback>> streamDisplayCommonCallbacks;

    /* JADX INFO: renamed from: com.tplink.libmediaapi.live.repo.DummyMediaRepository$1, reason: invalid class name */
    class AnonymousClass1 implements oc0.a {
        AnonymousClass1() {
        }

        @Override // oc0.a
        public void changeVideoBitStreamType(final String deviceIDMD5, final BitStreamType bitStreamType, final boolean success, final int errorCode) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.g
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).changeVideoBitStreamType(deviceIDMD5, bitStreamType, success, errorCode);
                }
            });
        }

        @Override // oc0.a
        public void displayDestroy() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new c());
        }

        @Override // oc0.a
        public void displayNetworkSpeed(final float kBs) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.b
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).displayNetworkSpeed(kBs);
                }
            });
        }

        @Override // oc0.a
        public void framePerSecond(final String deviceIDMD5, final int fps) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.h
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).framePerSecond(deviceIDMD5, fps);
                }
            });
        }

        @Override // oc0.a
        public void hideLoadingView() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new s());
        }

        @Override // oc0.a
        public void onSnapshotComplete(final String uri) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.f
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onSnapshotComplete(uri);
                }
            });
        }

        @Override // oc0.a
        public void onStreamFinish() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new o());
        }

        @Override // oc0.a
        public void onVisionScaleChanged(final float scaleRadio) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.q
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onVisionScaleChanged(scaleRadio);
                }
            });
        }

        @Override // oc0.a
        public void playFatalException(final Exception e11) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.l
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).playFatalException(e11);
                }
            });
        }

        @Override // oc0.a
        public void recordFailed(final int errorCode) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.p
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordFailed(errorCode);
                }
            });
        }

        @Override // oc0.a
        public void recordProgress(final long recordTime) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.d
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordProgress(recordTime);
                }
            });
        }

        @Override // oc0.a
        public void recordStart() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new r());
        }

        @Override // oc0.a
        public void recordStop() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new n());
        }

        @Override // oc0.a
        public void recordSuccess(final int recordDuration, final String filePath) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.j
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordSuccess(recordDuration, filePath);
                }
            });
        }

        @Override // oc0.a
        public void relayPreviewTimeLimit(final int timeoutSeconds) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.i
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).relayPreviewTimeLimit(timeoutSeconds);
                }
            });
        }

        @Override // oc0.a
        public void retryResolutions(final BitStreamType bitStreamType) {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.live.repo.e
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).retryResolutions(bitStreamType);
                }
            });
        }

        @Override // oc0.a
        public void showLoadingView() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new k());
        }

        @Override // oc0.a
        public void startHoldToTalk() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new a());
        }

        @Override // oc0.a
        public void stopHoldToTalk() {
            DummyMediaRepository dummyMediaRepository = DummyMediaRepository.this;
            dummyMediaRepository.iterate(dummyMediaRepository.streamDisplayCommonCallbacks, new m());
        }
    }

    public DummyMediaRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
        this.streamDisplayCommonCallbacks = new ArrayList<>();
        this.commonCallback = new AnonymousClass1();
    }

    private s70.v getClient() {
        return DummyDisplayManager.j().k(this.deviceContext.getDeviceIdMd5());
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

    public int getConnectType() {
        s70.v client = getClient();
        if (client == null) {
            return -1;
        }
        return client.P();
    }

    public ObservableLong getRecordDuration() {
        s70.v client = getClient();
        return client == null ? new ObservableLong() : client.Q();
    }

    public boolean isPlayingProperly() {
        s70.v client = getClient();
        return client != null && client.U().get();
    }

    public boolean isRecording() {
        s70.v client = getClient();
        return client != null && client.V().get();
    }

    public boolean lockLiveStreamAudio() {
        return DummyDisplayManager.j().m();
    }

    public void muteAudio(String deviceIdMD5, boolean isMute) {
        DummyDisplayManager.j().n(deviceIdMD5, isMute);
    }

    public void muteVolume(String deviceIdMD5, boolean isMute) {
        DummyDisplayManager.j().o(deviceIdMD5, isMute);
    }

    public void notifyAudioProcess(boolean useAec) {
        s70.v client = getClient();
        if (client != null) {
            client.Z(useAec);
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

    public void snapshot() {
        s70.v client = getClient();
        if (client != null) {
            client.x0();
        }
    }

    public void startLiveStreamDisplay(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType) {
        DummyDisplayManager.j().q(deviceIdMD5, container, resolutionType, StreamDisplayManager.l().q(deviceIdMD5) || PreviewDisplayManager.k().o(deviceIdMD5));
    }

    public void startRecord() {
        s70.v client = getClient();
        if (client != null) {
            client.C0();
        }
    }

    public void stopDisplay(String deviceIdMD5) {
        boolean zQ = StreamDisplayManager.l().q(deviceIdMD5);
        if (!(zQ || PreviewDisplayManager.k().o(deviceIdMD5))) {
            ab0.x.P0().C1(deviceIdMD5);
        }
        if (!zQ) {
            ab0.x.P0().z1(deviceIdMD5);
        }
        DummyDisplayManager.j().r(deviceIdMD5);
    }

    public void stopRecord() {
        s70.v client = getClient();
        if (client != null) {
            client.F0();
        }
    }

    public boolean unlockLiveStreamAudio() {
        return DummyDisplayManager.j().s();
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
