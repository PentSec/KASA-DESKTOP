package com.tplink.iot.view.quicksetup.switches.quicksetup.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SwitchQuickSetupViewModel;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import vv.f;
import yf0.a;

/* JADX INFO: compiled from: SwitchQuickSetupBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b&\u0018\u0000 ;*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0004R\"\u0010\u001a\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058gX¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lvv/f;", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "onResume", "Uc", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "c", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "Wc", "()Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "setMButton", "(Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;)V", "mButton", "d", "Landroidx/databinding/ViewDataBinding;", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "setMBinding", "(Landroidx/databinding/ViewDataBinding;)V", "mBinding", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "e", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Yc", "()Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "setMStepShowCallback", "(Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;)V", "mStepShowCallback", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGViewModel;", "f", "Lpf0/f;", "Zc", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGViewModel;", "mSubGViewModel", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel;", "g", "cd", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/SwitchQuickSetupViewModel;", "mSwitchQuickSetupViewModel", "", "getLayoutId", "()I", "layoutId", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class SwitchQuickSetupBaseFragment<VDB extends ViewDataBinding> extends BaseFragment implements f {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    protected VDB mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private h2 mStepShowCallback;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f56791i = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SwitchButton mButton = SwitchButton.FIRST;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSubGViewModel = b.b(new a<SubGViewModel>(this) { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment$mSubGViewModel$2
        final /* synthetic */ SwitchQuickSetupBaseFragment<VDB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SubGViewModel invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (SubGViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubGViewModel.class);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSwitchQuickSetupViewModel = b.b(new a<SwitchQuickSetupViewModel>(this) { // from class: com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment$mSwitchQuickSetupViewModel$2
        final /* synthetic */ SwitchQuickSetupBaseFragment<VDB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchQuickSetupViewModel invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (SwitchQuickSetupViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SwitchQuickSetupViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchQuickSetupBaseFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchQuickSetupBaseFragment$a;", "", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "button", "Landroid/os/Bundle;", "a", "", "ARG_BUTTON_POS", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Bundle a(SwitchButton button) {
            j.h(button, "button");
            Bundle bundle = new Bundle();
            bundle.putInt("ButtonPosArg", button.getPos());
            return bundle;
        }

        private Companion() {
        }
    }

    public static final Bundle Vc(SwitchButton switchButton) {
        return INSTANCE.a(switchButton);
    }

    protected final void Uc() {
        cd().V0();
        h2 h2Var = this.mStepShowCallback;
        if (h2Var != null) {
            h2Var.Od("SubGCompleteFragment.TAG", null);
        }
    }

    /* JADX INFO: renamed from: Wc, reason: from getter */
    protected final SwitchButton getMButton() {
        return this.mButton;
    }

    /* JADX INFO: renamed from: Yc, reason: from getter */
    protected final h2 getMStepShowCallback() {
        return this.mStepShowCallback;
    }

    protected final SubGViewModel Zc() {
        return (SubGViewModel) this.mSubGViewModel.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        this.f56791i.clear();
    }

    protected final SwitchQuickSetupViewModel cd() {
        return (SwitchQuickSetupViewModel) this.mSwitchQuickSetupViewModel.getValue();
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final VDB getMBinding() {
        VDB vdb = this.mBinding;
        if (vdb != null) {
            return vdb;
        }
        j.y("mBinding");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        SwitchButton.Companion companion = SwitchButton.INSTANCE;
        Bundle arguments = getArguments();
        SwitchButton switchButtonA = companion.a(arguments != null ? arguments.getInt("ButtonPosArg") : 1);
        if (switchButtonA == null) {
            switchButtonA = SwitchButton.FIRST;
        }
        this.mButton = switchButtonA;
        this.mStepShowCallback = context instanceof h2 ? (h2) context : null;
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        j.g(viewDataBindingInflate, "inflate(inflater, layoutId, container, false)");
        setMBinding(viewDataBindingInflate);
        getMBinding().setVariable(BR.subGViewModel, Zc());
        getMBinding().setVariable(BR.presenter, this);
        return getMBinding().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    protected final void setMBinding(VDB vdb) {
        j.h(vdb, "<set-?>");
        this.mBinding = vdb;
    }
}
