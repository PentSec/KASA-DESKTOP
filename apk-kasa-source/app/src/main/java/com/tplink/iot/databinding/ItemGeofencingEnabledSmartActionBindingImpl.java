package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemGeofencingEnabledSmartActionBindingImpl extends ItemGeofencingEnabledSmartActionBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36328i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36329k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36331g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36329k = sparseIntArray;
        sparseIntArray.put(R.id.tv_view_detail, 2);
        sparseIntArray.put(R.id.recycler_geofencing_trigger, 3);
    }

    public ItemGeofencingEnabledSmartActionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36328i, f36329k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36331g;
            this.f36331g = 0L;
        }
        SmartInfo smartInfo = this.f36326d;
        long j12 = j11 & 5;
        String name = (j12 == 0 || smartInfo == null) ? null : smartInfo.getName();
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f36324b, name);
        }
    }

    @Override // com.tplink.iot.databinding.ItemGeofencingEnabledSmartActionBinding
    public void f(@Nullable SmartInfo smartInfo) {
        this.f36326d = smartInfo;
        synchronized (this) {
            this.f36331g |= 1;
        }
        notifyPropertyChanged(BR.smartInfo);
        super.requestRebind();
    }

    public void h(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f36327e = smartActionViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36331g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36331g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (187 == i11) {
            f((SmartInfo) obj);
        } else {
            if (3 != i11) {
                return false;
            }
            h((SmartActionViewModel) obj);
        }
        return true;
    }

    private ItemGeofencingEnabledSmartActionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.f36331g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36330f = constraintLayout;
        constraintLayout.setTag(null);
        this.f36324b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
