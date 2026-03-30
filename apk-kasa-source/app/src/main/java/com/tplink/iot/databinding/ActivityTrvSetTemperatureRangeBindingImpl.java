package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTrvSetTemperatureRangeBindingImpl extends ActivityTrvSetTemperatureRangeBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30379p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30380q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30381k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30382o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30380q = sparseIntArray;
        sparseIntArray.put(R.id.toast_tip_bar, 5);
        sparseIntArray.put(R.id.ll_title, 6);
        sparseIntArray.put(R.id.arrow, 7);
    }

    public ActivityTrvSetTemperatureRangeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f30379p, f30380q));
    }

    @Override // com.tplink.iot.databinding.ActivityTrvSetTemperatureRangeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30378i = onClickListener;
        synchronized (this) {
            this.f30382o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30382o;
            this.f30382o = 0L;
        }
        View.OnClickListener onClickListener = this.f30378i;
        if ((j11 & 3) != 0) {
            this.f30374d.setOnClickListener(onClickListener);
            this.f30375e.setOnClickListener(onClickListener);
            this.f30376f.setOnClickListener(onClickListener);
            this.f30377g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30382o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30382o = 2L;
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

    private ActivityTrvSetTemperatureRangeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[7], (LinearLayout) objArr[6], (ToastTipBarView) objArr[5], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[1]);
        this.f30382o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30381k = linearLayout;
        linearLayout.setTag(null);
        this.f30374d.setTag(null);
        this.f30375e.setTag(null);
        this.f30376f.setTag(null);
        this.f30377g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
