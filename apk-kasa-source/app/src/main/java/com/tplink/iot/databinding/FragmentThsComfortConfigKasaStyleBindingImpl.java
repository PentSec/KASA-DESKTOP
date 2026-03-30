package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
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
public class FragmentThsComfortConfigKasaStyleBindingImpl extends FragmentThsComfortConfigKasaStyleBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35854s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35855v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ScrollView f35856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f35857r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35855v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.range_view, 2);
        sparseIntArray.put(R.id.tv_max, 3);
        sparseIntArray.put(R.id.max_control_view, 4);
        sparseIntArray.put(R.id.tv_min, 5);
        sparseIntArray.put(R.id.min_control_view, 6);
        sparseIntArray.put(R.id.tv_tip, 7);
        sparseIntArray.put(R.id.rl_notification, 8);
        sparseIntArray.put(R.id.tv_reminder, 9);
        sparseIntArray.put(R.id.switch_notification, 10);
        sparseIntArray.put(R.id.tv_notification, 11);
    }

    public FragmentThsComfortConfigKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f35854s, f35855v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35857r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35857r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35857r = 1L;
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

    private FragmentThsComfortConfigKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (THSComfortRangeControlView) objArr[4], (THSComfortRangeControlView) objArr[6], (ComfortRangeView) objArr[2], (RelativeLayout) objArr[8], (TPSwitchCompat) objArr[10], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[11], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[1]);
        this.f35857r = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f35856q = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
