package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubGNoFoundBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGSearchingDeviceFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGNoFoundViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import ns.b;
import sx.g;
import sx.h;
import uo.y;

/* JADX INFO: compiled from: KasaKE110SubGNoFoundFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/ke110/KasaKE110SubGNoFoundFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubGNoFoundBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGNoFoundViewModel;", "Lpf0/j;", "Ad", "Cd", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Dd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKE110SubGNoFoundFragment extends KasaSubGBaseFragment<FragmentSubGNoFoundBinding, SubGNoFoundViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44652e = new LinkedHashMap();

    private final void Ad() {
        SubDeviceModel subDeviceModelJ0 = this.f44597d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        g gVarB = h.b(subDeviceModelJ0);
        ((FragmentSubGNoFoundBinding) this.f44594a).f35228r.setText(gVarB.n());
        ((FragmentSubGNoFoundBinding) this.f44594a).f35228r.setText(getString(R.string.t315_reset, 5));
        ((FragmentSubGNoFoundBinding) this.f44594a).f35219d.setStaticImageResource(gVarB.o());
    }

    private final void Cd() {
        ((FragmentSubGNoFoundBinding) this.f44594a).f35229s.setContent(getString(R.string.switch_check_battery_charged));
        PointTextView pointTextView = ((FragmentSubGNoFoundBinding) this.f44594a).f35230v;
        String string = getString(R.string.subg_qs_no_found_move_closer_to_hub);
        j.g(string, "getString(R.string.subg_…found_move_closer_to_hub)");
        pointTextView.setContent(t.y(string, "Tapo", "Kasa", false, 4, null));
        ((FragmentSubGNoFoundBinding) this.f44594a).f35231w.setContent(getString(R.string.subg_qs_no_found_ensure_hub_led_blink_blue));
        PointTextView pointTextView2 = ((FragmentSubGNoFoundBinding) this.f44594a).f35232x;
        String string2 = getString(R.string.switch_reset_and_set_up_again);
        j.g(string2, "getString(R.string.switch_reset_and_set_up_again)");
        pointTextView2.setContent(t.y(string2, "Tapo", "Kasa", false, 4, null));
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubGNoFoundViewModel gd() {
        return (SubGNoFoundViewModel) new ViewModelProvider(this).get(SubGNoFoundViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44652e.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_no_found;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_try_again) {
            Vc(KasaSubGSearchingDeviceFragment.class);
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            this.f44597d.z2(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.f44596c.Le();
        b.c(getActivity(), ((FragmentSubGNoFoundBinding) this.f44594a).f35227q);
        Cd();
        Ad();
        y.R(this.f44597d.J0().value());
    }
}
