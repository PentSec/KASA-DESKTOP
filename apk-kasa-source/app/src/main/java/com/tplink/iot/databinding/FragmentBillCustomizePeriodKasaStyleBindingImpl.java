package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.SolidRoundView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBillCustomizePeriodKasaStyleBindingImpl extends FragmentBillCustomizePeriodKasaStyleBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31311w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31312x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31314s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f31315v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31312x = sparseIntArray;
        sparseIntArray.put(R.id.test, 2);
        sparseIntArray.put(R.id.rv_hour, 3);
        sparseIntArray.put(R.id.padding_view, 4);
        sparseIntArray.put(R.id.rv_period, 5);
        sparseIntArray.put(R.id.rl_config, 6);
        sparseIntArray.put(R.id.iv_close, 7);
        sparseIntArray.put(R.id.ll_off_peak, 8);
        sparseIntArray.put(R.id.round_view_off_peak, 9);
        sparseIntArray.put(R.id.ll_mid_peak, 10);
        sparseIntArray.put(R.id.round_view_mid_peak, 11);
        sparseIntArray.put(R.id.ll_on_peak, 12);
        sparseIntArray.put(R.id.round_view_on_peak, 13);
    }

    public FragmentBillCustomizePeriodKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f31311w, f31312x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31315v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31315v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31315v = 1L;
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

    private FragmentBillCustomizePeriodKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[7], (LinearLayout) objArr[10], (LinearLayout) objArr[8], (LinearLayout) objArr[12], (View) objArr[4], (RelativeLayout) objArr[6], (SolidRoundView) objArr[11], (SolidRoundView) objArr[9], (SolidRoundView) objArr[13], (RecyclerView) objArr[3], (RecyclerView) objArr[5], (TextView) objArr[2]);
        this.f31315v = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f31313r = frameLayout;
        frameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f31314s = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
