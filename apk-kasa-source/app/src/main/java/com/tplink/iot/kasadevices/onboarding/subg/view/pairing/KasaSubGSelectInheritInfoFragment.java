package com.tplink.iot.kasadevices.onboarding.subg.view.pairing;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.LayoutKasaOnboardingSelectInheritInfoBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSelectInheritInfoViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import uo.y;

/* JADX INFO: compiled from: KasaSubGSelectInheritInfoFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0016\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/view/pairing/KasaSubGSelectInheritInfoFragment;", "Lcom/tplink/iot/kasadevices/onboarding/subg/view/base/KasaSubGBaseFragment;", "Lcom/tplink/iot/databinding/LayoutKasaOnboardingSelectInheritInfoBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGSelectInheritInfoViewModel;", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "Gd", "Dd", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Ed", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "e", "Z", "isInheritSelected", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSubGSelectInheritInfoFragment extends KasaSubGBaseFragment<LayoutKasaOnboardingSelectInheritInfoBinding, SubGSelectInheritInfoViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isInheritSelected;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44667f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGSelectInheritInfoFragment$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaSubGSelectInheritInfoFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, KasaSubGSelectInheritInfoFragment.class, "handleSetChildInheritInfoResult", "handleSetChildInheritInfoResult(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((KasaSubGSelectInheritInfoFragment) this.receiver).Gd(aVar);
        }
    }

    private final void Dd() {
        Vc(KasaSubGCompleteFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gd(p20.a<Boolean> aVar) {
        Boolean boolA;
        com.tplink.iot.Utils.extension.l.j();
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        boolean zBooleanValue = boolA.booleanValue();
        if (!this.isInheritSelected) {
            Yc();
            return;
        }
        if (zBooleanValue) {
            Dd();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public SubGSelectInheritInfoViewModel gd() {
        return (SubGSelectInheritInfoViewModel) new ViewModelProvider(this).get(SubGSelectInheritInfoViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f44667f.clear();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_onboarding_select_inherit_info;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_follow) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
            }
            this.isInheritSelected = true;
            this.f44597d.m2(true);
            y.y(this.f44597d);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_skip) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                com.tplink.iot.Utils.extension.l.x(activity2, null, 1, null);
            }
            this.isInheritSelected = false;
            this.f44597d.m2(false);
            y.w(this.f44597d);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        ((LayoutKasaOnboardingSelectInheritInfoBinding) this.f44594a).d(this);
        ImageView imageView = ((LayoutKasaOnboardingSelectInheritInfoBinding) this.f44594a).f37418d;
        kotlin.jvm.internal.j.g(imageView, "binding.imageNavBack");
        imageView.setVisibility(4);
        MutableLiveData<p20.a<Boolean>> mutableLiveDataX0 = this.f44597d.X0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        mutableLiveDataX0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSubGSelectInheritInfoFragment.Ld(anonymousClass1, obj);
            }
        });
        y.u(this.f44597d);
    }
}
