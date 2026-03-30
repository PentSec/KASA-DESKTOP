package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutTempReportMarkViewBindingImpl extends LayoutTempReportMarkViewBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38208p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38209q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final CardView f38210k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38211o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38209q = sparseIntArray;
        sparseIntArray.put(R.id.time_tv, 1);
        sparseIntArray.put(R.id.device_temp_tv, 2);
        sparseIntArray.put(R.id.device_temp_unit_tv, 3);
        sparseIntArray.put(R.id.ll_target_temp, 4);
        sparseIntArray.put(R.id.heating_iv, 5);
        sparseIntArray.put(R.id.target_temp_tv, 6);
        sparseIntArray.put(R.id.device_state_tv, 7);
        sparseIntArray.put(R.id.device_offline_no_data_tv, 8);
    }

    public LayoutTempReportMarkViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f38208p, f38209q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38211o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38211o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38211o = 1L;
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

    private LayoutTempReportMarkViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[8], (TextViewPlus) objArr[7], (TextViewPlus) objArr[2], (TextViewPlus) objArr[3], (ImageView) objArr[5], (LinearLayout) objArr[4], (TextViewPlus) objArr[6], (TextViewPlus) objArr[1]);
        this.f38211o = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f38210k = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
