package com.tplink.iot.aclauth.view.base;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: AclAuthBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u0007\u001a\u00020\u0005H$J\b\u0010\b\u001a\u00020\u0005H$J\b\u0010\t\u001a\u00020\u0005H\u0004R\u001b\u0010\u000f\u001a\u00020\n8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/aclauth/view/base/AclAuthBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/devicecommon/view/pager/BasePageFragment;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "jd", "kd", "cd", "Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "i", "Lpf0/f;", "gd", "()Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AclAuthBaseFragment<VDB extends ViewDataBinding> extends BasePageFragment<VDB> implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f23634k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(AclAuthViewModel.class), new a<ViewModelStore>() { // from class: com.tplink.iot.aclauth.view.base.AclAuthBaseFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.aclauth.view.base.AclAuthBaseFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f23634k.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void cd() {
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.gotoMainActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AclAuthViewModel gd() {
        return (AclAuthViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public final void initView() {
        super.initView();
        getMBinding().setVariable(BR.onClickListener, this);
        jd();
        kd();
    }

    protected abstract void jd();

    protected abstract void kd();

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
