package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentDeviceSelectInheritInfoBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSelectInheritInfoViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SubGSelectInheritInfoFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0016\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGSelectInheritInfoFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentDeviceSelectInheritInfoBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGSelectInheritInfoViewModel;", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "Ld", "Ed", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Gd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "e", "Z", "isInheritSelected", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGSelectInheritInfoFragment extends SubGBaseFragment<FragmentDeviceSelectInheritInfoBinding, SubGSelectInheritInfoViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isInheritSelected;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56592f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.sub.SubGSelectInheritInfoFragment$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: SubGSelectInheritInfoFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, SubGSelectInheritInfoFragment.class, "handleSetChildInheritInfoResult", "handleSetChildInheritInfoResult(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((SubGSelectInheritInfoFragment) this.receiver).Ld(aVar);
        }
    }

    private final void Ed() {
        this.f56517c.Od("SubGCompleteFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ld(p20.a<Boolean> aVar) {
        Boolean boolA;
        com.tplink.iot.Utils.extension.l.j();
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        boolean zBooleanValue = boolA.booleanValue();
        if (!this.isInheritSelected) {
            Wc();
            return;
        }
        if (zBooleanValue) {
            Ed();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public SubGSelectInheritInfoViewModel cd() {
        return (SubGSelectInheritInfoViewModel) new ViewModelProvider(this).get(SubGSelectInheritInfoViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56592f.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_device_select_inherit_info;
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
            this.f56518d.m2(true);
            uo.y.y(this.f56518d);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_skip) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                com.tplink.iot.Utils.extension.l.x(activity2, null, 1, null);
            }
            this.isInheritSelected = false;
            this.f56518d.m2(false);
            uo.y.w(this.f56518d);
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
        uo.y.u(this.f56518d);
        MutableLiveData<p20.a<Boolean>> mutableLiveDataX0 = this.f56518d.X0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        mutableLiveDataX0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubGSelectInheritInfoFragment.Od(anonymousClass1, obj);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            ((FragmentDeviceSelectInheritInfoBinding) this.f56515a).f32626b.setImageResource(R.drawable.ic_detected_data);
        }
    }
}
