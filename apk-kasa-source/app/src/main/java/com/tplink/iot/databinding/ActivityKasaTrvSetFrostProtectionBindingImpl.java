package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSetFrostProtectionBindingImpl extends ActivityKasaTrvSetFrostProtectionBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27792g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27793i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f27795f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27793i = sparseIntArray;
        sparseIntArray.put(R.id.item_setting_info, 2);
        sparseIntArray.put(R.id.tv_tip1, 3);
        sparseIntArray.put(R.id.tv_tip2, 4);
    }

    public ActivityKasaTrvSetFrostProtectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f27792g, f27793i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27795f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27795f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27795f = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityKasaTrvSetFrostProtectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayout2) objArr[2], (TitleBarView) objArr[1], (TextViewPlus) objArr[3], (TextViewPlus) objArr[4]);
        this.f27795f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27794e = linearLayout;
        linearLayout.setTag(null);
        this.f27789b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
