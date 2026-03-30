package com.tplink.iot.kasadevicescommon.view;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import px.a;

/* JADX INFO: compiled from: BasePagerFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\"\u0010\u0011\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevicescommon/view/BasePagerFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseFragment;", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "", "onBackPressed", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "f", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Uc", "()Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "setMStepShowCallback", "(Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;)V", "mStepShowCallback", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BasePagerFragment<VDB extends ViewDataBinding> extends DataBindingBaseFragment<VDB> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f45479g = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h2 mStepShowCallback = new a();

    /* JADX INFO: renamed from: Uc, reason: from getter */
    protected final h2 getMStepShowCallback() {
        return this.mStepShowCallback;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45479g.clear();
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
