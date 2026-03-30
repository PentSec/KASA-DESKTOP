package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import rz.a;

/* JADX INFO: loaded from: classes6.dex */
public class LayoutFanSpeedLevelBindingImpl extends LayoutFanSpeedLevelBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65329i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65330k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f65331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f65332g;

    public LayoutFanSpeedLevelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f65329i, f65330k));
    }

    @Override // com.tplink.libbaseui.databinding.LayoutFanSpeedLevelBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f65328e = onClickListener;
        synchronized (this) {
            this.f65332g |= 1;
        }
        notifyPropertyChanged(a.f88501a);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f65332g;
            this.f65332g = 0L;
        }
        View.OnClickListener onClickListener = this.f65328e;
        if ((j11 & 3) != 0) {
            this.f65324a.setOnClickListener(onClickListener);
            this.f65325b.setOnClickListener(onClickListener);
            this.f65326c.setOnClickListener(onClickListener);
            this.f65327d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65332g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65332g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (a.f88501a != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private LayoutFanSpeedLevelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[4]);
        this.f65332g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f65331f = constraintLayout;
        constraintLayout.setTag(null);
        this.f65324a.setTag(null);
        this.f65325b.setTag(null);
        this.f65326c.setTag(null);
        this.f65327d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
