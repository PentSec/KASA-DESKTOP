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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWaterLeakSensorRestartGuideBindingImpl extends FragmentWaterLeakSensorRestartGuideBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36026p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36027q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36028k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f36029o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36027q = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.iv_step1, 3);
        sparseIntArray.put(R.id.tv_remove_battery, 4);
        sparseIntArray.put(R.id.iv_step2, 5);
        sparseIntArray.put(R.id.iv_step3, 6);
        sparseIntArray.put(R.id.iv_step4, 7);
    }

    public FragmentWaterLeakSensorRestartGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f36026p, f36027q));
    }

    @Override // com.tplink.iot.databinding.FragmentWaterLeakSensorRestartGuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36025i = onClickListener;
        synchronized (this) {
            this.f36029o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36029o;
            this.f36029o = 0L;
        }
        View.OnClickListener onClickListener = this.f36025i;
        if ((j11 & 3) != 0) {
            this.f36018a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36029o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36029o = 2L;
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

    private FragmentWaterLeakSensorRestartGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[3], (ImageView) objArr[5], (ImageView) objArr[6], (ImageView) objArr[7], (TextView) objArr[4], (TextView) objArr[2]);
        this.f36029o = -1L;
        this.f36018a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36028k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
