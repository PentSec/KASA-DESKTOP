package com.tplink.hellotp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.detail.dimmer.DevicePowerButtonView3;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDevicePowerButton3BindingImpl extends ViewDevicePowerButton3Binding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f10880i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f10881k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final DevicePowerButtonView3 f10882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f10883g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10881k = sparseIntArray;
        sparseIntArray.put(i.button_device_power, 2);
        sparseIntArray.put(i.countdown_ring_view, 3);
        sparseIntArray.put(i.fl_auto_off_countdown, 4);
        sparseIntArray.put(i.auto_off_countdown_layout, 5);
    }

    public ViewDevicePowerButton3BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f10880i, f10881k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f10883g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f10883g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10883g = 1L;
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

    private ViewDevicePowerButton3BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AutoOffCountdownLayout) objArr[5], (View) objArr[2], (CountdownRingView) objArr[3], (FrameLayout) objArr[4], (FrameLayout) objArr[1]);
        this.f10883g = -1L;
        this.f10879e.setTag(null);
        DevicePowerButtonView3 devicePowerButtonView3 = (DevicePowerButtonView3) objArr[0];
        this.f10882f = devicePowerButtonView3;
        devicePowerButtonView3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
