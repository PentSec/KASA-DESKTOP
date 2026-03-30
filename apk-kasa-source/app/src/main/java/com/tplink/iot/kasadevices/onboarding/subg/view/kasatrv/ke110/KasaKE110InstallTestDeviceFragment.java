package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.view.View;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentKasaKe110InstallBaseLayoutBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaKE110InstallTestDeviceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallTestDeviceFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallBaseFragment;", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110InstallTestDeviceFragment extends KasaKE110InstallBaseFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44649f = new LinkedHashMap();

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44649f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment
    public void initView() {
        FragmentKasaKe110InstallBaseLayoutBinding fragmentKasaKe110InstallBaseLayoutBinding = (FragmentKasaKe110InstallBaseLayoutBinding) this.f44594a;
        fragmentKasaKe110InstallBaseLayoutBinding.f32989f.setText(getString(R.string.ke110_ob_test_device_title));
        fragmentKasaKe110InstallBaseLayoutBinding.f32991i.setText(getString(R.string.ke110_ob_test_device_tip));
        fragmentKasaKe110InstallBaseLayoutBinding.f32987d.setImageResource(R.drawable.kasa_ke110_connect_check);
        fragmentKasaKe110InstallBaseLayoutBinding.f32984a.setText(getString(R.string.ke110_ob_test_device_button));
        TextView initView$lambda$2$lambda$1 = fragmentKasaKe110InstallBaseLayoutBinding.f32990g;
        j.g(initView$lambda$2$lambda$1, "initView$lambda$2$lambda$1");
        initView$lambda$2$lambda$1.setVisibility(0);
        initView$lambda$2$lambda$1.setText(getString(R.string.ke110_ob_test_device_button_bottom));
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Vc(KasaKE110InstallPlaceDeviceFragment.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            Vc(KasaKE110InstallTestDeviceHelpFragment.class);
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
