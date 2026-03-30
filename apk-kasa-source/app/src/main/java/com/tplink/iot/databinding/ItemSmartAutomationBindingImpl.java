package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.view.smart.utils.a;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSmartAutomationBindingImpl extends ItemSmartAutomationBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36718r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36719s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f36720q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36719s = sparseIntArray;
        sparseIntArray.put(R.id.tv_automation_description, 5);
        sparseIntArray.put(R.id.switch_automation, 6);
        sparseIntArray.put(R.id.divider, 7);
        sparseIntArray.put(R.id.guideline, 8);
    }

    public ItemSmartAutomationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f36718r, f36719s));
    }

    @Override // com.tplink.iot.databinding.ItemSmartAutomationBinding
    public void d(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f36717p = smartActionViewModel;
        synchronized (this) {
            this.f36720q |= 2;
        }
        notifyPropertyChanged(3);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemSmartAutomationBinding
    public void e(@Nullable SmartInfo smartInfo) {
        this.f36716o = smartInfo;
        synchronized (this) {
            this.f36720q |= 1;
        }
        notifyPropertyChanged(BR.smartInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        String name;
        boolean zB;
        synchronized (this) {
            j11 = this.f36720q;
            this.f36720q = 0L;
        }
        SmartInfo smartInfo = this.f36716o;
        SmartActionViewModel smartActionViewModel = this.f36717p;
        long j12 = j11 & 7;
        boolean z11 = false;
        if (j12 != 0) {
            if ((j11 & 5) != 0) {
                zB = LocalSmartUtils.b(smartInfo);
                name = smartInfo != null ? smartInfo.getName() : null;
            } else {
                name = null;
                zB = false;
            }
            boolean zW0 = smartActionViewModel != null ? smartActionViewModel.w0(smartInfo != null ? smartInfo.getId() : null) : false;
            if (j12 != 0) {
                j11 |= zW0 ? 16L : 8L;
            }
            i11 = zW0 ? 0 : 8;
            z11 = zB;
            str = name;
        } else {
            i11 = 0;
        }
        if ((j11 & 5) != 0) {
            a.a(this.f36709c, smartInfo);
            b.k(this.f36710d, z11);
            TextViewBindingAdapter.setText(this.f36714i, str);
        }
        if ((j11 & 7) != 0) {
            this.f36715k.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36720q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36720q = 4L;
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

    private ItemSmartAutomationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[7], (Guideline) objArr[8], (ImageView) objArr[1], (ImageView) objArr[2], (ConstraintLayout) objArr[0], (SwitchCompat) objArr[6], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[4]);
        this.f36720q = -1L;
        this.f36709c.setTag(null);
        this.f36710d.setTag(null);
        this.f36711e.setTag(null);
        this.f36714i.setTag(null);
        this.f36715k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
