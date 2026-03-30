package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationSettingBindingImpl extends ActivityNotificationSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts W = null;

    @Nullable
    private static final SparseIntArray X;

    @NonNull
    private final ScrollView P;
    private long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 6);
        sparseIntArray.put(R.id.tv_name, 7);
        sparseIntArray.put(R.id.tv_title_system_notifications, 8);
        sparseIntArray.put(R.id.tv_system, 9);
        sparseIntArray.put(R.id.iv_system_arrow_next, 10);
        sparseIntArray.put(R.id.card_promotion, 11);
        sparseIntArray.put(R.id.tv_promotions, 12);
        sparseIntArray.put(R.id.switch_promotion, 13);
        sparseIntArray.put(R.id.tv_device_notifications, 14);
        sparseIntArray.put(R.id.card_device_notifications, 15);
        sparseIntArray.put(R.id.ll_device, 16);
        sparseIntArray.put(R.id.tv_device, 17);
        sparseIntArray.put(R.id.switch_device, 18);
        sparseIntArray.put(R.id.view_divider, 19);
        sparseIntArray.put(R.id.tv_device_management, 20);
        sparseIntArray.put(R.id.tv_do_not_disturb, 21);
        sparseIntArray.put(R.id.tv_card_do_not_disturb, 22);
        sparseIntArray.put(R.id.tv_not_disturb_status, 23);
    }

    public ActivityNotificationSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, W, X));
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.M = onClickListener;
        synchronized (this) {
            this.Q |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationSettingBinding
    public void e(@Nullable MessagePushViewModel messagePushViewModel) {
        this.L = messagePushViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.Q;
            this.Q = 0L;
        }
        View.OnClickListener onClickListener = this.M;
        if ((j11 & 6) != 0) {
            this.f28563b.setOnClickListener(onClickListener);
            this.f28565d.setOnClickListener(onClickListener);
            this.f28566e.setOnClickListener(onClickListener);
            this.f28567f.setOnClickListener(onClickListener);
            this.f28570k.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Q = 4L;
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

    private ActivityNotificationSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[15], (CardView) objArr[5], (CardView) objArr[11], (CardView) objArr[3], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[10], (LinearLayout) objArr[16], (LinearLayout) objArr[4], (LinearLayout) objArr[6], (SwitchCompat) objArr[18], (SwitchCompat) objArr[13], (TextView) objArr[22], (TextView) objArr[17], (TextView) objArr[20], (TextView) objArr[14], (TextView) objArr[21], (TextView) objArr[7], (TextView) objArr[23], (TextView) objArr[12], (TextView) objArr[9], (TextView) objArr[8], (View) objArr[19]);
        this.Q = -1L;
        this.f28563b.setTag(null);
        this.f28565d.setTag(null);
        this.f28566e.setTag(null);
        this.f28567f.setTag(null);
        this.f28570k.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.P = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
