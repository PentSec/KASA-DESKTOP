package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.a;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSmartShortcutBindingImpl extends ItemSmartShortcutBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36735w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36736x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f36737v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36736x = sparseIntArray;
        sparseIntArray.put(R.id.layout_shortcut_item, 4);
        sparseIntArray.put(R.id.tv_shortcut_available, 5);
        sparseIntArray.put(R.id.view_cover_shortcut_loading, 6);
        sparseIntArray.put(R.id.iv_shortcut_more, 7);
        sparseIntArray.put(R.id.btn_shortcut_more, 8);
        sparseIntArray.put(R.id.iv_shortcut_running, 9);
        sparseIntArray.put(R.id.iv_shortcut_done, 10);
        sparseIntArray.put(R.id.guideline, 11);
    }

    public ItemSmartShortcutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f36735w, f36736x));
    }

    @Override // com.tplink.iot.databinding.ItemSmartShortcutBinding
    public void d(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f36734s = smartActionViewModel;
        synchronized (this) {
            this.f36737v |= 2;
        }
        notifyPropertyChanged(3);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemSmartShortcutBinding
    public void e(@Nullable SmartInfo smartInfo) {
        this.f36733r = smartInfo;
        synchronized (this) {
            this.f36737v |= 1;
        }
        notifyPropertyChanged(BR.smartInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36737v;
            this.f36737v = 0L;
        }
        SmartInfo smartInfo = this.f36733r;
        SmartActionViewModel smartActionViewModel = this.f36734s;
        long j12 = j11 & 7;
        if (j12 != 0) {
            String name = ((j11 & 5) == 0 || smartInfo == null) ? null : smartInfo.getName();
            boolean zW0 = smartActionViewModel != null ? smartActionViewModel.w0(smartInfo != null ? smartInfo.getId() : null) : false;
            if (j12 != 0) {
                j11 |= zW0 ? 16L : 8L;
            }
            i = zW0 ? 0 : 8;
            str = name;
        }
        if ((j11 & 5) != 0) {
            a.a(this.f36725e, smartInfo);
            TextViewBindingAdapter.setText(this.f36731p, str);
        }
        if ((j11 & 7) != 0) {
            this.f36729k.setVisibility(i);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36737v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36737v = 4L;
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
            e((SmartInfo) obj);
        } else {
            if (3 != i11) {
                return false;
            }
            d((SmartActionViewModel) obj);
        }
        return true;
    }

    private ItemSmartShortcutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (CardView) objArr[0], (Guideline) objArr[11], (ImageView) objArr[10], (ImageView) objArr[1], (ImageView) objArr[7], (ImageView) objArr[9], (ConstraintLayout) objArr[4], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[2], (View) objArr[6]);
        this.f36737v = -1L;
        this.f36722b.setTag(null);
        this.f36725e.setTag(null);
        this.f36729k.setTag(null);
        this.f36731p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
