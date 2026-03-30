package com.tplink.libmediaapi.vod.repo;

import ab0.x;
import android.graphics.Bitmap;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.resource.bitmap.c0;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback;
import com.tplink.libmediaapi.common.apicallback.VodStreamDisplayCallback;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.MotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;
import com.tplink.libtpmediamanager.vod.VodMediaBaseRepository;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class VodMediaRepository extends VodMediaBaseRepository {
    private final oc0.a commonCallback;
    private final ArrayList<WeakReference<StreamDisplayCommonCallback>> streamDisplayCommonCallbacks;
    private StreamNotificationCallback streamNotificationCallback;
    private VodStreamDisplayCallback vodStreamDisplayCallback;

    /* JADX INFO: renamed from: com.tplink.libmediaapi.vod.repo.VodMediaRepository$1, reason: invalid class name */
    class AnonymousClass1 implements oc0.a {
        AnonymousClass1() {
        }

        @Override // oc0.a
        public void changeVideoBitStreamType(final String deviceIDMD5, final BitStreamType bitStreamType, final boolean success, final int errorCode) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.f
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).changeVideoBitStreamType(deviceIDMD5, bitStreamType, success, errorCode);
                }
            });
        }

        @Override // oc0.a
        public void displayDestroy() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.q
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).displayDestroy();
                }
            });
        }

        @Override // oc0.a
        public void displayNetworkSpeed(final float kBs) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.p
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).displayNetworkSpeed(kBs);
                }
            });
        }

        @Override // oc0.a
        public void framePerSecond(final String deviceIDMD5, final int fps) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.a
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).framePerSecond(deviceIDMD5, fps);
                }
            });
        }

        @Override // oc0.a
        public void hideLoadingView() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.b
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).hideLoadingView();
                }
            });
        }

        @Override // oc0.a
        public void onSnapshotComplete(final String uri) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.d
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onSnapshotComplete(uri);
                }
            });
        }

        @Override // oc0.a
        public void onStreamFinish() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.s
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onStreamFinish();
                }
            });
        }

        @Override // oc0.a
        public void onVisionScaleChanged(final float scaleRadio) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.g
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).onVisionScaleChanged(scaleRadio);
                }
            });
        }

        @Override // oc0.a
        public void playFatalException(final Exception e11) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.l
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).playFatalException(e11);
                }
            });
        }

        @Override // oc0.a
        public void recordFailed(final int errorCode) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.n
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordFailed(errorCode);
                }
            });
        }

        @Override // oc0.a
        public void recordProgress(final long recordTime) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.k
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordProgress(recordTime);
                }
            });
        }

        @Override // oc0.a
        public void recordStart() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.m
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordStart();
                }
            });
        }

        @Override // oc0.a
        public void recordStop() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.c
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordStop();
                }
            });
        }

        @Override // oc0.a
        public void recordSuccess(final int recordDuration, final String filePath) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.r
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).recordSuccess(recordDuration, filePath);
                }
            });
        }

        @Override // oc0.a
        public void relayPreviewTimeLimit(final int timeoutSeconds) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.j
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).relayPreviewTimeLimit(timeoutSeconds);
                }
            });
        }

        @Override // oc0.a
        public void retryResolutions(final BitStreamType bitStreamType) {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.o
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).retryResolutions(bitStreamType);
                }
            });
        }

        @Override // oc0.a
        public void showLoadingView() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.i
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).showLoadingView();
                }
            });
        }

        @Override // oc0.a
        public void startHoldToTalk() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.h
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).startHoldToTalk();
                }
            });
        }

        @Override // oc0.a
        public void stopHoldToTalk() {
            VodMediaRepository vodMediaRepository = VodMediaRepository.this;
            vodMediaRepository.iterate(vodMediaRepository.streamDisplayCommonCallbacks, new w70.a() { // from class: com.tplink.libmediaapi.vod.repo.e
                @Override // w70.a
                public final void a(Object obj) {
                    ((StreamDisplayCommonCallback) obj).stopHoldToTalk();
                }
            });
        }
    }

    public VodMediaRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
        this.streamDisplayCommonCallbacks = new ArrayList<>();
        this.commonCallback = new AnonymousClass1();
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

    public void addSteamDisplayCommonCallback(String deviceIdMD5, StreamDisplayCommonCallback streamDisplayCommonCallback) {
        if (streamDisplayCommonCallback != null) {
            for (int size = this.streamDisplayCommonCallbacks.size() - 1; size >= 0; size--) {
                StreamDisplayCommonCallback streamDisplayCommonCallback2 = this.streamDisplayCommonCallbacks.get(size).get();
                if (streamDisplayCommonCallback2 != null && streamDisplayCommonCallback2.equals(streamDisplayCommonCallback)) {
                    return;
                }
            }
            this.streamDisplayCommonCallbacks.add(new WeakReference<>(streamDisplayCommonCallback));
        }
        getClient().C(this.commonCallback);
    }

    public void changeVodPlayRate(String deviceIdMD5, String scale, long currentPlayTime) {
        com.tplink.libtpmediamanager.d.o().l(deviceIdMD5, scale, currentPlayTime);
    }

    public void clearPlayerCache() {
        md0.l client = getClient();
        if (client == null || !client.P()) {
            return;
        }
        client.E();
    }

    public void downloadImageIntoView(x60.d info, ImageView view, int placeDrawable) {
        com.bumptech.glide.c.v(view).u(info).d(new com.bumptech.glide.request.g().g0(placeDrawable)).u0(new com.bumptech.glide.load.resource.bitmap.j(), new c0(5)).I0(view);
    }

    public void filterVodStreamDisplay(String deviceIdMD5, int userId, long playTimestamp, String scale, @NonNull int[] eventType) {
        com.tplink.libtpmediamanager.d.o().n(deviceIdMD5, userId, playTimestamp, scale, eventType);
    }

    public boolean isFlushing() {
        md0.l client = getClient();
        if (client == null) {
            return false;
        }
        return client.Q();
    }

    public boolean isStreamAlive(String deviceIdMD5) {
        return x.P0().X0(deviceIdMD5);
    }

    public void muteAudio(boolean mute) {
        md0.l client = getClient();
        if (client != null) {
            client.f0(mute);
        }
    }

    public void pauseDisplay() {
        md0.l client = getClient();
        if (client != null) {
            client.V();
        }
    }

    public void releaseStream(String deviceIdMD5) {
        x.P0().L1(deviceIdMD5);
    }

    public void resumeDisplay() {
        md0.l client = getClient();
        if (client != null) {
            client.Z();
        }
    }

    public void seekVodStreamDisplay(String deviceIdMD5, int userId, long playTimestamp, String scale) {
        com.tplink.libtpmediamanager.d.o().t(deviceIdMD5, userId, playTimestamp, scale);
    }

    public void setDisableTouchEvent(boolean disable) {
        md0.l client = getClient();
        if (client != null) {
            client.e0(disable);
        }
    }

    public void setStreamControlNotificationCallback(String deviceIdMD5, StreamNotificationCallback notificationCallback) {
        this.streamNotificationCallback = notificationCallback;
        com.tplink.libtpmediamanager.d.o().u(deviceIdMD5, new com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback() { // from class: com.tplink.libmediaapi.vod.repo.VodMediaRepository.3
            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveDeviceLockedInfo(String deviceIdMD52, DeviceLockedInfo deviceLockedInfo) {
                if (VodMediaRepository.this.streamNotificationCallback != null) {
                    VodMediaRepository.this.streamNotificationCallback.onReceiveDeviceLockedInfo(deviceIdMD52, deviceLockedInfo);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveLensMaskInfo(String deviceIdMD52, boolean lensMaskStatus) {
                if (VodMediaRepository.this.streamNotificationCallback != null) {
                    VodMediaRepository.this.streamNotificationCallback.onReceiveLensMaskInfo(deviceIdMD52, lensMaskStatus);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveMotorStatus(String deviceIdMD52, MotorStatus status) {
                if (VodMediaRepository.this.streamNotificationCallback != null) {
                    VodMediaRepository.this.streamNotificationCallback.onReceiveMotorStatus(deviceIdMD52, status);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveStreamFinish(String deviceIdMD52, String reason) {
                if (VodMediaRepository.this.streamNotificationCallback != null) {
                    VodMediaRepository.this.streamNotificationCallback.onReceiveStreamFinish(deviceIdMD52, reason);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveStreamStatus(String deviceIdMD52, StreamStatus status) {
                if (VodMediaRepository.this.streamNotificationCallback != null) {
                    VodMediaRepository.this.streamNotificationCallback.onReceiveStreamStatus(deviceIdMD52, status);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onReceiveWhiteLampInfo(String deviceIdMD52, WhiteLampInfo whiteLampInfo) {
                if (VodMediaRepository.this.streamNotificationCallback != null) {
                    VodMediaRepository.this.streamNotificationCallback.onReceiveWhiteLampInfo(deviceIdMD52, whiteLampInfo);
                }
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onStreamResolutionChange(String deviceIdMD52, String resolution) {
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void updatePatrolAction(String deviceIdMD52, boolean isPatrolling) {
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void updatePatrolPoint(String deviceIdMD52, int index) {
            }

            @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
            public void onStreamBitrateChange(String deviceIdMD52, int bitrate, int reason) {
            }
        });
    }

    public void setVodStreamDisplayCallback(VodStreamDisplayCallback callback) {
        this.vodStreamDisplayCallback = callback;
        getClient().i0(new q40.b() { // from class: com.tplink.libmediaapi.vod.repo.VodMediaRepository.2
            @Override // q40.b
            public void showDisplayProgress(long timestamp) {
                if (VodMediaRepository.this.vodStreamDisplayCallback != null) {
                    VodMediaRepository.this.vodStreamDisplayCallback.showDisplayProgress(timestamp);
                }
            }

            @Override // q40.b
            public void vodPlayRate(boolean success, float rate) {
                if (VodMediaRepository.this.vodStreamDisplayCallback != null) {
                    VodMediaRepository.this.vodStreamDisplayCallback.vodPlayRate(success, rate);
                }
            }

            @Override // q40.b
            public void vodSeekTime(boolean success) {
                if (VodMediaRepository.this.vodStreamDisplayCallback != null) {
                    VodMediaRepository.this.vodStreamDisplayCallback.vodSeekTime(success);
                }
            }
        });
    }

    public void snapshot() {
        md0.l client = getClient();
        if (client != null) {
            client.j0();
        }
    }

    public void snapshotTmp(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        md0.l client = getClient();
        if (client != null) {
            client.l0(result);
        }
    }

    public void startRecord() {
        md0.l client = getClient();
        if (client != null) {
            client.o0();
        }
    }

    public void startVodStreamDisplay(String deviceIdMD5, ViewGroup container, long playTimestamp, int userId, int[] eventType, String scale) {
        com.tplink.libtpmediamanager.d.o().w(deviceIdMD5, container, playTimestamp, userId, eventType, scale);
    }

    public void stopDisplay(String deviceIdMD5) {
        x.P0().L1(deviceIdMD5);
        com.tplink.libtpmediamanager.d.o().m(deviceIdMD5);
        com.tplink.libtpmediamanager.d.o().y(deviceIdMD5);
        this.streamDisplayCommonCallbacks.clear();
    }

    public void stopRecord() {
        md0.l client = getClient();
        if (client != null) {
            client.q0();
        }
    }

    public void startVodStreamDisplay(String deviceIdMD5, ViewGroup container, long playTimestamp, int userId, int[] eventType, String scale, boolean supportFilter) {
        com.tplink.libtpmediamanager.d.o().x(deviceIdMD5, container, playTimestamp, userId, eventType, scale, supportFilter);
    }

    public void snapshot(MutableLiveData<x40.f<Pair<Bitmap, String>>> result) {
        md0.l client = getClient();
        if (client != null) {
            client.k0(result);
        }
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void loadCacheData() {
    }
}
