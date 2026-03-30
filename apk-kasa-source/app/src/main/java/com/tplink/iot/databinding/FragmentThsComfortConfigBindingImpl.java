package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ths.ComfortRangeView;
import com.tplink.iot.widget.ths.THSComfortRangeControlView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentThsComfortConfigBindingImpl extends FragmentThsComfortConfigBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35839q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35840r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f35842p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35840r = sparseIntArray;
        sparseIntArray.put(R.id.range_view, 1);
        sparseIntArray.put(R.id.tv_max, 2);
        sparseIntArray.put(R.id.max_control_view, 3);
        sparseIntArray.put(R.id.tv_min, 4);
        sparseIntArray.put(R.id.min_control_view, 5);
        sparseIntArray.put(R.id.tv_tip, 6);
        sparseIntArray.put(R.id.rl_notification, 7);
        sparseIntArray.put(R.id.switch_notification, 8);
        sparseIntArray.put(R.id.tv_notification, 9);
    }

    public FragmentThsComfortConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f35839q, f35840r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35842p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35842p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35842p = 1L;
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

    private FragmentThsComfortConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (THSComfortRangeControlView) objArr[3], (THSComfortRangeControlView) objArr[5], (ComfortRangeView) objArr[1], (RelativeLayout) objArr[7], (TPSwitchCompat) objArr[8], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[9], (TextView) objArr[6]);
        this.f35842p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35841o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
