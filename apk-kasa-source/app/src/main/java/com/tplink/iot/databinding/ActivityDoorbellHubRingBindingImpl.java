package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.setting.ScheduleView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoorbellHubRingBindingImpl extends ActivityDoorbellHubRingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A = null;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26609y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f26610z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 3);
        sparseIntArray.put(R.id.doorbell_title, 4);
        sparseIntArray.put(R.id.tv_doorbell_hub_ring_description, 5);
        sparseIntArray.put(R.id.tv_doorbell_hub_ring_note_description, 6);
        sparseIntArray.put(R.id.iv_doorbell_hub_ring, 7);
        sparseIntArray.put(R.id.ll_doorbell_hub_switch, 8);
        sparseIntArray.put(R.id.doorbell_hub_ring_switch_description, 9);
        sparseIntArray.put(R.id.divider1, 10);
        sparseIntArray.put(R.id.ll_hub_ring, 11);
        sparseIntArray.put(R.id.doorbell_ring_setting_description, 12);
        sparseIntArray.put(R.id.tv_schedule, 13);
        sparseIntArray.put(R.id.scheduleView, 14);
        sparseIntArray.put(R.id.loading_view, 15);
    }

    public ActivityDoorbellHubRingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, A, B));
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellHubRingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26607w = onClickListener;
        synchronized (this) {
            this.f26610z |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    public void e(@Nullable DoorBellRingViewModel doorBellRingViewModel) {
        this.f26608x = doorBellRingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26610z;
            this.f26610z = 0L;
        }
        View.OnClickListener onClickListener = this.f26607w;
        if ((j11 & 5) != 0) {
            this.f26593b.setOnClickListener(onClickListener);
            this.f26594c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26610z != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26610z = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DoorBellRingViewModel) obj);
        }
        return true;
    }

    private ActivityDoorbellHubRingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[10], (LinearLayout) objArr[2], (CheckBox) objArr[1], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[4], (ImageView) objArr[7], (LinearLayout) objArr[8], (LinearLayout) objArr[11], (CameraLoadingView) objArr[15], (Toolbar) objArr[3], (ScheduleView) objArr[14], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[13]);
        this.f26610z = -1L;
        this.f26593b.setTag(null);
        this.f26594c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26609y = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
