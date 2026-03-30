package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAutoLightControlBindingImpl extends ActivityAutoLightControlBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25612p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25613q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25614k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f25615o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25613q = sparseIntArray;
        sparseIntArray.put(R.id.tv_auto_control, 1);
        sparseIntArray.put(R.id.switch_auto_control, 2);
        sparseIntArray.put(R.id.bottom_divider, 3);
        sparseIntArray.put(R.id.item_notification_desc, 4);
        sparseIntArray.put(R.id.item_luminance, 5);
        sparseIntArray.put(R.id.tv_time, 6);
        sparseIntArray.put(R.id.item_time, 7);
        sparseIntArray.put(R.id.item_time_desc, 8);
    }

    public ActivityAutoLightControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f25612p, f25613q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f25615o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25615o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25615o = 1L;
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

    private ActivityAutoLightControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (ItemSettingLayout) objArr[5], (TextView) objArr[4], (ItemSettingLayout) objArr[7], (TextView) objArr[8], (TPSwitchCompat) objArr[2], (TextView) objArr[1], (TextView) objArr[6]);
        this.f25615o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25614k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
