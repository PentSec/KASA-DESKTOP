package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationDeviceManagementBindingImpl extends ActivityNotificationDeviceManagementBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28558s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28559v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f28561r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28559v = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 2);
        sparseIntArray.put(R.id.tv_name, 3);
        sparseIntArray.put(R.id.tv_open_tips, 4);
        sparseIntArray.put(R.id.ll_drop_down, 5);
        sparseIntArray.put(R.id.tv_family_name, 6);
        sparseIntArray.put(R.id.iv_drop_down, 7);
        sparseIntArray.put(R.id.rcv_devices, 8);
        sparseIntArray.put(R.id.tv_empty_layout, 9);
    }

    public ActivityNotificationDeviceManagementBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28558s, f28559v));
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationDeviceManagementBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28557p = onClickListener;
        synchronized (this) {
            this.f28561r |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationDeviceManagementBinding
    public void e(@Nullable MessagePushViewModel messagePushViewModel) {
        this.f28556o = messagePushViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28561r;
            this.f28561r = 0L;
        }
        View.OnClickListener onClickListener = this.f28557p;
        if ((j11 & 6) != 0) {
            this.f28547a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28561r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28561r = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 == i11) {
            e((MessagePushViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityNotificationDeviceManagementBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[7], (LinearLayout) objArr[5], (LinearLayout) objArr[2], (RecyclerView) objArr[8], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[4]);
        this.f28561r = -1L;
        this.f28547a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28560q = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
