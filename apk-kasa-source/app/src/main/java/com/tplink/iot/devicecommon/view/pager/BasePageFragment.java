package com.tplink.iot.devicecommon.view.pager;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import iq.a;
import iq.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BasePageFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J$\u0010\u000f\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004J$\u0010\u0010\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004R\"\u0010\u0018\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/devicecommon/view/pager/BasePageFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseFragment;", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "", "onBackPressed", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "fragmentClass", "Landroid/os/Bundle;", "bundle", "Uc", "Wc", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "f", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Zc", "()Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "setMStepShowCallback", "(Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;)V", "mStepShowCallback", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BasePageFragment<VDB extends ViewDataBinding> extends DataBindingBaseFragment<VDB> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f39204g = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h2 mStepShowCallback = new a();

    public static /* synthetic */ void Vc(BasePageFragment basePageFragment, Class cls, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFragment");
        }
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        basePageFragment.Uc(cls, bundle);
    }

    public static /* synthetic */ void Yc(BasePageFragment basePageFragment, Class cls, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFragmentAndClearPageStack");
        }
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        basePageFragment.Wc(cls, bundle);
    }

    protected final void Uc(Class<? extends Fragment> fragmentClass, Bundle bundle) {
        j.h(fragmentClass, "fragmentClass");
        this.mStepShowCallback.Od(b.a(fragmentClass), bundle);
    }

    protected final void Wc(Class<? extends Fragment> fragmentClass, Bundle bundle) {
        j.h(fragmentClass, "fragmentClass");
        this.mStepShowCallback.f8(null);
        Uc(fragmentClass, bundle);
    }

    /* JADX INFO: renamed from: Zc, reason: from getter */
    protected final h2 getMStepShowCallback() {
        return this.mStepShowCallback;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39204g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof h2) {
            this.mStepShowCallback = (h2) context;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        boolean zOnBackPressed = super.onBackPressed();
        if (zOnBackPressed) {
            return zOnBackPressed;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
