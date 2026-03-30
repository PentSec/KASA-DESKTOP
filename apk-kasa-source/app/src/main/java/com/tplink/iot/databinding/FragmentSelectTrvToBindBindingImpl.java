package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSelectTrvToBindBindingImpl extends FragmentSelectTrvToBindBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34697p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34698q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34699k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34700o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34698q = sparseIntArray;
        sparseIntArray.put(R.id.ll_group, 2);
        sparseIntArray.put(R.id.tabs, 3);
        sparseIntArray.put(R.id.ll_device_list, 4);
        sparseIntArray.put(R.id.recycler_view_available_device, 5);
        sparseIntArray.put(R.id.tv_note, 6);
        sparseIntArray.put(R.id.layout_bottom, 7);
        sparseIntArray.put(R.id.btn_bottom, 8);
    }

    public FragmentSelectTrvToBindBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f34697p, f34698q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34700o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34700o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34700o = 1L;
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

    private FragmentSelectTrvToBindBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[8], (LinearLayout) objArr[7], (NestedScrollView) objArr[4], (LinearLayout) objArr[2], (RecyclerView) objArr[5], (RecyclerView) objArr[3], (TitleBarView) objArr[1], (TextView) objArr[6]);
        this.f34700o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34699k = linearLayout;
        linearLayout.setTag(null);
        this.f34695g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
