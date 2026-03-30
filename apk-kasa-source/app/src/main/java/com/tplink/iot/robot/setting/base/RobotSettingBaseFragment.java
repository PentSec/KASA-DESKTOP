package com.tplink.iot.robot.setting.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.core.view.KeyEventDispatcher;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotSettingBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0006\u001a\u00020\u0005H'J\b\u0010\b\u001a\u00020\u0007H&J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\"\u0010\u001c\u001a\u00028\u00008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/robot/setting/base/RobotSettingBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "Pc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/content/Context;", "context", "onAttach", "a", "Landroidx/databinding/ViewDataBinding;", "Jc", "()Landroidx/databinding/ViewDataBinding;", "Rc", "(Landroidx/databinding/ViewDataBinding;)V", "binding", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "b", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Lc", "()Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "setStepCallback", "(Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;)V", "stepCallback", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class RobotSettingBaseFragment<VDB extends ViewDataBinding> extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected VDB binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private h2 stepCallback;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f47963c = new LinkedHashMap();

    protected final VDB Jc() {
        VDB vdb = this.binding;
        if (vdb != null) {
            return vdb;
        }
        j.y("binding");
        return null;
    }

    /* JADX INFO: renamed from: Lc, reason: from getter */
    protected final h2 getStepCallback() {
        return this.stepCallback;
    }

    public abstract void Pc();

    protected final void Rc(VDB vdb) {
        j.h(vdb, "<set-?>");
        this.binding = vdb;
    }

    public void _$_clearFindViewByIdCache() {
        this.f47963c.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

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
        Rc(viewDataBindingInflate);
        return Jc().getRoot();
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
        Pc();
    }
}
