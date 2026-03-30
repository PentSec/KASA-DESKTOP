package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTssProvisioneeDeviceCardBindingImpl extends FragmentTssProvisioneeDeviceCardBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35950p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35951q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final FrameLayout f35952k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35953o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35951q = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_device_name, 4);
        sparseIntArray.put(R.id.tv_mac, 5);
        sparseIntArray.put(R.id.tv_description, 6);
        sparseIntArray.put(R.id.iv_device_image, 7);
    }

    public FragmentTssProvisioneeDeviceCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f35950p, f35951q));
    }

    @Override // com.tplink.iot.databinding.FragmentTssProvisioneeDeviceCardBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35949i = onClickListener;
        synchronized (this) {
            this.f35953o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35953o;
            this.f35953o = 0L;
        }
        View.OnClickListener onClickListener = this.f35949i;
        if ((j11 & 3) != 0) {
            this.f35942a.setOnClickListener(onClickListener);
            this.f35943b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35953o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35953o = 2L;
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

    private FragmentTssProvisioneeDeviceCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[7], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.f35953o = -1L;
        this.f35942a.setTag(null);
        this.f35943b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f35952k = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
