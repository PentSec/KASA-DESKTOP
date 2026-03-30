package com.tplink.iot.robot.onboarding.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.core.view.KeyEventDispatcher;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.robot.detail.view.RobotDetailActivity;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import v70.c;
import vv.f;
import yf0.a;

/* JADX INFO: compiled from: RobotSetupBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004 \u0001*\u00020\u00032\u00020\u00052\u00020\u0006B\u0015\u0012\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u000105¢\u0006\u0004\b7\u00108J\b\u0010\b\u001a\u00020\u0007H'J\b\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\tH\u0004J\b\u0010\u001b\u001a\u00020\tH\u0004R\"\u0010\"\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010'\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "Lvv/f;", "", "getLayoutId", "Lpf0/j;", "Vc", "Uc", "Wc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/content/Context;", "context", "onAttach", "Rc", "Tc", "a", "Landroidx/databinding/ViewDataBinding;", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "setMBinding", "(Landroidx/databinding/ViewDataBinding;)V", "mBinding", "b", "Lpf0/f;", "Pc", "()Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "viewModel", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "c", "Jc", "()Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "robotSetupViewModel", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "d", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Lc", "()Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "setStepCallback", "(Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;)V", "stepCallback", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class RobotSetupBaseFragment<VDB extends ViewDataBinding, VM extends RobotSetupBaseViewModel> extends Fragment implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected VDB mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotSetupViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private h2 stepCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f47644e;

    public RobotSetupBaseFragment(final Class<VM> vmClz) {
        j.h(vmClz, "vmClz");
        this.f47644e = new LinkedHashMap();
        this.viewModel = b.b(new a<VM>(this) { // from class: com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment$viewModel$2
            final /* synthetic */ RobotSetupBaseFragment<VDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final RobotSetupBaseViewModel invoke() {
                return (RobotSetupBaseViewModel) new ViewModelProvider(this.this$0).get(vmClz);
            }
        });
        this.robotSetupViewModel = b.b(new a<RobotSetupViewModel>(this) { // from class: com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment$robotSetupViewModel$2
            final /* synthetic */ RobotSetupBaseFragment<VDB, VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotSetupViewModel invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                j.g(fragmentActivityRequireActivity, "requireActivity()");
                return (RobotSetupViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(RobotSetupViewModel.class);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final RobotSetupViewModel Jc() {
        return (RobotSetupViewModel) this.robotSetupViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: Lc, reason: from getter */
    public final h2 getStepCallback() {
        return this.stepCallback;
    }

    protected final VM Pc() {
        return (VM) this.viewModel.getValue();
    }

    protected final void Rc() {
        com.tplink.iot.view.quicksetup.base.j.N(getActivity());
    }

    protected final void Tc() {
        String currentDeviceId = Jc().getCurrentDeviceId();
        String deviceIdMD5 = currentDeviceId == null || currentDeviceId.length() == 0 ? "" : c.c(Jc().getCurrentDeviceId());
        RobotDetailActivity.Companion aVar = RobotDetailActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        j.g(deviceIdMD5, "deviceIdMD5");
        aVar.a(contextRequireContext, deviceIdMD5, false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public abstract void Vc();

    public void _$_clearFindViewByIdCache() {
        this.f47644e.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

    /* JADX INFO: Access modifiers changed from: protected */
    public final VDB getMBinding() {
        VDB vdb = this.mBinding;
        if (vdb != null) {
            return vdb;
        }
        j.y("mBinding");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            KeyEventDispatcher.Component activity = getActivity();
            j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.ipcamera.onboardingv2.StepShowCallback");
            this.stepCallback = (h2) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        j.g(viewDataBindingInflate, "inflate(inflater, getLayoutId(), container, false)");
        setMBinding(viewDataBindingInflate);
        getMBinding().setVariable(BR.viewModel, Pc());
        getMBinding().setVariable(BR.robotSetupViewModel, Jc());
        getMBinding().setVariable(BR.presenter, this);
        return getMBinding().getRoot();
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
        Uc();
        Vc();
        Wc();
    }

    protected final void setMBinding(VDB vdb) {
        j.h(vdb, "<set-?>");
        this.mBinding = vdb;
    }

    public void Uc() {
    }

    public void Wc() {
    }
}
