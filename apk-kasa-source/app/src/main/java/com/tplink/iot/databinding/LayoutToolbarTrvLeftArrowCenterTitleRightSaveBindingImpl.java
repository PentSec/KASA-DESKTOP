package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutToolbarTrvLeftArrowCenterTitleRightSaveBindingImpl extends LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38330e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38331f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f38332d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38331f = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_title, 1);
        sparseIntArray.put(R.id.toolbar_right_save_tv, 2);
    }

    public LayoutToolbarTrvLeftArrowCenterTitleRightSaveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View[] viewArr) {
        this(dataBindingComponent, viewArr, ViewDataBinding.mapBindings(dataBindingComponent, viewArr, 3, f38330e, f38331f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38332d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38332d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38332d = 1L;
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

    private LayoutToolbarTrvLeftArrowCenterTitleRightSaveBindingImpl(DataBindingComponent dataBindingComponent, View[] viewArr, Object[] objArr) {
        super(dataBindingComponent, viewArr[0], 0, (Toolbar) objArr[0], (TextViewPlus) objArr[2], (TextViewPlus) objArr[1]);
        this.f38332d = -1L;
        this.f38327a.setTag(null);
        setRootTag(viewArr);
        invalidateAll();
    }
}
