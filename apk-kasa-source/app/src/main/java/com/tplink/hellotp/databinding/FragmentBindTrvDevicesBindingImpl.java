package com.tplink.hellotp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentBindTrvDevicesBindingImpl extends FragmentBindTrvDevicesBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f10857p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f10858q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f10859k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f10860o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10858q = sparseIntArray;
        sparseIntArray.put(i.tv_title, 1);
        sparseIntArray.put(i.iv_close, 2);
        sparseIntArray.put(i.cl_bind_trvs, 3);
        sparseIntArray.put(i.iv_bind_trv, 4);
        sparseIntArray.put(i.tv_bind_trv, 5);
        sparseIntArray.put(i.cl_add_trv, 6);
        sparseIntArray.put(i.iv_add_trv, 7);
        sparseIntArray.put(i.tv_add_trv, 8);
    }

    public FragmentBindTrvDevicesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f10857p, f10858q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f10860o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f10860o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10860o = 1L;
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

    private FragmentBindTrvDevicesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[3], (ImageView) objArr[7], (ImageView) objArr[4], (ImageView) objArr[2], (TextViewPlus) objArr[8], (TextViewPlus) objArr[5], (TextViewPlus) objArr[1]);
        this.f10860o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f10859k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
