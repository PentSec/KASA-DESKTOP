package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityEnhancedLocationBindingImpl extends ActivityEnhancedLocationBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26747q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26748r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26749o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f26750p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26748r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.toolbar_title, 2);
        sparseIntArray.put(R.id.item_enhanced_location, 3);
        sparseIntArray.put(R.id.enhanced_location_switch, 4);
        sparseIntArray.put(R.id.layout_location_setting, 5);
        sparseIntArray.put(R.id.item_accuracy, 6);
        sparseIntArray.put(R.id.tv_accuracy, 7);
        sparseIntArray.put(R.id.item_frequency, 8);
        sparseIntArray.put(R.id.tv_frequency, 9);
    }

    public ActivityEnhancedLocationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f26747q, f26748r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26750p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26750p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26750p = 1L;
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

    private ActivityEnhancedLocationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (SwitchCompat) objArr[4], (LinearLayout) objArr[6], (LinearLayout) objArr[3], (LinearLayout) objArr[8], (LinearLayout) objArr[5], (Toolbar) objArr[1], (TextViewPlus) objArr[2], (TextView) objArr[7], (TextView) objArr[9]);
        this.f26750p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26749o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
