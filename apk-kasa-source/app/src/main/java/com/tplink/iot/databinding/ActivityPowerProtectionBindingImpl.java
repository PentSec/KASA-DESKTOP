package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPowerProtectionBindingImpl extends ActivityPowerProtectionBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28781q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28782r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28783o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f28784p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28782r = sparseIntArray;
        sparseIntArray.put(R.id.tv_power_protection, 1);
        sparseIntArray.put(R.id.switch_power_protection, 2);
        sparseIntArray.put(R.id.bottom_divider, 3);
        sparseIntArray.put(R.id.item_notification_desc, 4);
        sparseIntArray.put(R.id.tv_power_protection_value, 5);
        sparseIntArray.put(R.id.seek_bar, 6);
        sparseIntArray.put(R.id.rl_min_max, 7);
        sparseIntArray.put(R.id.tv_min, 8);
        sparseIntArray.put(R.id.tv_max, 9);
    }

    public ActivityPowerProtectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28781q, f28782r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28784p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28784p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28784p = 1L;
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

    private ActivityPowerProtectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (TextView) objArr[4], (RelativeLayout) objArr[7], (SeekBar) objArr[6], (TPSwitchCompat) objArr[2], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[1], (TextView) objArr[5]);
        this.f28784p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28783o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
