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
import com.tplink.iot.viewmodel.home.NotificationCenterViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationCenterV2BindingImpl extends ActivityNotificationCenterV2Binding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28527y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28528z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28529w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f28530x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28528z = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 3);
        sparseIntArray.put(R.id.tv_name, 4);
        sparseIntArray.put(R.id.refresh_layout, 5);
        sparseIntArray.put(R.id.cl_content, 6);
        sparseIntArray.put(R.id.cl_important_message, 7);
        sparseIntArray.put(R.id.ll_fold, 8);
        sparseIntArray.put(R.id.card_fold_shadow, 9);
        sparseIntArray.put(R.id.rcv_important_message_list, 10);
        sparseIntArray.put(R.id.tv_message, 11);
        sparseIntArray.put(R.id.rcv_category_message_list, 12);
        sparseIntArray.put(R.id.tv_empty_layout, 13);
    }

    public ActivityNotificationCenterV2BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f28527y, f28528z));
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationCenterV2Binding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28526v = onClickListener;
        synchronized (this) {
            this.f28530x |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationCenterV2Binding
    public void e(@Nullable NotificationCenterViewModel notificationCenterViewModel) {
        this.f28525s = notificationCenterViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28530x;
            this.f28530x = 0L;
        }
        View.OnClickListener onClickListener = this.f28526v;
        if ((j11 & 6) != 0) {
            this.f28515d.setOnClickListener(onClickListener);
            this.f28516e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28530x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28530x = 4L;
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
            e((NotificationCenterViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityNotificationCenterV2BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[9], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[7], (ImageView) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[8], (LinearLayout) objArr[3], (RecyclerView) objArr[12], (RecyclerView) objArr[10], (PullToRefreshContainer) objArr[5], (TextView) objArr[13], (TextView) objArr[11], (TextView) objArr[4]);
        this.f28530x = -1L;
        this.f28515d.setTag(null);
        this.f28516e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28529w = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
