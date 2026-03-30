package com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv;

import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentKasaTrvInstallChooseProperAdapterBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallChooseProperAdapterFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ns.b;
import uo.y;

/* JADX INFO: compiled from: KasaTRVInstallChooseProperAdapterFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallChooseProperAdapterFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/kasatrv/KasaTRVInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvInstallChooseProperAdapterBinding;", "Lpf0/j;", "Cd", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVInstallChooseProperAdapterFragment extends KasaTRVInstallBaseFragment<FragmentKasaTrvInstallChooseProperAdapterBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44632f = new LinkedHashMap();

    private final void Cd() {
        String string = getString(R.string.technical_support_upper);
        j.g(string, "getString(R.string.technical_support_upper)");
        String string2 = getString(R.string.if_still_have_problem_please_contact, string);
        j.g(string2, "getString(R.string.if_st… technicalSupportContent)");
        w0.g(((FragmentKasaTrvInstallChooseProperAdapterBinding) this.f44594a).f33305c, string2, string, ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue), new w0.i() { // from class: ks.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                KasaTRVInstallChooseProperAdapterFragment.Dd(this.f81604a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(KasaTRVInstallChooseProperAdapterFragment this$0) {
        j.h(this$0, "this$0");
        b.b(this$0.requireActivity());
        y.Z(this$0.f44597d.J0().value());
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44632f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_install_choose_proper_adapter;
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
        Cd();
    }
}
