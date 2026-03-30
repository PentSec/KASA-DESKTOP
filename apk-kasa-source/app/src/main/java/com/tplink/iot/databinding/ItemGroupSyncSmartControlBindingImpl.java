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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemGroupSyncSmartControlBindingImpl extends ItemGroupSyncSmartControlBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36371p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36372q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36373k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f36374o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36372q = sparseIntArray;
        sparseIntArray.put(R.id.iv_selected_check, 1);
        sparseIntArray.put(R.id.iv_home_plug_icon, 2);
        sparseIntArray.put(R.id.iv_device_show_icon, 3);
        sparseIntArray.put(R.id.tv_device_name, 4);
        sparseIntArray.put(R.id.tv_home_location, 5);
        sparseIntArray.put(R.id.tv_detail, 6);
        sparseIntArray.put(R.id.iv_detail, 7);
        sparseIntArray.put(R.id.bottom_divider, 8);
    }

    public ItemGroupSyncSmartControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f36371p, f36372q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f36374o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36374o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36374o = 1L;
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

    private ItemGroupSyncSmartControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (ImageView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[6], (TextViewPlus) objArr[4], (TextView) objArr[5]);
        this.f36374o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36373k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
