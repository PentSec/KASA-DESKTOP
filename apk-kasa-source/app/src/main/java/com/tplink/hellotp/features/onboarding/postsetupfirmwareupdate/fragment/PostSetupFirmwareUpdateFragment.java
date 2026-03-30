package com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class PostSetupFirmwareUpdateFragment extends AbstractMvpFragment<kk.b, kk.a> implements kk.b {
    public static final String A = "PostSetupFirmwareUpdateFragment";
    private static final String B;
    private static final String H;
    private static final String I;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f19279i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f19280k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    KasaLottieAnimationView f19281o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f19282p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f19283q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ProgressBar f19284r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    DeviceContext f19285s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    AddDeviceViewType f19286v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a f19287w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f19288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f19289y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PostSetupFirmwareUpdateHelper f19290z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            kk.a presenter = PostSetupFirmwareUpdateFragment.this.getPresenter();
            PostSetupFirmwareUpdateFragment postSetupFirmwareUpdateFragment = PostSetupFirmwareUpdateFragment.this;
            presenter.l5(postSetupFirmwareUpdateFragment.f19285s, postSetupFirmwareUpdateFragment.f19286v);
            PostSetupFirmwareUpdateFragment.this.xd();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar = PostSetupFirmwareUpdateFragment.this.f19287w;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PostSetupFirmwareUpdateFragment postSetupFirmwareUpdateFragment = PostSetupFirmwareUpdateFragment.this;
            if (postSetupFirmwareUpdateFragment.f19287w != null) {
                if (postSetupFirmwareUpdateFragment.f19289y) {
                    PostSetupFirmwareUpdateFragment.this.f19287w.b();
                } else {
                    PostSetupFirmwareUpdateFragment.this.f19287w.a();
                }
            }
        }
    }

    class d implements View.OnClickListener {

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar = PostSetupFirmwareUpdateFragment.this.f19287w;
                if (aVar != null) {
                    aVar.a();
                }
            }
        }

        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PostSetupFirmwareUpdateFragment.this.f19288x.setOnClickListener(new a());
        }
    }

    static {
        String simpleName = PostSetupFirmwareUpdateFragment.class.getSimpleName();
        B = simpleName + "EXTRA_DEVICE_ID";
        H = simpleName + "EXTRA_ADD_DEVICE_TYPE";
        I = simpleName + "EXTRA_START_OVER_ON_FAIL";
    }

    private void De() {
        this.f19282p.setBackgroundResource(h.selector_full_bleed_button_negative);
        this.f19282p.setText(this.f19289y ? p.installation_start_over : p.button_ok_uppercase);
        this.f19282p.setEnabled(true);
        this.f19282p.setOnClickListener(new c());
        if (this.f19289y) {
            xe();
        }
    }

    private void Fe() {
        if (this.f21519c) {
            Ke();
            ne(UpdateStatus.FAILED);
            De();
        }
    }

    private void Gd() {
        View view = getView();
        if (view == null) {
            return;
        }
        this.f19279i = (TextView) view.findViewById(i.text_title);
        this.f19280k = (TextView) view.findViewById(i.text_subtitle);
        this.f19281o = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f19282p = (TextView) view.findViewById(i.button_primary);
        this.f19288x = (TextView) view.findViewById(i.button_link_text);
    }

    private void Ke() {
        this.f19279i.setText(p.ota_firmware_update_failed_title);
        this.f19280k.setText(p.ota_firmware_update_failed_message);
    }

    private String Ld() {
        return this.f19290z.h(this.f19285s);
    }

    private void Le() {
        this.f19284r.setVisibility(8);
        this.f19283q.setVisibility(8);
        this.f19282p.setVisibility(0);
        this.f19282p.setText(p.button_done);
        this.f19282p.setEnabled(true);
        this.f19282p.setOnClickListener(new b());
    }

    private void Od() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = B;
            if (arguments.containsKey(str)) {
                this.f19285s = this.f21517a.c().z(arguments.getString(str));
            }
        }
        if (arguments != null) {
            String str2 = H;
            if (arguments.containsKey(str2)) {
                this.f19286v = (AddDeviceViewType) Utils.C(arguments.getString(str2), AddDeviceViewType.class);
            }
        }
        if (arguments != null) {
            String str3 = I;
            if (arguments.containsKey(str3)) {
                this.f19289y = arguments.getBoolean(str3, false);
            }
        }
    }

    public static Fragment Sd(DeviceContext deviceContext, AddDeviceViewType addDeviceViewType, com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar) {
        return Wd(deviceContext, addDeviceViewType, aVar, Boolean.FALSE);
    }

    private void Ve() {
        int iK = PostSetupFirmwareUpdateHelper.k(this.f19285s);
        if (iK == -1) {
            return;
        }
        String string = getString(iK);
        this.f19279i.setText(p.ota_firmware_update_succeed_title);
        this.f19280k.setText(getString(p.ota_firmware_update_succeed_message, string));
    }

    public static Fragment Wd(DeviceContext deviceContext, AddDeviceViewType addDeviceViewType, com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar, Boolean bool) {
        Bundle bundle = new Bundle();
        bundle.putString(B, deviceContext.getDeviceId());
        if (addDeviceViewType != null) {
            bundle.putString(H, Utils.A0(addDeviceViewType));
        }
        bundle.putBoolean(I, bool.booleanValue());
        PostSetupFirmwareUpdateFragment postSetupFirmwareUpdateFragment = new PostSetupFirmwareUpdateFragment();
        postSetupFirmwareUpdateFragment.me(aVar);
        postSetupFirmwareUpdateFragment.setArguments(bundle);
        return postSetupFirmwareUpdateFragment;
    }

    private void Ye() {
        this.f19282p.setText(p.ota_update_now_text);
        this.f19282p.setEnabled(false);
    }

    private void Ze() {
        int iK = PostSetupFirmwareUpdateHelper.k(this.f19285s);
        if (iK == -1) {
            return;
        }
        this.f19279i.setText(getString(p.ota_firmware_update_updating_title, getString(iK)));
        this.f19280k.setText(p.ota_firmware_update_updating_message);
    }

    public static Fragment ce(DeviceContext deviceContext, com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar) {
        return Sd(deviceContext, null, aVar);
    }

    private String de() {
        return this.f19290z.g(this.f19285s);
    }

    private String fe() {
        int iK;
        DeviceContext deviceContext = this.f19285s;
        return (deviceContext == null || (iK = PostSetupFirmwareUpdateHelper.k(deviceContext)) == -1) ? "" : getString(p.ota_firmware_update_available_message, getString(iK));
    }

    private boolean ff() {
        AddDeviceViewType addDeviceViewType = this.f19286v;
        if (addDeviceViewType == null) {
            return false;
        }
        return addDeviceViewType == AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD || addDeviceViewType == AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE;
    }

    private String je() {
        return getString(p.ota_firmware_update_available_title);
    }

    private boolean le() {
        return this.f21519c && this.f19285s != null;
    }

    private void ne(UpdateStatus updateStatus) {
        String strI = PostSetupFirmwareUpdateHelper.i(updateStatus);
        if (TextUtils.isEmpty(strI)) {
            return;
        }
        this.f19281o.setVisibility(0);
        this.f19281o.setAnimation(strI);
        if (updateStatus == UpdateStatus.UPDATING || updateStatus == UpdateStatus.CHECK_NEW_FIRMWARE) {
            this.f19281o.setRepeatCount(-1);
        } else {
            this.f19281o.setRepeatCount(0);
        }
        this.f19281o.q();
    }

    private void pe(View view) {
        xk.a aVar = new xk.a(view);
        b.C0802b c0802bC0 = new b.C0802b().f0(getString(p.ota_checking_new_firmware_update)).c0(getString(p.ota_checking_new_firmware_text));
        String strDe = de();
        if (!TextUtils.isEmpty(strDe)) {
            c0802bC0.W(strDe);
        }
        String strLd = Ld();
        if (!TextUtils.isEmpty(strLd)) {
            c0802bC0.X(strLd);
        }
        ne(UpdateStatus.CHECK_NEW_FIRMWARE);
        this.f19282p.setVisibility(8);
        aVar.d(c0802bC0.E());
        getPresenter().F5(this.f19285s);
    }

    private void re(View view) {
        xk.a aVar = new xk.a(view);
        b.C0802b c0802bT = new b.C0802b().f0(je()).c0(fe()).V(getString(p.ota_update_now_text)).T(new a());
        String strDe = de();
        if (!TextUtils.isEmpty(strDe)) {
            c0802bT.W(strDe);
        }
        String strLd = Ld();
        if (!TextUtils.isEmpty(strLd)) {
            c0802bT.X(strLd);
        }
        this.f19282p.setVisibility(0);
        this.f19281o.setVisibility(8);
        aVar.d(c0802bT.E());
        this.f19288x.setVisibility(8);
    }

    private void ve(View view) {
        if (ff()) {
            pe(view);
        } else {
            re(view);
        }
    }

    private void xe() {
        this.f19288x.setVisibility(0);
        this.f19288x.setText(p.button_exit_setup);
        this.f19288x.setTextColor(getResources().getColor(f.post_onboarding_firmware_update_failed_color));
        this.f19288x.setOnClickListener(new d());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public kk.a td() {
        return new kk.c(zd0.a.t(this.f21517a), (com.tplink.hellotp.domain.device.common.b) this.f21517a.h().get(com.tplink.hellotp.domain.device.common.b.class));
    }

    @Override // kk.b
    public void He(int i11) {
        this.f19283q.setText(getString(p.kc_battery_percent, Integer.valueOf(i11)));
        this.f19284r.setProgress(i11);
    }

    @Override // kk.b
    public void La() {
        com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar = this.f19287w;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // kk.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // kk.b
    public void ac() {
        if (le()) {
            Ve();
            ne(UpdateStatus.SUCCEED);
            Le();
        }
    }

    @Override // kk.b
    public void jg() {
        if (le()) {
            re(getView());
        }
    }

    @Override // kk.b
    public void kb() {
        if (le()) {
            Ke();
            Fe();
            De();
            this.f19284r.setVisibility(8);
            this.f19283q.setVisibility(8);
            this.f19282p.setVisibility(0);
        }
    }

    public void me(com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar) {
        this.f19287w = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_post_setup_firmware_update, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().P2();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19290z = (PostSetupFirmwareUpdateHelper) this.f21517a.h().get(PostSetupFirmwareUpdateHelper.class);
        Od();
        Gd();
        ve(view);
        this.f19283q = (TextView) view.findViewById(i.progress_text);
        ProgressBar progressBar = (ProgressBar) view.findViewById(i.progress_bar);
        this.f19284r = progressBar;
        progressBar.setProgress(0);
        this.f19283q.setText(getString(p.kc_battery_percent, 0));
    }

    @Override // kk.b
    public void xd() {
        if (le()) {
            Ze();
            ne(UpdateStatus.UPDATING);
            Ye();
            this.f19284r.setVisibility(0);
            this.f19283q.setVisibility(0);
        }
    }
}
