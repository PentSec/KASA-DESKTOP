package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv;

import android.view.View;
import com.tplink.iot.databinding.FragmentKasaTrvInstallPowerOnValveBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import uo.y;

/* JADX INFO: compiled from: KasaTRVInstallPowerOnValveFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallPowerOnValveFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvInstallPowerOnValveBinding;", "", "getLayoutId", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVInstallPowerOnValveFragment extends KasaTRVInstallBaseFragment<FragmentKasaTrvInstallPowerOnValveBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44636f = new LinkedHashMap();

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44636f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_install_power_on_valve;
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_next) {
            super.onClick(view);
        } else {
            Vc(KasaTRVInstallActivateNewValveFragment.class);
            y.a0(this.f44597d.J0().value());
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
