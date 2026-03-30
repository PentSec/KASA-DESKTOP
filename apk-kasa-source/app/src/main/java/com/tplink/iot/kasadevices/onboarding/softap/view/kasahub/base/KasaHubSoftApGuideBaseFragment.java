package com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.tplink.iot.kasadevicescommon.view.BasePagerFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ts.a;

/* JADX INFO: compiled from: KasaHubSoftApGuideBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/base/KasaHubSoftApGuideBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/kasadevicescommon/view/BasePagerFragment;", "Landroid/view/View$OnClickListener;", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "fragmentClass", "Landroid/os/Bundle;", "bundle", "Lpf0/j;", "Vc", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class KasaHubSoftApGuideBaseFragment<VDB extends ViewDataBinding> extends BasePagerFragment<VDB> implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f44525k = new LinkedHashMap();

    public static /* synthetic */ void Wc(KasaHubSoftApGuideBaseFragment kasaHubSoftApGuideBaseFragment, Class cls, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterFragment");
        }
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        kasaHubSoftApGuideBaseFragment.Vc(cls, bundle);
    }

    protected final void Vc(Class<? extends Fragment> fragmentClass, Bundle bundle) {
        j.h(fragmentClass, "fragmentClass");
        getMStepShowCallback().Od(a.a(fragmentClass), bundle);
    }

    @Override // com.tplink.iot.kasadevicescommon.view.BasePagerFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44525k.clear();
    }

    @Override // com.tplink.iot.kasadevicescommon.view.BasePagerFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
