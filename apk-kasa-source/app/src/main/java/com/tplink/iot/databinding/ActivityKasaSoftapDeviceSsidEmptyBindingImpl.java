package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaSoftapDeviceSsidEmptyBindingImpl extends ActivityKasaSoftapDeviceSsidEmptyBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27597o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27598p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final FrameLayout f27599i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27600k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27598p = sparseIntArray;
        sparseIntArray.put(R.id.iv_device_ssid_connect, 3);
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.tv_device_network_content, 5);
        sparseIntArray.put(R.id.iv_device_loading, 6);
    }

    public ActivityKasaSoftapDeviceSsidEmptyBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27597o, f27598p));
    }

    @Override // com.tplink.iot.databinding.ActivityKasaSoftapDeviceSsidEmptyBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27596g = onClickListener;
        synchronized (this) {
            this.f27600k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27600k;
            this.f27600k = 0L;
        }
        View.OnClickListener onClickListener = this.f27596g;
        if ((j11 & 3) != 0) {
            this.f27590a.setOnClickListener(onClickListener);
            this.f27591b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27600k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27600k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityKasaSoftapDeviceSsidEmptyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (ImageView) objArr[1], (ImageView) objArr[6], (ImageView) objArr[3], (LinearLayout) objArr[4], (TextViewPlus) objArr[5]);
        this.f27600k = -1L;
        this.f27590a.setTag(null);
        this.f27591b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f27599i = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
