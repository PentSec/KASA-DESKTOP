package com.tplink.libtpmediamanager;

import androidx.annotation.Nullable;
import androidx.databinding.Observable;
import androidx.databinding.ObservableBoolean;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import md0.l;
import s70.v;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public enum RelayTimerManager {
    INSTANCE;

    public static final int MULTI_DEVICE_TIMEOUT_SECONDS = 120;
    public static final int SINGLE_DEVICE_TIMEOUT_SECONDS = 300;
    private io.reactivex.disposables.b clientDelayRelayDisposable;

    @Nullable
    private ObservableBoolean isCallingObservable;

    @Nullable
    private ObservableBoolean isRecordingObservable;
    private Observable.OnPropertyChangedCallback playStatusChangedCallback;
    private int relayTimeoutSeconds;
    private final String TAG = RelayTimerManager.class.getSimpleName();
    private boolean playInPreviewPage = false;
    Observable.OnPropertyChangedCallback callAndRecordCallBack = new d();

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable sender, int propertyId) {
            boolean z11 = ((ObservableBoolean) sender).get();
            v70.d.c(RelayTimerManager.this.TAG, "Detect some devices play status changed.Playing properly:" + z11);
            RelayTimerManager.this.refreshRelayTimer();
        }
    }

    class b extends Observable.OnPropertyChangedCallback {
        b() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable sender, int propertyId) {
            boolean z11 = ((ObservableBoolean) sender).get();
            v70.d.c(RelayTimerManager.this.TAG, "Detect some devices play status changed.Playing properly:" + z11);
            RelayTimerManager.this.refreshRelayTimer();
        }
    }

    class c extends Observable.OnPropertyChangedCallback {
        c() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable sender, int propertyId) {
            boolean z11 = ((ObservableBoolean) sender).get();
            v70.d.c(RelayTimerManager.this.TAG, "Detect some devices play status changed.Playing properly:" + z11);
            RelayTimerManager.this.refreshRelayTimer();
        }
    }

    class d extends Observable.OnPropertyChangedCallback {
        d() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable sender, int propertyId) {
            v70.d.e(RelayTimerManager.this.TAG, "录像或通话状态变化,更新Relay timer");
            RelayTimerManager.this.switchRelayTimer(!((ObservableBoolean) sender).get());
        }
    }

    RelayTimerManager() {
    }

    private Set<Map.Entry<String, v>> getClientSet() {
        return StreamDisplayManager.l().o();
    }

    private l getPlaybackClient() {
        return com.tplink.libtpmediamanager.d.o().q();
    }

    private Set<Map.Entry<String, v>> getPreviewSet() {
        return PreviewDisplayManager.k().n();
    }

    private boolean isCalling() {
        ObservableBoolean observableBoolean = this.isCallingObservable;
        return observableBoolean != null && x40.c.a(Boolean.valueOf(observableBoolean.get()));
    }

    private boolean isRecording() {
        ObservableBoolean observableBoolean = this.isRecordingObservable;
        return observableBoolean != null && x40.c.a(Boolean.valueOf(observableBoolean.get()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchRelayTimer$0(Long i11) throws Exception {
        v70.d.e(this.TAG, "Trigger relay timeout");
        if (this.playInPreviewPage) {
            v70.d.c(this.TAG, "Stop all relay stream");
            stopAllRelayStream(this.relayTimeoutSeconds);
        } else if (findRelayLiveStream() > 0) {
            v70.d.c(this.TAG, "Stop all stream");
            stopAllStreamDueToRelay(this.relayTimeoutSeconds);
        }
    }

    public void bindCallingVariable(@Nullable ObservableBoolean isCalling) {
        v70.d.c(this.TAG, "bindCallingVariable() called with: isCalling = [" + isCalling + "]");
        ObservableBoolean observableBoolean = this.isCallingObservable;
        if (observableBoolean != null) {
            observableBoolean.removeOnPropertyChangedCallback(this.callAndRecordCallBack);
        }
        if (isCalling != null) {
            isCalling.addOnPropertyChangedCallback(this.callAndRecordCallBack);
        }
        this.isCallingObservable = isCalling;
    }

    public void bindRecordingVariable(@Nullable ObservableBoolean isRecording) {
        v70.d.c(this.TAG, "bindRecordingVariable() called with: isRecording = [" + isRecording + "]");
        ObservableBoolean observableBoolean = this.isRecordingObservable;
        if (observableBoolean != null) {
            observableBoolean.removeOnPropertyChangedCallback(this.callAndRecordCallBack);
        }
        if (isRecording != null) {
            isRecording.addOnPropertyChangedCallback(this.callAndRecordCallBack);
        }
        this.isRecordingObservable = isRecording;
    }

    public void disableRelayTimer() {
        switchRelayTimer(false);
    }

    public void enableRelayTimer() {
        refreshRelayTimer();
    }

    int findPlayingLiveStream() {
        Iterator<Map.Entry<String, v>> it = getClientSet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            i11 += it.next().getValue().U().get() ? 1 : 0;
        }
        Iterator<Map.Entry<String, v>> it2 = getPreviewSet().iterator();
        while (it2.hasNext()) {
            i11 += it2.next().getValue().U().get() ? 1 : 0;
        }
        l playbackClient = getPlaybackClient();
        return playbackClient != null ? i11 + (playbackClient.R().get() ? 1 : 0) : i11;
    }

    int findRelayLiveStream() {
        int i11 = 0;
        for (Map.Entry<String, v> entry : getClientSet()) {
            if (entry.getValue().U().get()) {
                i11 += entry.getValue().P() == 0 ? 1 : 0;
            }
        }
        return i11;
    }

    int findRelayPreview() {
        int i11 = 0;
        for (Map.Entry<String, v> entry : getPreviewSet()) {
            if (entry.getValue().U().get()) {
                i11 += entry.getValue().P() == 0 ? 1 : 0;
            }
        }
        return i11;
    }

    int findRelayVod() {
        l playbackClient = getPlaybackClient();
        if (playbackClient == null || !playbackClient.R().get()) {
            return 0;
        }
        return 0 + (playbackClient.N() == 0 ? 1 : 0);
    }

    @Nullable
    public ObservableBoolean getCallingObservable() {
        return this.isCallingObservable;
    }

    @Nullable
    public ObservableBoolean getRecordingObservable() {
        return this.isRecordingObservable;
    }

    void refreshRelayTimer() {
        v70.d.c(this.TAG, "Refresh relay timer");
        int iFindRelayLiveStream = findRelayLiveStream() + findRelayPreview() + findRelayVod();
        v70.d.c(this.TAG, "Relay stream count: " + iFindRelayLiveStream);
        boolean z11 = iFindRelayLiveStream > 0;
        v70.d.c(this.TAG, "Open relay timer:" + z11);
        switchRelayTimer(z11);
    }

    public void setPlayInPreviewPage(boolean preview) {
        this.playInPreviewPage = preview;
    }

    void stopAllRelayStream(final int timeoutSeconds) {
        v70.d.c(this.TAG, "stopAllRelayStream");
        Iterator<Map.Entry<String, v>> it = getClientSet().iterator();
        while (it.hasNext()) {
            v value = it.next().getValue();
            if (value.P() == 0) {
                value.h0();
                value.N(timeoutSeconds);
            }
        }
        Iterator<Map.Entry<String, v>> it2 = getPreviewSet().iterator();
        while (it2.hasNext()) {
            v value2 = it2.next().getValue();
            if (value2.P() == 0) {
                value2.h0();
                value2.N(timeoutSeconds);
            }
        }
        l playbackClient = getPlaybackClient();
        if (playbackClient == null || playbackClient.N() != 0) {
            return;
        }
        playbackClient.K(timeoutSeconds);
    }

    void stopAllStreamDueToRelay(final int timeoutSeconds) {
        v70.d.c(this.TAG, "stopAllStreamDueToRelay");
        Iterator<Map.Entry<String, v>> it = getClientSet().iterator();
        while (it.hasNext()) {
            it.next().getValue().N(timeoutSeconds);
        }
        Iterator<Map.Entry<String, v>> it2 = getPreviewSet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().N(timeoutSeconds);
        }
        l playbackClient = getPlaybackClient();
        if (playbackClient != null) {
            playbackClient.K(timeoutSeconds);
        }
    }

    void subscribePlayStatusLive(String deviceIdMD5) {
        if (this.playStatusChangedCallback == null) {
            this.playStatusChangedCallback = new a();
        }
        v vVarN = StreamDisplayManager.l().n(deviceIdMD5);
        if (vVarN != null) {
            vVarN.U().addOnPropertyChangedCallback(this.playStatusChangedCallback);
        }
    }

    void subscribePlayStatusPreview(String deviceIdMD5) {
        if (this.playStatusChangedCallback == null) {
            this.playStatusChangedCallback = new b();
        }
        v vVarM = PreviewDisplayManager.k().m(deviceIdMD5);
        if (vVarM != null) {
            vVarM.U().addOnPropertyChangedCallback(this.playStatusChangedCallback);
        }
    }

    void subscribePlayStatusVod(String deviceIdMD5) {
        if (this.playStatusChangedCallback == null) {
            this.playStatusChangedCallback = new c();
        }
        l lVarQ = com.tplink.libtpmediamanager.d.o().q();
        if (lVarQ != null) {
            lVarQ.R().addOnPropertyChangedCallback(this.playStatusChangedCallback);
        }
    }

    void switchRelayTimer(boolean on2) {
        if (!on2) {
            io.reactivex.disposables.b bVar = this.clientDelayRelayDisposable;
            if (bVar == null || bVar.isDisposed()) {
                return;
            }
            v70.d.e(this.TAG, "Disable relay timer for " + this.relayTimeoutSeconds + " seconds");
            this.clientDelayRelayDisposable.dispose();
            return;
        }
        if (isCalling() || isRecording()) {
            v70.d.e(this.TAG, "Cannot activate relay timer due to user is recording or calling");
            return;
        }
        int i11 = (this.playInPreviewPage || findPlayingLiveStream() > 1) ? 120 : 300;
        io.reactivex.disposables.b bVar2 = this.clientDelayRelayDisposable;
        if (bVar2 != null && !bVar2.isDisposed()) {
            if (i11 == this.relayTimeoutSeconds) {
                v70.d.c(this.TAG, "Retain existed relay timer");
                return;
            }
            this.clientDelayRelayDisposable.dispose();
            v70.d.e(this.TAG, "Disable relay timer for " + this.relayTimeoutSeconds + " seconds");
        }
        this.relayTimeoutSeconds = i11;
        v70.d.e(this.TAG, "Activate relay timer for " + this.relayTimeoutSeconds + " seconds");
        this.clientDelayRelayDisposable = q.f1((long) this.relayTimeoutSeconds, TimeUnit.SECONDS).M0(new df0.g() { // from class: com.tplink.libtpmediamanager.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f69939a.lambda$switchRelayTimer$0((Long) obj);
            }
        });
    }
}
