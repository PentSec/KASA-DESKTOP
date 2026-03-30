package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentHomeOfflineDeviceActionBindingImpl extends FragmentHomeOfflineDeviceActionBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32927p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32928q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32929k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32930o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32928q = sparseIntArray;
        sparseIntArray.put(R.id.tv_content, 7);
    }

    public FragmentHomeOfflineDeviceActionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32927p, f32928q));
    }

    @Override // com.tplink.iot.databinding.FragmentHomeOfflineDeviceActionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32926i = onClickListener;
        synchronized (this) {
            this.f32930o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32930o;
            this.f32930o = 0L;
        }
        View.OnClickListener onClickListener = this.f32926i;
        if ((j11 & 3) != 0) {
            this.f32919a.setOnClickListener(onClickListener);
            this.f32920b.setOnClickListener(onClickListener);
            this.f32922d.setOnClickListener(onClickListener);
            this.f32923e.setOnClickListener(onClickListener);
            this.f32924f.setOnClickListener(onClickListener);
            this.f32925g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32930o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32930o = 2L;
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

    private FragmentHomeOfflineDeviceActionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[7], (TextView) objArr[1], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[5]);
        this.f32930o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32929k = linearLayout;
        linearLayout.setTag(null);
        this.f32919a.setTag(null);
        this.f32920b.setTag(null);
        this.f32922d.setTag(null);
        this.f32923e.setTag(null);
        this.f32924f.setTag(null);
        this.f32925g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
