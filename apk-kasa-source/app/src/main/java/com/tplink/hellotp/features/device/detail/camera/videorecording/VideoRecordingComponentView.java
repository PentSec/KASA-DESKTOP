package com.tplink.hellotp.features.device.detail.camera.videorecording;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class VideoRecordingComponentView extends AbstractMvpFrameLayout<com.tplink.hellotp.features.device.detail.camera.videorecording.b, com.tplink.hellotp.features.device.detail.camera.videorecording.a> implements com.tplink.hellotp.features.device.detail.camera.videorecording.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Integer f13330p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f13331q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f13332r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f13333s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f13334v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f13335w;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f13336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VideoRecordingButtonView f13337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduledExecutorService f13338g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f13339i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13340k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.featurechecker.a f13341o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoRecordingComponentView.this.f13336e == null) {
                return;
            }
            VideoRecordingComponentView videoRecordingComponentView = VideoRecordingComponentView.this;
            if (!videoRecordingComponentView.E(videoRecordingComponentView.f13336e)) {
                Toast.makeText(VideoRecordingComponentView.this.getContext(), "Kasa Care coming soon", 0).show();
                return;
            }
            VideoRecordingComponentView.this.f13337f.P5(true);
            if (VideoRecordingComponentView.this.f13337f.A()) {
                VideoRecordingComponentView.this.getPresenter().x6(VideoRecordingComponentView.this.f13336e);
            } else {
                VideoRecordingComponentView.this.getPresenter().P5(VideoRecordingComponentView.this.f13336e);
            }
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            VideoRecordingComponentView.this.m5(false);
            if (VideoRecordingComponentView.this.f13339i != null) {
                VideoRecordingComponentView.this.f13339i.b1();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoRecordingComponentView.this.getPresenter().h4(VideoRecordingComponentView.this.f13336e);
        }
    }

    public interface d {
        void a(boolean z11);

        void b();

        void b1();
    }

    static {
        String simpleName = VideoRecordingComponentView.class.getSimpleName();
        f13330p = 10;
        f13331q = simpleName + ".KEY_SAVED_INSTANCE_STREAM_URL";
        f13332r = simpleName + ".KEY_SAVED_INSTANCE_COOKIE";
        f13333s = simpleName + ".KEY_SAVED_INSTANCE_TIME_LEFT";
        f13334v = simpleName + ".KEY_SAVED_INSTANCE_MAX_DURATION";
        f13335w = simpleName + ".KEY_SAVED_INSTANCE_RECORDING_AVAILABLE";
    }

    public VideoRecordingComponentView(Context context) {
        super(context);
    }

    private boolean B() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f13336e, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(DeviceContext deviceContext) {
        com.tplink.hellotp.features.kasacare.featurechecker.a aVar = this.f13341o;
        if (aVar == null) {
            return false;
        }
        return aVar.c(deviceContext, "kasacare.v3.features.manual-recording.v1");
    }

    private void N(String str, String str2) {
        getPresenter().d8(str, str2);
    }

    private void y() {
        this.f13341o = (com.tplink.hellotp.features.kasacare.featurechecker.a) i.u().h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
    }

    public void A(@NonNull Boolean bool, String str, String str2) {
        if (bool.booleanValue() || !(TextUtils.isEmpty(str) || TextUtils.isEmpty(str2))) {
            this.f13337f.setEnabled(true);
        } else {
            this.f13337f.setEnabled(false);
        }
        N(str, str2);
        this.f13340k = true;
    }

    public void G(DeviceContext deviceContext) {
        this.f13336e = deviceContext;
        if (B()) {
            if (E(deviceContext)) {
                setVisibility(0);
            }
            setEnabled(false);
        }
    }

    public void K() {
        if (this.f13336e == null) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this.f13338g;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.f13338g = Executors.newSingleThreadScheduledExecutor();
        }
        this.f13338g.scheduleWithFixedDelay(new c(), 0L, f13330p.intValue(), TimeUnit.SECONDS);
    }

    public void M() {
        ScheduledExecutorService scheduledExecutorService = this.f13338g;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f13338g = null;
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.b
    public void P5(boolean z11) {
        this.f13337f.P5(z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.b
    public void X6(long j11, long j12) {
        VideoRecordingButtonView videoRecordingButtonView = this.f13337f;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        videoRecordingButtonView.setRecordingDuration(timeUnit.toMillis(j11));
        this.f13337f.setTimeProgress(timeUnit.toMillis(j12));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.b
    public void b1() {
        d dVar = this.f13339i;
        if (dVar != null) {
            dVar.b1();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.b
    public void m5(boolean z11) {
        this.f13337f.m5(z11);
        d dVar = this.f13339i;
        if (dVar != null) {
            dVar.a(z11);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        if (getPresenter() == null) {
            setPresenter(td());
        }
        y();
        VideoRecordingButtonView videoRecordingButtonView = (VideoRecordingButtonView) findViewById(u7.i.button_video_recording);
        this.f13337f = videoRecordingButtonView;
        videoRecordingButtonView.setOnClickListener(new a());
        this.f13337f.setTimeProgressListener(new b());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString(f13331q);
            String string2 = bundle.getString(f13332r);
            if (getPresenter() != null) {
                getPresenter().d8(string, string2);
            }
            long j11 = bundle.getLong(f13334v);
            long j12 = bundle.getLong(f13333s);
            if (j11 > 0 && j12 > 0) {
                X6(TimeUnit.MILLISECONDS.toSeconds(j11), (int) r4.toSeconds(j12));
            }
            if (bundle.getBoolean(f13335w) && E(this.f13336e)) {
                setVisibility(0);
            }
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putString(f13331q, getPresenter().x4());
        bundle.putString(f13332r, getPresenter().K0());
        long maxDuration = this.f13337f.getMaxDuration();
        long timeLeft = this.f13337f.getTimeLeft();
        if (maxDuration > 0 && timeLeft > 0) {
            bundle.putLong(f13334v, maxDuration);
            bundle.putLong(f13333s, timeLeft);
        }
        bundle.putBoolean(f13335w, this.f13340k);
        return bundle;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f13337f.setEnabled(z11);
    }

    public void setListener(d dVar) {
        this.f13339i = dVar;
    }

    public void setRecordingAvailable(boolean z11) {
        this.f13340k = z11;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.b
    public void u2() {
        d dVar = this.f13339i;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.camera.videorecording.a i1() {
        return new com.tplink.hellotp.features.device.detail.camera.videorecording.c(zd0.a.s(getContext()), (com.tplink.hellotp.domain.device.camera.clipaudiosetting.a) i.u().h().get(com.tplink.hellotp.domain.device.camera.clipaudiosetting.a.class));
    }

    public VideoRecordingComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoRecordingComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
