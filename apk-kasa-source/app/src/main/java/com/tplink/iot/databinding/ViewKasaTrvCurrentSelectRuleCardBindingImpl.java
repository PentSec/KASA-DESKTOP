package com.tplink.iot.databinding;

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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewKasaTrvCurrentSelectRuleCardBindingImpl extends ViewKasaTrvCurrentSelectRuleCardBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38732o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38733p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38734i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38735k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38733p = sparseIntArray;
        sparseIntArray.put(R.id.from_time_tv, 1);
        sparseIntArray.put(R.id.to_time_tv, 2);
        sparseIntArray.put(R.id.temperature_ll, 3);
        sparseIntArray.put(R.id.decrease_iv, 4);
        sparseIntArray.put(R.id.temperature_tv, 5);
        sparseIntArray.put(R.id.increase_iv, 6);
        sparseIntArray.put(R.id.delete_tv, 7);
    }

    public ViewKasaTrvCurrentSelectRuleCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f38732o, f38733p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38735k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38735k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38735k = 1L;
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

    private ViewKasaTrvCurrentSelectRuleCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[4], (TextViewPlus) objArr[7], (TextViewPlus) objArr[1], (ImageView) objArr[6], (LinearLayout) objArr[3], (TextViewPlus) objArr[5], (TextViewPlus) objArr[2]);
        this.f38735k = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38734i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
