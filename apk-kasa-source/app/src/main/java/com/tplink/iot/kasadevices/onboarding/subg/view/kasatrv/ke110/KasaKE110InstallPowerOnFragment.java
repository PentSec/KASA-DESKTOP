package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.view.View;
import com.tplink.iot.databinding.FragmentKasaKe110InstallBaseLayoutBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKE110InstallPowerOnFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallPowerOnFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110InstallBaseFragment;", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110InstallPowerOnFragment extends KasaKE110InstallBaseFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44647f = new LinkedHashMap();

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44647f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment
    public void initView() {
        ((FragmentKasaKe110InstallBaseLayoutBinding) this.f44594a).f32989f.setText(getString(R.string.quicksetup_first_introduce_title));
        ((FragmentKasaKe110InstallBaseLayoutBinding) this.f44594a).f32991i.setText(getString(R.string.subg_qs_install_battery_hint_t315));
        ((FragmentKasaKe110InstallBaseLayoutBinding) this.f44594a).f32987d.setImageResource(R.drawable.t315_remove_cover_kasaui_ob);
        ((FragmentKasaKe110InstallBaseLayoutBinding) this.f44594a).f32984a.setText(getString(R.string.subg_qs_check_batteries_installed_btn));
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Vc(KasaKE110InstallEnablePairingModeFragment.class);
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
