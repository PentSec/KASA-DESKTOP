package com.tplink.hellotp.features.device.detail.camera.outdoor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageButton;
import androidx.annotation.Nullable;
import cn.n;
import com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.siren.SirenPrimedComponentView;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class OutdoorCameraDetailFragment extends AbstractCameraDetailFragment<bc.b, bc.a> implements bc.b {
    private static final String N4 = "OutdoorCameraDetailFragment";
    ImageButton J4;
    ImageButton K4;
    SirenPrimedComponentView L4;
    n M4;

    private enum SirenState {
        PREPARED,
        PRIMED,
        ALARMED
    }

    class a implements SirenPrimedComponentView.c {
        a() {
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.siren.SirenPrimedComponentView.c
        public void a(boolean z11, long j11) {
            OutdoorCameraDetailFragment.this.M4.a();
            OutdoorCameraDetailFragment.this.Lb(z11, j11);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OutdoorCameraDetailFragment.this.bi();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OutdoorCameraDetailFragment.this.fi();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OutdoorCameraDetailFragment.this.gi(0L);
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (OutdoorCameraDetailFragment.this.J4.getTag() == SirenState.PRIMED) {
                OutdoorCameraDetailFragment.this.J4.setVisibility(4);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13175a;

        static {
            int[] iArr = new int[StreamType.values().length];
            f13175a = iArr;
            try {
                iArr[StreamType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private float Ph(View view) {
        return Float.valueOf(Float.valueOf(view.getX()).floatValue() + (view.getWidth() / 2)).floatValue();
    }

    private int Qh(View view) {
        DisplayMetrics displayMetricsF = a0.f(getActivity());
        view.getLocationOnScreen(new int[2]);
        float measuredWidth = (displayMetricsF.widthPixels / 2) - (view.getMeasuredWidth() / 2);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return ((int) measuredWidth) - iArr[0];
    }

    private void Sh(MediaData mediaData) {
        int iJ = Utils.J(mediaData.getSirenTimeLeft(), 0);
        if (this.M4.c()) {
            return;
        }
        r.f(N4, "onMediaRendered(): sirenTimeLeft - " + iJ);
        if (iJ > 0) {
            if (!this.J4.getTag().equals(SirenState.ALARMED)) {
                Lb(true, iJ);
            }
        } else if (this.J4.getTag().equals(SirenState.ALARMED)) {
            Lb(false, iJ);
        }
        this.L4.G(iJ);
    }

    private void Th(View view, Float f11, long j11) {
        view.animate().translationX(f11.floatValue()).setDuration(j11).start();
    }

    private void Uh(View view, long j11) {
        Vh(view, j11, null);
    }

    private void Vh(View view, long j11, Animator.AnimatorListener animatorListener) {
        ViewPropertyAnimator duration = view.animate().translationXBy(Qh(view)).scaleX(1.5f).scaleY(1.5f).setDuration(j11);
        if (animatorListener != null) {
            duration.setListener(animatorListener);
        }
        duration.start();
    }

    public static OutdoorCameraDetailFragment Xh(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putBoolean("EXTRA_IS_WATCH_LIVE", z11);
        OutdoorCameraDetailFragment outdoorCameraDetailFragment = new OutdoorCameraDetailFragment();
        outdoorCameraDetailFragment.setArguments(bundle);
        return outdoorCameraDetailFragment;
    }

    private void Yh() {
        CameraDeviceState cameraDeviceState;
        DeviceContext deviceContext = this.A;
        if (deviceContext == null || (cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class)) == null) {
            return;
        }
        this.J4.setEnabled(Utils.O(cameraDeviceState.getSirenEnabled(), false));
    }

    private void Zh(View view, @Nullable Bundle bundle) {
        if (bundle != null && bundle.containsKey("EXTRA_SIREN_STATE_TAG") && ((SirenState) bundle.getSerializable("EXTRA_SIREN_STATE_TAG")) == SirenState.PRIMED) {
            ci(0L);
            view.post(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi() {
        ci(350L);
    }

    private void di() {
        ei(350L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fi() {
        gi(350L);
    }

    @Override // bc.b
    public void Lb(boolean z11, long j11) {
        if (z11) {
            Jh();
            di();
        } else if (SirenState.PRIMED.equals(this.J4.getTag())) {
            r.f(N4, "displaySirenState() if already in primed state do nothing");
        } else {
            Fh();
            bi();
        }
        this.L4.B(this.A, z11, j11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    /* JADX INFO: renamed from: Rh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public bc.a i1() {
        com.tplink.hellotp.features.kasacare.d dVar = (com.tplink.hellotp.features.kasacare.d) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.d.class);
        return new bc.c(this.f21517a.c(), zd0.a.t(this.f21517a), dVar, (com.tplink.hellotp.data.cvr.cvrstatus.a) this.f21517a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class), this.W, (com.tplink.hellotp.domain.cameracloudservice.a) this.f21517a.h().get(com.tplink.hellotp.domain.cameracloudservice.a.class), (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a.class), (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class), (com.tplink.hellotp.domain.device.authentication.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.authentication.a.class), (p8.a) this.f21517a.h().get(p8.a.class), this.A);
    }

    protected void Wh(View view, long j11) {
        view.animate().translationX(2000.0f).setDuration(j11).start();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, on.b
    public void X() {
        super.X();
        this.L4.A(this.A);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Xf() {
        return j.fragment_outdoor_camera_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, ji.q
    public void Yb(MediaData mediaData, boolean z11) {
        super.Yb(mediaData, z11);
        if (mediaData != null && g.f13175a[mediaData.getStreamType().ordinal()] == 1) {
            Sh(mediaData);
        }
    }

    @Override // bc.b
    public void Z8(boolean z11, long j11) {
        this.J4.setEnabled(z11 && !lg());
        this.L4.setSirenDuration(j11);
    }

    protected void ai(View view, long j11) {
        if (view.getId() != i.camera_siren_cancel) {
            view.animate().translationX(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(j11).start();
        } else {
            view.animate().translationX(0.0f).setListener(new f()).scaleX(1.0f).scaleY(1.0f).setDuration(j11).start();
        }
    }

    protected void ci(long j11) {
        this.J4.setTag(SirenState.PREPARED);
        ai(this.J4, j11);
        ai(this.f12835w, j11);
        ai(this.X, j11);
        ai(this.K4, j11);
    }

    protected void ei(long j11) {
        if (this.J4.getTag() == SirenState.PREPARED) {
            Uh(this.J4, j11);
            Wh(this.f12835w, j11);
            Wh(this.X, j11);
        }
        this.J4.setTag(SirenState.ALARMED);
        ai(this.K4, j11);
        this.J4.setVisibility(4);
        this.L4.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void gh() {
        super.gh();
        ((bc.a) getPresenter()).D4(this.A);
    }

    protected void gi(long j11) {
        this.J4.setTag(SirenState.PRIMED);
        Wh(this.f12835w, j11);
        Wh(this.X, j11);
        Float fValueOf = Float.valueOf(Ph(this.J4));
        Vh(this.J4, j11, new e());
        Th(this.K4, fValueOf, j11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void hh() {
        super.hh();
        if (this.L4.getVisibility() != 0) {
            this.J4.setVisibility(4);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.fragment.TPFragment, com.tplink.hellotp.activity.TPActivity.d
    public void l6() {
        if (!zg() && this.L4.getVisibility() != 0) {
            this.J4.setVisibility(0);
        }
        super.l6();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.M4 = new n(1.0d, 1500.0d);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Yh();
        ((bc.a) getPresenter()).D4(this.A);
        this.L4.y();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        r.a(N4, "onSaveInstanceState");
        ImageButton imageButton = this.J4;
        if (imageButton != null) {
            bundle.putSerializable("EXTRA_SIREN_STATE_TAG", (SirenState) imageButton.getTag());
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        r.a(N4, "onViewCreated");
        super.onViewCreated(view, bundle);
        SirenPrimedComponentView sirenPrimedComponentView = (SirenPrimedComponentView) view.findViewById(i.view_siren_primed_component);
        this.L4 = sirenPrimedComponentView;
        sirenPrimedComponentView.A(this.A);
        this.L4.setListener(new a());
        ImageButton imageButton = (ImageButton) view.findViewById(i.camera_siren);
        this.J4 = imageButton;
        imageButton.setTag(SirenState.PREPARED);
        ImageButton imageButton2 = (ImageButton) view.findViewById(i.camera_siren_cancel);
        this.K4 = imageButton2;
        imageButton2.setOnClickListener(new b());
        this.J4.setOnClickListener(new c());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(@Nullable Bundle bundle) {
        r.a(N4, "onViewStateRestored");
        super.onViewStateRestored(bundle);
        Zh(getView(), bundle);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, ji.q
    public void r1(MediaStreamResponse mediaStreamResponse) {
        super.r1(mediaStreamResponse);
    }

    class f implements Animator.AnimatorListener {
        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (OutdoorCameraDetailFragment.this.J4.getTag() != SirenState.PRIMED) {
                OutdoorCameraDetailFragment.this.K4.setVisibility(4);
            } else {
                OutdoorCameraDetailFragment.this.K4.setVisibility(0);
                OutdoorCameraDetailFragment.this.L4.setVisibility(0);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (OutdoorCameraDetailFragment.this.J4.getTag() == SirenState.PRIMED) {
                OutdoorCameraDetailFragment.this.K4.setVisibility(0);
            }
            OutdoorCameraDetailFragment.this.J4.setVisibility(0);
            OutdoorCameraDetailFragment.this.L4.setVisibility(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
