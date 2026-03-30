package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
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
public class ActivityPowerProtectionKasaStyleBindingImpl extends ActivityPowerProtectionKasaStyleBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28796s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28797v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f28799r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28797v = sparseIntArray;
        sparseIntArray.put(R.id.tv_power_protection, 1);
        sparseIntArray.put(R.id.switch_power_protection, 2);
        sparseIntArray.put(R.id.bottom_divider, 3);
        sparseIntArray.put(R.id.item_notification_desc, 4);
        sparseIntArray.put(R.id.view_value, 5);
        sparseIntArray.put(R.id.tv_power_protection_value, 6);
        sparseIntArray.put(R.id.edit_btn, 7);
        sparseIntArray.put(R.id.seek_bar, 8);
        sparseIntArray.put(R.id.rl_min_max, 9);
        sparseIntArray.put(R.id.tv_min, 10);
        sparseIntArray.put(R.id.tv_max, 11);
    }

    public ActivityPowerProtectionKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f28796s, f28797v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28799r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28799r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28799r = 1L;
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

    private ActivityPowerProtectionKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (ImageView) objArr[7], (TextView) objArr[4], (RelativeLayout) objArr[9], (SeekBar) objArr[8], (TPSwitchCompat) objArr[2], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[1], (TextView) objArr[6], (LinearLayout) objArr[5]);
        this.f28799r = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28798q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
