package com.tplink.iot.devicecommon.view.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataBindingBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b!\u0010\"J$\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017J\b\u0010\u000f\u001a\u00020\rH\u0017J\b\u0010\u0011\u001a\u00020\u0010H'J\b\u0010\u0012\u001a\u00020\rH\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "onDestroyView", "", "getLayoutId", "initView", "c", "Landroidx/databinding/ViewDataBinding;", "_binding", "", "d", "Z", "getMIsViewCreated", "()Z", "setMIsViewCreated", "(Z)V", "mIsViewCreated", "getMBinding", "()Landroidx/databinding/ViewDataBinding;", "mBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class DataBindingBaseFragment<VDB extends ViewDataBinding> extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private VDB _binding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsViewCreated;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f39176e = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this.f39176e.clear();
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected final VDB getMBinding() {
        VDB vdb = this._binding;
        j.e(vdb);
        return vdb;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        this._binding = (VDB) DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        return getMBinding().getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onDestroyView() {
        super.onDestroyView();
        this.mIsViewCreated = false;
        this._binding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        this.mIsViewCreated = true;
        getMBinding().setLifecycleOwner(getViewLifecycleOwner());
        initView();
    }

    public void initView() {
    }
}
