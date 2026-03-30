package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.setdevicename.AbstractSetDeviceNameFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class MultiOutletSetDeviceNameFragment extends AbstractSetDeviceNameFragment {
    public static final String L = "MultiOutletSetDeviceNameFragment";
    public static final String M = MultiOutletSetDeviceNameFragment.class.getSimpleName() + ".EXTRA_KEY_SLOT_INDEX";
    private int A;
    private TextView B;
    private AppSVGImageView H;
    private a I;

    private void Le() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = M;
            if (arguments.containsKey(str)) {
                this.A = getArguments().getInt(str);
            }
        }
    }

    public static MultiOutletSetDeviceNameFragment Ve(DeviceContext deviceContext, int i11) {
        MultiOutletSetDeviceNameFragment multiOutletSetDeviceNameFragment = new MultiOutletSetDeviceNameFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        bundle.putBoolean("EXTRA_KEY_IS_ONBOARDING", true);
        bundle.putInt(M, i11);
        multiOutletSetDeviceNameFragment.setArguments(bundle);
        return multiOutletSetDeviceNameFragment;
    }

    private void Ye() {
        String strA = this.I.a(this.f15761r, this.A + 1);
        this.H.setVisibility(0);
        this.H.setImageAsset(strA);
    }

    private void Ze() {
        this.f15760q.setHint(a.b(getResources(), this.A + 1, this.f15761r));
    }

    private void ff() {
        this.f15758o.setText(a.c(getResources(), this.f15761r, this.A + 1));
    }

    private void jf() {
        this.B.setText(a.d(getResources(), this.A + 1, this.f15761r));
    }

    @Override // com.tplink.hellotp.features.device.setdevicename.AbstractSetDeviceNameFragment, pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tplink.hellotp.features.device.setdevicename.AbstractSetDeviceNameFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Le();
        this.I = (a) this.f21517a.h().get(a.class);
    }

    @Override // com.tplink.hellotp.features.device.setdevicename.AbstractSetDeviceNameFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_multi_outlet_set_name, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.device.setdevicename.AbstractSetDeviceNameFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.B = (TextView) view.findViewById(i.text_title);
        this.H = (AppSVGImageView) view.findViewById(i.svg_image_view);
        jf();
        ff();
        Ze();
        Ye();
        this.f15757k.setButtonText(getString(p.button_next));
    }

    @Override // com.tplink.hellotp.features.device.setdevicename.AbstractSetDeviceNameFragment
    protected void xe() {
        super.xe();
        this.f15756i.setVisibility(0);
    }
}
