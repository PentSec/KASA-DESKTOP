package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.databinding.FragmentKasaKe110InstallBaseLayoutBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGSearchingDeviceFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaKE110InstallEnablePairingModeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallEnablePairingModeFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallBaseFragment;", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110InstallEnablePairingModeFragment extends KasaKE110InstallBaseFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44641f = new LinkedHashMap();

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44641f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment
    public void initView() {
        FragmentKasaKe110InstallBaseLayoutBinding fragmentKasaKe110InstallBaseLayoutBinding = (FragmentKasaKe110InstallBaseLayoutBinding) this.f44594a;
        fragmentKasaKe110InstallBaseLayoutBinding.f32989f.setText(getString(R.string.subg_qs_enter_pairing_mode));
        fragmentKasaKe110InstallBaseLayoutBinding.f32991i.setText(getString(R.string.t315_reset, 5));
        ImageView ivTipStaticImage = fragmentKasaKe110InstallBaseLayoutBinding.f32987d;
        j.g(ivTipStaticImage, "ivTipStaticImage");
        ivTipStaticImage.setVisibility(8);
        VariousImageViewLayout initView$lambda$2$lambda$0 = fragmentKasaKe110InstallBaseLayoutBinding.f32986c;
        j.g(initView$lambda$2$lambda$0, "initView$lambda$2$lambda$0");
        initView$lambda$2$lambda$0.setVisibility(0);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        j.g(viewLifecycleOwner, "viewLifecycleOwner");
        initView$lambda$2$lambda$0.setDynamicImageResource(viewLifecycleOwner, R.drawable.kasa_enable_pairing_mode_ke110_connection);
        fragmentKasaKe110InstallBaseLayoutBinding.f32984a.setText(getString(R.string.subg_qs_check_pairing_btn_next));
        TextView initView$lambda$2$lambda$1 = fragmentKasaKe110InstallBaseLayoutBinding.f32990g;
        j.g(initView$lambda$2$lambda$1, "initView$lambda$2$lambda$1");
        initView$lambda$2$lambda$1.setVisibility(0);
        initView$lambda$2$lambda$1.setText(getString(R.string.connection_icon_not_blinking));
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Vc(KasaSubGSearchingDeviceFragment.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            Vc(KasaKE110InstallNotBlinkingHelpFragment.class);
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
