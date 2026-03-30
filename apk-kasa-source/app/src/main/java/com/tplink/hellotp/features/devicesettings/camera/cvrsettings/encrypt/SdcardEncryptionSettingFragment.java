package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.SdcardEncryptionWarningBottomSheet;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SdcardEncryptionSettingFragment extends AbstractMvpFragment<p001if.a, com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.a> implements p001if.a, SdcardEncryptionWarningBottomSheet.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f16312i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SwitchWithProgressView f16313k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CompoundButton.OnCheckedChangeListener f16314o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f16315p;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (!z11) {
                SdcardEncryptionSettingFragment.this.getPresenter().W0(SdcardEncryptionSettingFragment.this.f16312i, false);
            } else {
                SdcardEncryptionSettingFragment.this.f16313k.b();
                SdcardEncryptionSettingFragment.this.ce();
            }
        }
    }

    private void Ld() {
        String string = getArguments().getString("KEY_DEVICE_ID");
        if (getArguments() != null && getArguments().containsKey("KEY_DEVICE_ID")) {
            string = getArguments().getString("KEY_DEVICE_ID");
        }
        this.f16312i = this.f21517a.c().z(string);
    }

    private void Od() {
        this.f16313k.b();
        getPresenter().V6(this.f16312i);
    }

    public static SdcardEncryptionSettingFragment Sd(DeviceContext deviceContext) {
        SdcardEncryptionSettingFragment sdcardEncryptionSettingFragment = new SdcardEncryptionSettingFragment();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        sdcardEncryptionSettingFragment.setArguments(bundle);
        return sdcardEncryptionSettingFragment;
    }

    private void Wd() {
        new gh.a(this.f16315p).a(new b.C0502b().u(this.f16314o).o(getString(p.kd_setting_sd_card_content_encrypt)).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        SdcardEncryptionWarningBottomSheet sdcardEncryptionWarningBottomSheetLc = SdcardEncryptionWarningBottomSheet.Lc();
        sdcardEncryptionWarningBottomSheetLc.Pc(this);
        sdcardEncryptionWarningBottomSheetLc.show(getFragmentManager(), "SdcardEncryptionWarningBottomSheet");
        sdcardEncryptionWarningBottomSheetLc.setCancelable(false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.a i1() {
        return new b(zd0.a.t(i.u()));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.SdcardEncryptionWarningBottomSheet.c
    public void M9() {
        this.f16313k.b();
        getPresenter().W0(this.f16312i, true);
    }

    @Override // p001if.a
    public void e2(String str, boolean z11) {
        this.f16313k.setEnableState(z11, true);
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(p.text_something_went_wrong);
        }
        Snackbar.make(getView(), str, -1).show();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt.SdcardEncryptionWarningBottomSheet.c
    public void o9() {
        this.f16313k.setEnableState(false, true);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_sd_card_encryption, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld();
        View viewFindViewById = view.findViewById(u7.i.sd_card_encrypt_switch);
        this.f16315p = viewFindViewById;
        this.f16313k = (SwitchWithProgressView) viewFindViewById.findViewById(u7.i.switch_with_progress_view);
        Wd();
        Od();
    }

    @Override // p001if.a
    public void s5(boolean z11) {
        this.f16313k.setEnableState(z11, true);
    }

    @Override // p001if.a
    public void z5(boolean z11) {
        this.f16313k.setEnableState(z11, true);
    }
}
