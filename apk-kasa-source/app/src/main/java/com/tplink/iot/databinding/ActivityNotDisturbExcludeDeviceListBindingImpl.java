package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotDisturbExcludeDeviceListBindingImpl extends ActivityNotDisturbExcludeDeviceListBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28466o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28467p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28468i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f28469k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28467p = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 3);
        sparseIntArray.put(R.id.tv_name, 4);
        sparseIntArray.put(R.id.card_device_notifications, 5);
        sparseIntArray.put(R.id.rcv_devices, 6);
    }

    public ActivityNotDisturbExcludeDeviceListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f28466o, f28467p));
    }

    @Override // com.tplink.iot.databinding.ActivityNotDisturbExcludeDeviceListBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28465g = onClickListener;
        synchronized (this) {
            this.f28469k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28469k;
            this.f28469k = 0L;
        }
        View.OnClickListener onClickListener = this.f28465g;
        if ((j11 & 3) != 0) {
            this.f28460b.setOnClickListener(onClickListener);
            this.f28461c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28469k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28469k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityNotDisturbExcludeDeviceListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[5], (ImageView) objArr[2], (ImageView) objArr[1], (LinearLayout) objArr[3], (RecyclerView) objArr[6], (TextView) objArr[4]);
        this.f28469k = -1L;
        this.f28460b.setTag(null);
        this.f28461c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28468i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
