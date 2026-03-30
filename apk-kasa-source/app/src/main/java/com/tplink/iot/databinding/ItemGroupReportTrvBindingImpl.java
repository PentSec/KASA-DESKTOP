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
public class ItemGroupReportTrvBindingImpl extends ItemGroupReportTrvBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36359k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36360o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36361g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36362i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36360o = sparseIntArray;
        sparseIntArray.put(R.id.iv_home_plug_icon, 1);
        sparseIntArray.put(R.id.iv_device_show_icon, 2);
        sparseIntArray.put(R.id.tv_device_name, 3);
        sparseIntArray.put(R.id.tv_home_location, 4);
        sparseIntArray.put(R.id.cb_home_item, 5);
        sparseIntArray.put(R.id.bottom_divider, 6);
    }

    public ItemGroupReportTrvBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f36359k, f36360o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f36362i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36362i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36362i = 1L;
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

    private ItemGroupReportTrvBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[6], (ImageView) objArr[5], (ImageView) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[3], (TextView) objArr[4]);
        this.f36362i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36361g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
