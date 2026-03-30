package com.tplink.hellotp.features.device.camera.twowaytalk;

import an.i;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity;
import com.tplink.hellotp.features.media.player.AudioRecorder;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TwoWayTalkComponentView extends AbstractMvpFrameLayout<com.tplink.hellotp.features.device.camera.twowaytalk.b, com.tplink.hellotp.features.device.camera.twowaytalk.a> implements com.tplink.hellotp.features.device.camera.twowaytalk.b {
    private static long A = 3000;
    private static long B = 15000;
    private static final String H = "TwoWayTalkComponentView";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f12680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Handler f12681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f12682g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12683i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f12684k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageButton f12686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageButton f12687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f12688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageButton f12689s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f12690v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RelativeLayout f12691w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CheckableImageView f12692x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f12693y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Runnable f12694z;

    class a extends an.c {
        a() {
        }

        @Override // an.c
        public void b(an.b bVar) {
            super.b(bVar);
            TwoWayTalkComponentView twoWayTalkComponentView = TwoWayTalkComponentView.this;
            twoWayTalkComponentView.n0(twoWayTalkComponentView.f12680e);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TwoWayTalkComponentView.this.setVisibility(4);
        }
    }

    public interface c {
        void b4(boolean z11);
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TwoWayTalkComponentView.this.getPresenter().L1() == AudioRecorder.ConnectionState.CONNECTED || TwoWayTalkComponentView.this.getContext() == null || ((TPActivity) TwoWayTalkComponentView.this.getContext()).isFinishing()) {
                return;
            }
            TwoWayTalkComponentView twoWayTalkComponentView = TwoWayTalkComponentView.this;
            twoWayTalkComponentView.n0(twoWayTalkComponentView.f12680e);
        }
    }

    public TwoWayTalkComponentView(Context context) {
        super(context);
        this.f12683i = false;
        this.f12684k = 0L;
        this.f12685o = false;
        this.f12694z = new b();
    }

    private boolean M() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f12680e, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    private boolean N() {
        return getResources().getConfiguration().orientation == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean O(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.setPressed(true);
            r0();
            getPresenter().m1();
            if (!N()) {
                B();
            }
            return true;
        }
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        if (i.h(getContext(), "android.permission.RECORD_AUDIO")) {
            s0();
            getPresenter().A6();
        }
        if (!N()) {
            B();
        }
        view.setPressed(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(View view) {
        Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(DeviceContext deviceContext, View view) {
        n0(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(View view) {
        if (getPresenter().T0()) {
            this.f12684k = System.currentTimeMillis();
            if (i.h(getContext(), "android.permission.RECORD_AUDIO")) {
                s0();
                getPresenter().A6();
            }
        } else {
            if (System.currentTimeMillis() - this.f12684k < 1500) {
                return;
            }
            r0();
            getPresenter().m1();
        }
        if (N()) {
            return;
        }
        B();
    }

    private void Y() {
        an.f.c("android.permission.RECORD_AUDIO").h((CameraDetailActivity) getContext()).k(getResources().getString(p.alert_record_audio_allow_permission_title)).j(getResources().getString(p.alert_record_audio_allow_permission_hold_to_talk_message)).i(new a()).f();
    }

    private void e0() {
        i0(false);
        this.f12687q.setVisibility(8);
        this.f12688r.setVisibility(0);
        this.f12689s.setVisibility(8);
        this.f12690v.setVisibility(8);
    }

    private void i0(boolean z11) {
        this.f12686p.setVisibility((!this.f12685o && z11) ? 0 : 8);
        this.f12692x.setVisibility((this.f12685o && z11) ? 0 : 8);
    }

    private void r0() {
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("hold_to_talk").g(AnalyticsUtil.a(this.f12680e)).h());
    }

    private void s0() {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("hold_to_talk").h());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.camera.twowaytalk.a td() {
        return new f();
    }

    public void B() {
        this.f12681f.removeCallbacks(this.f12694z);
    }

    public void E() {
        this.f12681f.removeCallbacks(this.f12682g);
    }

    public void G() {
        if (getPresenter() != null) {
            getPresenter().C5();
        }
    }

    public void K(final DeviceContext deviceContext) {
        r.a(H, "initView");
        this.f12680e = deviceContext;
        this.f12681f = new Handler();
        this.f12682g = new d();
        if (deviceContext.getDeviceNewFeature() != null && deviceContext.getDeviceNewFeature().getSupportFullDuplexAudio() != null) {
            this.f12685o = deviceContext.getDeviceNewFeature().getSupportFullDuplexAudio().booleanValue();
        }
        this.f12686p.setOnTouchListener(new View.OnTouchListener() { // from class: kb.a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f80722a.O(view, motionEvent);
            }
        });
        this.f12687q.setBackgroundResource(this.f12685o ? h.selector_bg_two_way_talk_button : h.selector_floating_button_primary);
        this.f12687q.setImageResource(this.f12685o ? h.selector_ic_mic_icon_two_way_talk : h.mic_icon_white);
        this.f12687q.setOnClickListener(new View.OnClickListener() { // from class: kb.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80723a.P(view);
            }
        });
        this.f12688r.setOnClickListener(new View.OnClickListener() { // from class: kb.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80724a.S(deviceContext, view);
            }
        });
        this.f12692x.setOnClickListener(new View.OnClickListener() { // from class: kb.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80726a.V(view);
            }
        });
        X();
    }

    public void W(byte[] bArr, long j11) {
        if (getPresenter() != null) {
            getPresenter().n1(bArr, j11);
        }
    }

    public void X() {
        if (!i.h(getContext(), "android.permission.RECORD_AUDIO")) {
            setEnableHoldToTalkPermission();
            return;
        }
        if (getPresenter() == null) {
            return;
        }
        if (getPresenter().L1() == AudioRecorder.ConnectionState.CONNECTED) {
            setTwoWayTalkReady(true);
        } else if (getPresenter().L1() == AudioRecorder.ConnectionState.OCCUPIED) {
            setTwoWayTalkOccupied();
        } else {
            setTwoWayTalkUnavailable();
        }
    }

    public void Z() {
        this.f12681f.removeCallbacks(this.f12694z);
        if (a0.k(getContext())) {
            return;
        }
        this.f12681f.postDelayed(this.f12694z, A);
    }

    public boolean a0() {
        if (getPresenter() == null || !getPresenter().o2()) {
            return false;
        }
        getPresenter().Q7();
        CheckableImageView checkableImageView = this.f12692x;
        if (checkableImageView != null) {
            checkableImageView.setEnabled(true);
            this.f12692x.setChecked(true);
        }
        return true;
    }

    public void n0(DeviceContext deviceContext) {
        r.a(H, "startTwoWayTalkConnection");
        IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.s(getContext())), deviceContext);
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        TPStreamingContext tPStreamingContext = cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext();
        tPStreamingContext.setStreamType(StreamType.SPEAKER);
        tPStreamingContext.setPlayerId(zd0.a.s(getContext()).X());
        if (getPresenter() == null) {
            this.f12683i = true;
            return;
        }
        if (AudioRecorder.ConnectionState.DISCONNECTED != getPresenter().L1()) {
            getPresenter().C5();
        }
        getPresenter().o3(getContext(), tPStreamingContext, iOTContextImpl);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        r.a(H, "onAttachedToWindow");
        if (this.f12683i) {
            n0(this.f12680e);
            this.f12683i = false;
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f12686p = (ImageButton) findViewById(u7.i.hold_to_talk_button);
        this.f12687q = (ImageButton) findViewById(u7.i.enable_hold_to_talk_button);
        this.f12688r = findViewById(u7.i.retry_hold_to_talk_button);
        this.f12689s = (ImageButton) findViewById(u7.i.hold_to_talk_occupied_button);
        this.f12690v = findViewById(u7.i.enable_progress);
        CheckableImageView checkableImageView = (CheckableImageView) findViewById(u7.i.click_to_two_way_talk_button);
        this.f12692x = checkableImageView;
        checkableImageView.setShouldChangeStateImmediatelyOnClick(false);
        setPresenter(i1());
    }

    public void setEnableHoldToTalkPermission() {
        this.f12687q.setVisibility(0);
        this.f12687q.setEnabled(!M());
        i0(false);
        this.f12688r.setVisibility(8);
        this.f12689s.setVisibility(8);
        this.f12690v.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.b
    public void setTalkState(boolean z11) {
        this.f12692x.setChecked(z11);
        c cVar = this.f12693y;
        if (cVar != null) {
            cVar.b4(this.f12685o && z11);
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.b
    public void setTwoWayTalkAvailable() {
        setTwoWayTalkReady(true);
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.b
    public void setTwoWayTalkConnectProgress() {
        i0(false);
        this.f12688r.setVisibility(8);
        this.f12687q.setVisibility(8);
        this.f12689s.setVisibility(8);
        this.f12690v.setVisibility(0);
    }

    public void setTwoWayTalkDelegate(c cVar) {
        this.f12693y = cVar;
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.b
    public void setTwoWayTalkOccupied() {
        i0(false);
        this.f12687q.setVisibility(8);
        this.f12688r.setVisibility(8);
        this.f12689s.setVisibility(0);
        this.f12689s.setEnabled(false);
        this.f12690v.setVisibility(8);
        this.f12681f.postDelayed(this.f12682g, B);
    }

    public void setTwoWayTalkReady(boolean z11) {
        if (M()) {
            z11 = false;
        }
        i0(true);
        this.f12687q.setVisibility(8);
        this.f12688r.setVisibility(8);
        this.f12689s.setVisibility(8);
        this.f12690v.setVisibility(8);
        this.f12686p.setEnabled(z11);
        this.f12692x.setEnabled(z11);
        this.f12692x.setChecked(false);
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.b
    public void setTwoWayTalkUnavailable() {
        if (M()) {
            setTwoWayTalkReady(false);
        } else {
            e0();
        }
    }

    public void setVolume(int i11, int i12) {
        if (getPresenter() != null) {
            getPresenter().B6(i11, i12);
        }
    }

    public boolean y() {
        return this.f12685o || !this.f12686p.isPressed();
    }

    public TwoWayTalkComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12683i = false;
        this.f12684k = 0L;
        this.f12685o = false;
        this.f12694z = new b();
    }

    public TwoWayTalkComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12683i = false;
        this.f12684k = 0L;
        this.f12685o = false;
        this.f12694z = new b();
    }
}
