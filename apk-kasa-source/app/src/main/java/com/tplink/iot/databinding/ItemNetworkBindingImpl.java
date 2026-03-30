package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.model.WirelessConnectedStatusEnum;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import ku.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemNetworkBindingImpl extends ItemNetworkBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36457k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36458o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36459g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36460i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36458o = sparseIntArray;
        sparseIntArray.put(R.id.layout_content, 4);
        sparseIntArray.put(R.id.tv_remove, 5);
    }

    public ItemNetworkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36457k, f36458o));
    }

    @Override // com.tplink.iot.databinding.ItemNetworkBinding
    public void d(@Nullable WirelessConnectedStatus wirelessConnectedStatus) {
        this.f36456f = wirelessConnectedStatus;
        synchronized (this) {
            this.f36460i |= 1;
        }
        notifyPropertyChanged(BR.wirelessInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        String ssid;
        int signalLevel;
        synchronized (this) {
            j11 = this.f36460i;
            this.f36460i = 0L;
        }
        WirelessConnectedStatus wirelessConnectedStatus = this.f36456f;
        long j12 = j11 & 3;
        String status = null;
        int i12 = 0;
        if (j12 != 0) {
            String value = WirelessConnectedStatusEnum.CONNECTED.getValue();
            if (wirelessConnectedStatus != null) {
                status = wirelessConnectedStatus.getStatus();
                ssid = wirelessConnectedStatus.getSsid();
                signalLevel = wirelessConnectedStatus.getSignalLevel();
            } else {
                ssid = null;
                signalLevel = 0;
            }
            boolean zEquals = value != null ? value.equals(status) : false;
            if (j12 != 0) {
                j11 |= zEquals ? 8L : 4L;
            }
            int iF = f.f(signalLevel);
            int i13 = zEquals ? 2131235167 : 2131235106;
            status = ssid;
            i12 = iF;
            i11 = i13;
        } else {
            i11 = 0;
        }
        if ((j11 & 3) != 0) {
            a.b(this.f36451a, i12);
            a.b(this.f36452b, i11);
            TextViewBindingAdapter.setText(this.f36455e, status);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36460i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36460i = 2L;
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

    private ItemNetworkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[1], (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[4], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[2]);
        this.f36460i = -1L;
        this.f36451a.setTag(null);
        this.f36452b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36459g = linearLayout;
        linearLayout.setTag(null);
        this.f36455e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
