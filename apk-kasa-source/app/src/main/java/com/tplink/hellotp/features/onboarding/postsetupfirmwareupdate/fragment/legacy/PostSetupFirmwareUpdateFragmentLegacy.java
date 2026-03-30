package com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.fragment.legacy;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PostSetupFirmwareUpdateFragmentLegacy extends AbstractMvpFragment<kk.b, kk.a> implements kk.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19296s = PostSetupFirmwareUpdateFragmentLegacy.class.getSimpleName() + "EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f19297i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f19298k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ImageView f19299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Button f19300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    DeviceContext f19301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a f19302r;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar = PostSetupFirmwareUpdateFragmentLegacy.this.f19302r;
            if (aVar != null) {
                aVar.c();
                PostSetupFirmwareUpdateFragmentLegacy.this.getActivity().finish();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar = PostSetupFirmwareUpdateFragmentLegacy.this.f19302r;
            if (aVar != null) {
                aVar.a();
                PostSetupFirmwareUpdateFragmentLegacy.this.getActivity().finish();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PostSetupFirmwareUpdateFragmentLegacy.this.getPresenter().l5(PostSetupFirmwareUpdateFragmentLegacy.this.f19301q, null);
            PostSetupFirmwareUpdateFragmentLegacy.this.xd();
        }
    }

    private void Dd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f19296s;
            if (arguments.containsKey(str)) {
                this.f19301q = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    public static Fragment Ed(DeviceContext deviceContext, com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putString(f19296s, deviceContext.getDeviceId());
        PostSetupFirmwareUpdateFragmentLegacy postSetupFirmwareUpdateFragmentLegacy = new PostSetupFirmwareUpdateFragmentLegacy();
        postSetupFirmwareUpdateFragmentLegacy.Gd(aVar);
        postSetupFirmwareUpdateFragmentLegacy.setArguments(bundle);
        return postSetupFirmwareUpdateFragmentLegacy;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public kk.a i1() {
        return new kk.c(zd0.a.t(this.f21517a), (com.tplink.hellotp.domain.device.common.b) this.f21517a.h().get(com.tplink.hellotp.domain.device.common.b.class));
    }

    public void Gd(com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar) {
        this.f19302r = aVar;
    }

    @Override // kk.b
    public void La() {
        com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a aVar = this.f19302r;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // kk.b
    public void a(String str) {
        if (this.f21519c) {
            Toast.makeText(getContext(), str, 0).show();
        }
    }

    @Override // kk.b
    public void ac() {
        DeviceContext deviceContext;
        int iK;
        if (!this.f21519c || (deviceContext = this.f19301q) == null || (iK = PostSetupFirmwareUpdateHelper.k(deviceContext)) == -1) {
            return;
        }
        String string = getString(iK);
        this.f19297i.setText(p.ota_firmware_update_succeed_title);
        this.f19298k.setText(getString(p.ota_firmware_update_succeed_message, string));
        int iJ = PostSetupFirmwareUpdateHelper.j(this.f19301q, UpdateStatus.SUCCEED);
        if (iJ == -1) {
            return;
        }
        this.f19299o.setImageResource(iJ);
        this.f19300p.setText(p.button_done_uppercase);
        this.f19300p.setEnabled(true);
        this.f19300p.setOnClickListener(new a());
    }

    @Override // kk.b
    public void jg() {
        DeviceContext deviceContext;
        int iK;
        if (!this.f21519c || (deviceContext = this.f19301q) == null || (iK = PostSetupFirmwareUpdateHelper.k(deviceContext)) == -1) {
            return;
        }
        String string = getString(iK);
        this.f19297i.setText(p.ota_firmware_update_available_title);
        this.f19298k.setText(getString(p.ota_firmware_update_available_message, string));
        int iJ = PostSetupFirmwareUpdateHelper.j(this.f19301q, UpdateStatus.NOT_STARTED);
        if (iJ == -1) {
            return;
        }
        this.f19299o.setImageResource(iJ);
        this.f19300p.setText(p.ota_update_now_text);
        this.f19300p.setEnabled(true);
        this.f19300p.setOnClickListener(new c());
    }

    @Override // kk.b
    public void kb() {
        if (!this.f21519c || this.f19301q == null) {
            return;
        }
        this.f19297i.setText(p.ota_firmware_update_failed_title);
        this.f19298k.setText(p.ota_firmware_update_failed_message);
        int iJ = PostSetupFirmwareUpdateHelper.j(this.f19301q, UpdateStatus.FAILED);
        if (iJ == -1) {
            return;
        }
        this.f19299o.setImageResource(iJ);
        this.f19300p.setText(p.button_ok_uppercase);
        this.f19300p.setEnabled(true);
        this.f19300p.setOnClickListener(new b());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.view_base_install_guide, viewGroup, false);
        this.f19297i = (TextView) viewInflate.findViewById(i.guide_title);
        this.f19298k = (TextView) viewInflate.findViewById(i.guide_text);
        this.f19299o = (ImageView) viewInflate.findViewById(i.guide_image);
        this.f19300p = (Button) viewInflate.findViewById(i.install_guide_next_button);
        Dd();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().P2();
    }

    @Override // kk.b
    public void xd() {
        DeviceContext deviceContext;
        int iK;
        if (!this.f21519c || (deviceContext = this.f19301q) == null || (iK = PostSetupFirmwareUpdateHelper.k(deviceContext)) == -1) {
            return;
        }
        this.f19297i.setText(getString(p.ota_firmware_update_updating_title, getString(iK)));
        this.f19298k.setText(p.ota_firmware_update_updating_message);
        int iJ = PostSetupFirmwareUpdateHelper.j(this.f19301q, UpdateStatus.UPDATING);
        if (iJ == -1) {
            return;
        }
        this.f19299o.setImageResource(iJ);
        this.f19300p.setText(p.text_updating_firmware);
        this.f19300p.setEnabled(false);
    }

    @Override // kk.b
    public void He(int i11) {
    }
}
