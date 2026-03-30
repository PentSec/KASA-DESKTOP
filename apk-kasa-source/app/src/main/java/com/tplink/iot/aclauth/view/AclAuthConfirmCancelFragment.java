package com.tplink.iot.aclauth.view;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.aclauth.adapter.AclAuthDeviceAdapter;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.FragmentAclAuthConfirmCancelBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.m;
import yf0.l;

/* JADX INFO: compiled from: AclAuthConfirmCancelFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001+B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\u0016\u0010\u0014\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0012\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthConfirmCancelFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentAclAuthConfirmCancelBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "rd", "sd", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "things", "qd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "getLayoutId", "initView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "behavior", "customBehavior", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "g", "Lpf0/f;", "pd", "()Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "mViewModel", "Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter;", "i", "kd", "()Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter;", "mDeviceAdapter", "Lcom/tplink/iot/aclauth/view/AclAuthConfirmCancelFragment$a;", "k", "Lcom/tplink/iot/aclauth/view/AclAuthConfirmCancelFragment$a;", "mCallback", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthConfirmCancelFragment extends BaseBottomSheetFragment<FragmentAclAuthConfirmCancelBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeviceAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f23621o = new LinkedHashMap();

    /* JADX INFO: compiled from: AclAuthConfirmCancelFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/aclauth/view/AclAuthConfirmCancelFragment$a;", "", "Lpf0/j;", "fb", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void fb();
    }

    /* JADX INFO: compiled from: AclAuthConfirmCancelFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/aclauth/view/AclAuthConfirmCancelFragment$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "bottomSheet", "", "newState", "Lpf0/j;", "onStateChanged", "", "slideOffset", "onSlide", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends BottomSheetBehavior.BottomSheetCallback {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float f11) {
            kotlin.jvm.internal.j.h(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View bottomSheet, int i11) {
            kotlin.jvm.internal.j.h(bottomSheet, "bottomSheet");
            qb0.a.d("AclAuthLog", "onStateChanged: " + i11);
        }
    }

    public AclAuthConfirmCancelFragment() {
        final yf0.a<Fragment> aVar = new yf0.a<Fragment>() { // from class: com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Fragment invoke() {
                return this;
            }
        };
        this.mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(AclAuthViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) aVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
        this.mDeviceAdapter = kotlin.b.b(new yf0.a<AclAuthDeviceAdapter>() { // from class: com.tplink.iot.aclauth.view.AclAuthConfirmCancelFragment$mDeviceAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final AclAuthDeviceAdapter invoke() {
                return new AclAuthDeviceAdapter();
            }
        });
    }

    private final AclAuthDeviceAdapter kd() {
        return (AclAuthDeviceAdapter) this.mDeviceAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AclAuthViewModel pd() {
        return (AclAuthViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qd(List<? extends ThingInfo> list) {
        AclAuthDeviceAdapter aclAuthDeviceAdapterKd = kd();
        if (list == null) {
            list = r.i();
        }
        aclAuthDeviceAdapterKd.q(AclAuthUtilsKt.g(list));
    }

    private final void rd() {
        getMBinding().f31108d.setAdapter(kd());
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AclAuthConfirmCancelFragment$setupDeviceListView$1(this, null));
    }

    private final void sd() {
        LiveData<List<ThingInfo>> liveDataJ = pd().J();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final AclAuthConfirmCancelFragment$subscribeToViewModel$1 aclAuthConfirmCancelFragment$subscribeToViewModel$1 = new AclAuthConfirmCancelFragment$subscribeToViewModel$1(this);
        liveDataJ.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.aclauth.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AclAuthConfirmCancelFragment.td(aclAuthConfirmCancelFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f23621o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.addBottomSheetCallback(new b());
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_acl_auth_confirm_cancel;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).cancelable(false).hideable(false).fullscreen(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentAclAuthConfirmCancelBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.f31109e.setPaintFlags(8);
        rd();
        sd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_not_now) {
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_confirm) {
            a aVar = this.mCallback;
            if (aVar != null) {
                aVar.fb();
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LifecycleOwner parentFragment = getParentFragment();
        this.mCallback = parentFragment instanceof a ? (a) parentFragment : null;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
