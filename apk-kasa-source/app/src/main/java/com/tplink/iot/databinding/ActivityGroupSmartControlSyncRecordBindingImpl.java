package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityGroupSmartControlSyncRecordBindingImpl extends ActivityGroupSmartControlSyncRecordBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27066s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27067v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f27069r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27067v = sparseIntArray;
        sparseIntArray.put(R.id.sub_title, 1);
        sparseIntArray.put(R.id.last_sync_device, 2);
        sparseIntArray.put(R.id.iv_home_plug_icon, 3);
        sparseIntArray.put(R.id.iv_device_show_icon, 4);
        sparseIntArray.put(R.id.tv_device_name, 5);
        sparseIntArray.put(R.id.tv_home_location, 6);
        sparseIntArray.put(R.id.right_arrow, 7);
        sparseIntArray.put(R.id.bottom_divider, 8);
        sparseIntArray.put(R.id.last_sync_time, 9);
        sparseIntArray.put(R.id.layout_bottom, 10);
        sparseIntArray.put(R.id.btn_bottom, 11);
    }

    public ActivityGroupSmartControlSyncRecordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f27066s, f27067v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27069r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27069r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27069r = 1L;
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

    private ActivityGroupSmartControlSyncRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (Button) objArr[11], (ImageView) objArr[4], (ImageView) objArr[3], (LinearLayout) objArr[2], (TextViewPlus) objArr[9], (LinearLayout) objArr[10], (ImageView) objArr[7], (TextViewPlus) objArr[1], (TextViewPlus) objArr[5], (TextView) objArr[6]);
        this.f27069r = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27068q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
