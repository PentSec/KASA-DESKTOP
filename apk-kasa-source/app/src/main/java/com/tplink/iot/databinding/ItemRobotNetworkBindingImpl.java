package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import ku.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotNetworkBindingImpl extends ItemRobotNetworkBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36625g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36626i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f36628f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36626i = sparseIntArray;
        sparseIntArray.put(R.id.iv_status, 3);
    }

    public ItemRobotNetworkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36625g, f36626i));
    }

    public void d(@Nullable WirelessConnectedStatus wirelessConnectedStatus) {
        this.f36624d = wirelessConnectedStatus;
        synchronized (this) {
            this.f36628f |= 1;
        }
        notifyPropertyChanged(BR.wirelessInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36628f;
            this.f36628f = 0L;
        }
        WirelessConnectedStatus wirelessConnectedStatus = this.f36624d;
        long j12 = j11 & 3;
        int iF = 0;
        String ssid = null;
        if (j12 != 0) {
            if (wirelessConnectedStatus != null) {
                ssid = wirelessConnectedStatus.getSsid();
                iF = wirelessConnectedStatus.getSignalLevel();
            }
            iF = f.f(iF);
        }
        if (j12 != 0) {
            a.b(this.f36621a, iF);
            TextViewBindingAdapter.setText(this.f36623c, ssid);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36628f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36628f = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (231 != i11) {
            return false;
        }
        d((WirelessConnectedStatus) obj);
        return true;
    }

    private ItemRobotNetworkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[3], (AppCompatTextView) objArr[1]);
        this.f36628f = -1L;
        this.f36621a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36627e = constraintLayout;
        constraintLayout.setTag(null);
        this.f36623c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
