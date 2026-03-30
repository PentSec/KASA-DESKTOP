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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityHubAlarmSoundBindingImpl extends ActivityHubAlarmSoundBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27124y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27125z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27126w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f27127x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27125z = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 3);
        sparseIntArray.put(R.id.hub_alarm_title, 4);
        sparseIntArray.put(R.id.iv_hub_alarm, 5);
        sparseIntArray.put(R.id.ll_hub_alarm_switch, 6);
        sparseIntArray.put(R.id.hub_alarm_switch_description, 7);
        sparseIntArray.put(R.id.divider1, 8);
        sparseIntArray.put(R.id.tv_trigger_hub_alarm1, 9);
        sparseIntArray.put(R.id.tv_trigger_hub_alarm2, 10);
        sparseIntArray.put(R.id.divider2, 11);
        sparseIntArray.put(R.id.ll_hub_alarm, 12);
        sparseIntArray.put(R.id.hub_alarm_setting_description, 13);
        sparseIntArray.put(R.id.loading_view, 14);
    }

    public ActivityHubAlarmSoundBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f27124y, f27125z));
    }

    @Override // com.tplink.iot.databinding.ActivityHubAlarmSoundBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27123v = onClickListener;
        synchronized (this) {
            this.f27127x |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27127x;
            this.f27127x = 0L;
        }
        View.OnClickListener onClickListener = this.f27123v;
        if ((j11 & 3) != 0) {
            this.f27111c.setOnClickListener(onClickListener);
            this.f27113e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27127x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27127x = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityHubAlarmSoundBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (View) objArr[11], (LinearLayout) objArr[2], (TextView) objArr[13], (CheckBox) objArr[1], (TextView) objArr[7], (TextView) objArr[4], (ImageView) objArr[5], (LinearLayout) objArr[12], (LinearLayout) objArr[6], (CameraLoadingView) objArr[14], (Toolbar) objArr[3], (TextView) objArr[9], (TextView) objArr[10]);
        this.f27127x = -1L;
        this.f27111c.setTag(null);
        this.f27113e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27126w = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
