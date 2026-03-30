package com.tplink.hellotp.features.device.detail.hubdevice.camera;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment;
import com.tplink.hellotp.features.device.detail.hubdevice.camera.alertsound.AlertSoundButton;
import com.tplink.hellotp.features.device.detail.hubdevice.camera.alertsound.AlertSoundState;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.KCSirenConfigActivity;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.y;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.hub.impl.AudioFile;
import com.tplinkra.iot.devices.hub.impl.HubDeviceState;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.List;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubDetailFragment extends AbstractDetailFragment<com.tplink.hellotp.features.device.detail.hubdevice.camera.b, com.tplink.hellotp.features.device.detail.hubdevice.camera.a> implements com.tplink.hellotp.features.device.detail.hubdevice.camera.b {
    private static final String B = "CameraHubDetailFragment";
    private static final List<String> H = new ArrayList<String>() { // from class: com.tplink.hellotp.features.device.detail.hubdevice.camera.CameraHubDetailFragment.1
        {
            add("SIREN");
            add("TV Comedy");
            add("Get Out");
            add("Dog bark");
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f13823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SlidingSelectorTabLayout f13824s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AlertSoundButton f13825v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f13826w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f13827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private sc.a f13828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Runnable f13829z = new b();
    private Runnable A = new h();

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            KCSirenConfigActivity.wh(CameraHubDetailFragment.this.getActivity(), ((AbstractDetailFragment) CameraHubDetailFragment.this).f12739i);
            dialogInterface.dismiss();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraHubDetailFragment.this.Vf();
            ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) CameraHubDetailFragment.this.getPresenter()).h8(((AbstractDetailFragment) CameraHubDetailFragment.this).f12739i);
            ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) CameraHubDetailFragment.this.getPresenter()).M1(((AbstractDetailFragment) CameraHubDetailFragment.this).f12739i);
            ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) CameraHubDetailFragment.this.getPresenter()).S0(((AbstractDetailFragment) CameraHubDetailFragment.this).f12739i);
        }
    }

    class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!view.isActivated()) {
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                CameraHubDetailFragment.this.Ke();
                return true;
            }
            if (action != 1 && action != 3) {
                return false;
            }
            CameraHubDetailFragment.this.Sf();
            return true;
        }
    }

    class d implements ao.b {
        d() {
        }

        @Override // ao.b
        public void a() {
            r.a(CameraHubDetailFragment.B, "onSwipeActive");
            CameraHubDetailFragment.this.Sf();
        }
    }

    class e implements ao.a {
        e() {
        }

        @Override // ao.a
        public void a(boolean z11) {
            r.a(CameraHubDetailFragment.B, "onStateChange - " + z11);
            AlertSoundState alertSoundStateVe = CameraHubDetailFragment.this.Ve(z11);
            CameraHubDetailFragment.this.qf(alertSoundStateVe);
            CameraHubDetailFragment.this.B0(true);
            CameraHubDetailFragment.this.Pf(!z11);
            CameraHubDetailFragment.this.f13825v.B(alertSoundStateVe.g());
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            CameraHubDetailFragment.this.Cc(CameraHubDetailFragment.this.Ve(false));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CameraHubDetailFragment.this.Cc(CameraHubDetailFragment.this.Ve(false));
        }
    }

    class g implements Runnable {

        class a implements View.OnTouchListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f13837a;

            a(int i11) {
                this.f13837a = i11;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 1 || action == 3) {
                    if (motionEvent.getY() < ((float) this.f13837a)) {
                        return false;
                    }
                    CameraHubDetailFragment.this.Lf();
                }
                return true;
            }
        }

        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraHubDetailFragment.this.f13826w.setOnTouchListener(new a(CameraHubDetailFragment.this.f13827x != null ? Math.max(CameraHubDetailFragment.this.f13827x.getHeight(), 200) : 200));
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraHubDetailFragment.this.Sf();
            CameraHubDetailFragment.this.f13825v.E(false);
        }
    }

    class i implements DialogInterface.OnClickListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    private void Bf() {
        this.f13826w.post(new g());
    }

    private void Ff() {
        CustomizableTabLayout.e eVarW = this.f13824s.w();
        eVarW.n(getString(p.hub_detail_siren));
        this.f13824s.d(eVarW, true);
        CustomizableTabLayout.e eVarW2 = this.f13824s.w();
        eVarW2.n(getString(p.hub_detail_tv));
        this.f13824s.b(eVarW2);
        CustomizableTabLayout.e eVarW3 = this.f13824s.w();
        eVarW3.n(getString(p.hub_detail_intruder));
        this.f13824s.b(eVarW3);
        CustomizableTabLayout.e eVarW4 = this.f13824s.w();
        eVarW4.n(getString(p.hub_detail_dog_bark));
        this.f13824s.b(eVarW4);
    }

    private void If() {
        this.f13825v.w(new c());
        this.f13825v.setOnSwipeActiveListener(new d());
        this.f13825v.setOnStateChangeListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke() {
        if (getView() == null) {
            return;
        }
        getView().removeCallbacks(this.A);
    }

    private void Le() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.f13829z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lf() {
        if (getActivity() == null || getActivity().getSupportFragmentManager() == null || ((AlertStyleDialogFragment) getActivity().getSupportFragmentManager().findFragmentByTag("TAG_ALERT_SOUNDS_DISABLED_DIALOG")) != null) {
            return;
        }
        AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(getContext(), q.AppAlertDialog);
        String string = getResources().getString(p.alert_hub_sounds_disabled_title);
        String string2 = getResources().getString(p.alert_hub_sounds_disabled_message);
        builderPc.setNegativeButton(p.button_cancel_uppercase, new i());
        builderPc.setPositiveButton(p.button_open_settings_uppercase, new a());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderPc);
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!Zc() || alertStyleDialogFragmentGd.isVisible() || alertStyleDialogFragmentGd.isAdded()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "TAG_ALERT_SOUNDS_DISABLED_DIALOG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pf(boolean z11) {
        float translationY = this.f13823r.getTranslationY();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13823r.getLayoutParams();
        float height = z11 ? 0.0f : this.f13823r.getHeight() + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
        if (translationY == 0.0f || height == 0.0f) {
            ViewCompat.animate(this.f13823r).setDuration(this.f13823r.getResources().getInteger(R.integer.config_shortAnimTime)).setInterpolator(new DecelerateInterpolator()).translationY(height).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sf() {
        if (getView() == null) {
            return;
        }
        getView().removeCallbacks(this.A);
        getView().postDelayed(this.A, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AlertSoundState Ve(boolean z11) {
        AlertSoundState.b bVarA = AlertSoundState.a();
        bVarA.h(z11);
        int selectedTabPosition = this.f13824s.getSelectedTabPosition();
        if (selectedTabPosition == 0) {
            HubDeviceState hubDeviceState = (HubDeviceState) td0.b.e(this.f12739i, HubDeviceState.class);
            SirenDuration sirenDuration = SirenDuration.SHORT;
            int value = sirenDuration.getValue();
            if (hubDeviceState != null) {
                value = Utils.J(hubDeviceState.getAlertSoundDuration(), sirenDuration.getValue());
            }
            bVarA.j(AlertSoundState.Source.SIREN);
            bVarA.i(Integer.valueOf(value));
            bVarA.k(Integer.valueOf(value));
        } else {
            bVarA.j(AlertSoundState.Source.AUDIO_FILE);
            AudioFile audioFileFf = ff(H.get(selectedTabPosition));
            bVarA.g(audioFileFf);
            if (audioFileFf != null) {
                bVarA.i(audioFileFf.getLength());
                bVarA.k(audioFileFf.getLength());
            }
        }
        return bVarA.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vf() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.f13829z);
            view.postDelayed(this.f13829z, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
        }
    }

    private void Ze() {
        if (getView() != null && Zc()) {
            Snackbar.make(getView(), p.error_try_again_later, 0).show();
        }
    }

    @Nullable
    private AudioFile ff(String str) {
        return this.f13828y.a(str);
    }

    public static CameraHubDetailFragment jf(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        CameraHubDetailFragment cameraHubDetailFragment = new CameraHubDetailFragment();
        cameraHubDetailFragment.setArguments(bundle);
        return cameraHubDetailFragment;
    }

    @Nullable
    private CustomizableTabLayout.e nf(AudioFile audioFile) {
        Integer numValueOf;
        int i11 = 0;
        while (true) {
            List<String> list = H;
            if (i11 >= list.size()) {
                numValueOf = null;
                break;
            }
            if (list.get(i11).equals(audioFile.getName())) {
                numValueOf = Integer.valueOf(i11);
                break;
            }
            i11++;
        }
        if (numValueOf == null) {
            return null;
        }
        return this.f13824s.v(numValueOf.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qf(AlertSoundState alertSoundState) {
        ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) getPresenter()).X0(this.f12739i, alertSoundState);
    }

    private void tf(AlertSoundState alertSoundState) {
        CustomizableTabLayout.e eVarNf;
        if (alertSoundState.e() == AlertSoundState.Source.SIREN) {
            CustomizableTabLayout.e eVarV = this.f13824s.v(0);
            if (eVarV == null) {
                return;
            }
            eVarV.h();
            return;
        }
        AudioFile audioFileC = alertSoundState.c();
        if (audioFileC == null || (eVarNf = nf(audioFileC)) == null) {
            return;
        }
        eVarNf.h();
    }

    private void wf() {
        this.f13825v.setTimeProgressListener(new f());
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.b
    public void B0(boolean z11) {
        this.f13825v.B0(z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.b
    public void Cc(AlertSoundState alertSoundState) {
        boolean zG = alertSoundState.g();
        this.f13825v.Cc(alertSoundState);
        Pf(!zG);
        tf(alertSoundState);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, rb.d
    public void E1(DeviceContext deviceContext) {
        super.E1(deviceContext);
        this.f13829z.run();
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.b
    public void T(IOTResponse iOTResponse) {
        Ze();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, on.b
    public void X() {
        super.X();
        ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) getPresenter()).S0(this.f12739i);
        ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) getPresenter()).h8(this.f12739i);
        ((com.tplink.hellotp.features.device.detail.hubdevice.camera.a) getPresenter()).M1(this.f12739i);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ye, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.hubdevice.camera.a i1() {
        i8.a aVar = (i8.a) this.f21517a.h().get(i8.a.class);
        return new com.tplink.hellotp.features.device.detail.hubdevice.camera.c(zd0.a.s(getContext()), this.f21517a.c(), this.f21517a.g(), (com.tplink.hellotp.domain.device.alertsound.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.alertsound.a.class), aVar, (com.tplink.hellotp.domain.device.common.c) this.f21517a.h().get(AuthenticatingIOTDeviceInteractor.class));
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.b
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void mo87if(List<AudioFile> list) {
        this.f13828y.d(list);
    }

    @Override // com.tplink.hellotp.features.device.detail.hubdevice.camera.b
    public void k6(boolean z11) {
        this.f13826w.setVisibility(z11 ? 4 : 0);
        this.f13825v.setActivated(z11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        y.e(getActivity(), true);
        y.a(getActivity(), u7.i.title_bar_view);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f13828y = new sc.a();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_camera_hub_detail, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Le();
        Ke();
        super.onDestroy();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Le();
        Ke();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Vf();
        Sf();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f13823r = view.findViewById(u7.i.footer_section_view);
        this.f13825v = (AlertSoundButton) view.findViewById(u7.i.button_alert_sound);
        this.f13824s = (SlidingSelectorTabLayout) view.findViewById(u7.i.layout_sliding_selector_tab);
        this.f13827x = view.findViewById(u7.i.title_bar_view);
        this.f13826w = view.findViewById(u7.i.view_overlay);
        Bf();
        wf();
        If();
        Ff();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment
    protected void Od() {
    }
}
