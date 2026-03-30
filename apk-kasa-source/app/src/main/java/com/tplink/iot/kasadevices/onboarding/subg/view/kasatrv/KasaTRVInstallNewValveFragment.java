package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv;

import android.os.Bundle;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.tplink.iot.databinding.FragmentKasaTrvInstallNewValveBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallNewValveFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.libpag.PAGView;
import uo.y;

/* JADX INFO: compiled from: KasaTRVInstallNewValveFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallNewValveFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvInstallNewValveBinding;", "", "getLayoutId", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVInstallNewValveFragment extends KasaTRVInstallBaseFragment<FragmentKasaTrvInstallNewValveBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44634f = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(KasaTRVInstallNewValveFragment this$0, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        j.h(this$0, "this$0");
        j.h(nestedScrollView, "<anonymous parameter 0>");
        ((FragmentKasaTrvInstallNewValveBinding) this$0.f44594a).f33313c.setVisibility(8);
        ((FragmentKasaTrvInstallNewValveBinding) this$0.f44594a).f33316f.setVisibility(8);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44634f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_install_new_valve;
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Vc(KasaTRVInstallPowerOnValveFragment.class);
            y.X(this.f44597d.J0().value());
        } else if (numValueOf == null || numValueOf.intValue() != R.id.tv_bottom_tip) {
            super.onClick(view);
        } else {
            Vc(KasaTRVInstallChooseProperAdapterFragment.class);
            y.Y(this.f44597d.J0().value());
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = ((FragmentKasaTrvInstallNewValveBinding) this.f44594a).f33313c;
        j.g(pAGView, "binding.pagScroll");
        PAGViewFeature.Companion.d(companion, this, pAGView, "lottie/common/scroll_up.pag", null, 8, null);
        ((FragmentKasaTrvInstallNewValveBinding) this.f44594a).f33317g.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: ks.b
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
                KasaTRVInstallNewValveFragment.Cd(this.f81605a, nestedScrollView, i11, i12, i13, i14);
            }
        });
    }
}
