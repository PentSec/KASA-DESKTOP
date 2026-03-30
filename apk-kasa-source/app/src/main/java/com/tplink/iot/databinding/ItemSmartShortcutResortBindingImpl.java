package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.a;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSmartShortcutResortBindingImpl extends ItemSmartShortcutResortBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36743i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36744k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36746g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36744k = sparseIntArray;
        sparseIntArray.put(R.id.iv_shortcut_sort_point, 3);
    }

    public ItemSmartShortcutResortBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36743i, f36744k));
    }

    @Override // com.tplink.iot.databinding.ItemSmartShortcutResortBinding
    public void d(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f36742e = smartActionViewModel;
    }

    @Override // com.tplink.iot.databinding.ItemSmartShortcutResortBinding
    public void e(@Nullable SmartInfo smartInfo) {
        this.f36741d = smartInfo;
        synchronized (this) {
            this.f36746g |= 1;
        }
        notifyPropertyChanged(BR.smartInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36746g;
            this.f36746g = 0L;
        }
        SmartInfo smartInfo = this.f36741d;
        long j12 = j11 & 5;
        String name = (j12 == 0 || smartInfo == null) ? null : smartInfo.getName();
        if (j12 != 0) {
            a.a(this.f36738a, smartInfo);
            TextViewBindingAdapter.setText(this.f36740c, name);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36746g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36746g = 4L;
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

    private ItemSmartShortcutResortBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[3], (TextView) objArr[2]);
        this.f36746g = -1L;
        this.f36738a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36745f = constraintLayout;
        constraintLayout.setTag(null);
        this.f36740c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
