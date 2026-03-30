package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSmartSwitchKasauiBindingImpl extends FragmentSmartSwitchKasauiBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34854i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34855k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34857g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34855k = sparseIntArray;
        sparseIntArray.put(R.id.button_device_power, 2);
        sparseIntArray.put(R.id.countdown_ring_view, 3);
        sparseIntArray.put(R.id.fl_auto_off_countdown, 4);
        sparseIntArray.put(R.id.auto_off_countdown_layout, 5);
    }

    public FragmentSmartSwitchKasauiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f34854i, f34855k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34857g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34857g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34857g = 1L;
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

    private FragmentSmartSwitchKasauiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AutoOffCountdownLayout) objArr[5], (View) objArr[2], (CountdownRingView) objArr[3], (FrameLayout) objArr[4], (FrameLayout) objArr[1]);
        this.f34857g = -1L;
        this.f34853e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34856f = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
