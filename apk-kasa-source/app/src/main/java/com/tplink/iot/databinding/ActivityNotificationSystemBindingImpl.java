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
public class ActivityNotificationSystemBindingImpl extends ActivityNotificationSystemBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28595x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28596y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ScrollView f28597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f28598w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28596y = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 2);
        sparseIntArray.put(R.id.tv_name, 3);
        sparseIntArray.put(R.id.card_device_sharing, 4);
        sparseIntArray.put(R.id.tv_device_sharing, 5);
        sparseIntArray.put(R.id.switch_device_sharing, 6);
        sparseIntArray.put(R.id.card_firmware_update, 7);
        sparseIntArray.put(R.id.tv_firmware_update, 8);
        sparseIntArray.put(R.id.switch_firmware_update, 9);
        sparseIntArray.put(R.id.card_new_device_found, 10);
        sparseIntArray.put(R.id.tv_new_device_found, 11);
        sparseIntArray.put(R.id.switch_new_device_found, 12);
    }

    public ActivityNotificationSystemBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f28595x, f28596y));
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationSystemBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28594s = onClickListener;
        synchronized (this) {
            this.f28598w |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationSystemBinding
    public void e(@Nullable MessagePushViewModel messagePushViewModel) {
        this.f28593r = messagePushViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28598w;
            this.f28598w = 0L;
        }
        View.OnClickListener onClickListener = this.f28594s;
        if ((j11 & 6) != 0) {
            this.f28584d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28598w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28598w = 4L;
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

    private ActivityNotificationSystemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[4], (CardView) objArr[7], (CardView) objArr[10], (ImageView) objArr[1], (LinearLayout) objArr[2], (SwitchCompat) objArr[6], (SwitchCompat) objArr[9], (SwitchCompat) objArr[12], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[3], (TextView) objArr[11]);
        this.f28598w = -1L;
        this.f28584d.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f28597v = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
