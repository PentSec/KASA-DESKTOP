package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.content.Context;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubCameraInstallBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0017R\u001b\u0010\u0012\u001a\u00020\r8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseFragment;", "Lvv/f;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "Landroid/content/Context;", "context", "onAttach", "initView", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camerainstallguide/SubCameraInstallGuideViewModel;", "f", "Lpf0/f;", "Vc", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/camerainstallguide/SubCameraInstallGuideViewModel;", "mSubCameraInstallViewModel", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/q;", "g", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/q;", "Uc", "()Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/q;", "setMStepShowCallback", "(Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/q;)V", "mStepShowCallback", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class SubCameraInstallBaseFragment<VDB extends ViewDataBinding> extends DataBindingBaseFragment<VDB> implements vv.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f56647i = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSubCameraInstallViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(SubCameraInstallGuideViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private q mStepShowCallback = new a();

    /* JADX INFO: renamed from: Uc, reason: from getter */
    protected final q getMStepShowCallback() {
        return this.mStepShowCallback;
    }

    protected final SubCameraInstallGuideViewModel Vc() {
        return (SubCameraInstallGuideViewModel) this.mSubCameraInstallViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56647i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    @CallSuper
    public void initView() {
        super.initView();
        getMBinding().setVariable(BR.presenter, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        if (context instanceof q) {
            this.mStepShowCallback = (q) context;
        }
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            Vc().c0(SubCameraInstallGuideViewModel.INSTANCE.a());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            Vc().c0(SubCameraInstallGuideViewModel.INSTANCE.b());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
