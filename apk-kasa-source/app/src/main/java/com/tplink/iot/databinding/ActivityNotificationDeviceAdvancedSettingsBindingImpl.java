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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationDeviceAdvancedSettingsBindingImpl extends ActivityNotificationDeviceAdvancedSettingsBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28542v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28543w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ScrollView f28544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f28546s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28543w = sparseIntArray;
        sparseIntArray.put(R.id.about_notification_card, 4);
        sparseIntArray.put(R.id.ll_toolbar, 5);
        sparseIntArray.put(R.id.tv_name, 6);
        sparseIntArray.put(R.id.card_allow_notifications, 7);
        sparseIntArray.put(R.id.tv_allow_notifications, 8);
        sparseIntArray.put(R.id.switch_allow_notifications, 9);
        sparseIntArray.put(R.id.tv_turn_off_notifications_tips, 10);
    }

    public ActivityNotificationDeviceAdvancedSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f28542v, f28543w));
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationDeviceAdvancedSettingsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28541p = onClickListener;
        synchronized (this) {
            this.f28546s |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationDeviceAdvancedSettingsBinding
    public void e(@Nullable MessagePushViewModel messagePushViewModel) {
        this.f28540o = messagePushViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28546s;
            this.f28546s = 0L;
        }
        View.OnClickListener onClickListener = this.f28541p;
        if ((j11 & 6) != 0) {
            this.f28533c.setOnClickListener(onClickListener);
            this.f28534d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28546s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28546s = 4L;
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

    private ActivityNotificationDeviceAdvancedSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[4], (CardView) objArr[7], (CardView) objArr[3], (ImageView) objArr[2], (LinearLayout) objArr[5], (SwitchCompat) objArr[9], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[10]);
        this.f28546s = -1L;
        this.f28533c.setTag(null);
        this.f28534d.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f28544q = scrollView;
        scrollView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f28545r = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
