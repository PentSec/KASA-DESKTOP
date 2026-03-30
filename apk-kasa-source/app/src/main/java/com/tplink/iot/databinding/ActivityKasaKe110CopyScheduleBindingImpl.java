package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaKe110CopyScheduleBindingImpl extends ActivityKasaKe110CopyScheduleBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27346i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27347k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f27349g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27347k = sparseIntArray;
        sparseIntArray.put(R.id.toast_tip_bar, 2);
        sparseIntArray.put(R.id.tv_tip1, 3);
        sparseIntArray.put(R.id.tv_tip2, 4);
        sparseIntArray.put(R.id.recycler_view, 5);
    }

    public ActivityKasaKe110CopyScheduleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f27346i, f27347k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27349g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27349g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27349g = 1L;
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

    private ActivityKasaKe110CopyScheduleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[5], (TitleBarView) objArr[1], (ToastTipBarView) objArr[2], (TextViewPlus) objArr[3], (TextViewPlus) objArr[4]);
        this.f27349g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27348f = linearLayout;
        linearLayout.setTag(null);
        this.f27342b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
