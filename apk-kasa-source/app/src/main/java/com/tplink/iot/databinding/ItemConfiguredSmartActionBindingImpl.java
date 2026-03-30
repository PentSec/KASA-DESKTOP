package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.view.smart.utils.a;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ItemConfiguredSmartActionBindingImpl extends ItemConfiguredSmartActionBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36283q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36284r;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f36285p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36284r = sparseIntArray;
        sparseIntArray.put(R.id.tv_automation_description, 4);
        sparseIntArray.put(R.id.switch_automation, 5);
        sparseIntArray.put(R.id.divider, 6);
        sparseIntArray.put(R.id.guideline, 7);
    }

    public ItemConfiguredSmartActionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f36283q, f36284r));
    }

    @Override // com.tplink.iot.databinding.ItemConfiguredSmartActionBinding
    public void d(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f36282o = smartActionViewModel;
    }

    @Override // com.tplink.iot.databinding.ItemConfiguredSmartActionBinding
    public void e(@Nullable SmartInfo smartInfo) {
        this.f36281k = smartInfo;
        synchronized (this) {
            this.f36285p |= 1;
        }
        notifyPropertyChanged(BR.smartInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zB;
        synchronized (this) {
            j11 = this.f36285p;
            this.f36285p = 0L;
        }
        SmartInfo smartInfo = this.f36281k;
        long j12 = j11 & 5;
        String name = null;
        if (j12 != 0) {
            zB = LocalSmartUtils.b(smartInfo);
            if (smartInfo != null) {
                name = smartInfo.getName();
            }
        } else {
            zB = false;
        }
        if (j12 != 0) {
            a.a(this.f36275c, smartInfo);
            b.k(this.f36276d, zB);
            TextViewBindingAdapter.setText(this.f36280i, name);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36285p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36285p = 4L;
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

    private ItemConfiguredSmartActionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[6], (Guideline) objArr[7], (ImageView) objArr[1], (ImageView) objArr[2], (ConstraintLayout) objArr[0], (TPSwitchCompat) objArr[5], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3]);
        this.f36285p = -1L;
        this.f36275c.setTag(null);
        this.f36276d.setTag(null);
        this.f36277e.setTag(null);
        this.f36280i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
