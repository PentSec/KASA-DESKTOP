package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySensorNotificationsBindingImpl extends ActivitySensorNotificationsBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29710y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f29711z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(17);
        A = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_me_notification_switch_close_tips"}, new int[]{8}, new int[]{R.layout.layout_me_notification_switch_close_tips});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 9);
        sparseIntArray.put(R.id.toolbar_title, 10);
        sparseIntArray.put(R.id.tv_notification, 11);
        sparseIntArray.put(R.id.switch_notification, 12);
        sparseIntArray.put(R.id.bottom_divider, 13);
        sparseIntArray.put(R.id.item_notification_desc, 14);
        sparseIntArray.put(R.id.tv_time, 15);
        sparseIntArray.put(R.id.rg_time, 16);
    }

    public ActivitySensorNotificationsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, A, B));
    }

    private boolean e(LayoutMeNotificationSwitchCloseTipsBinding layoutMeNotificationSwitchCloseTipsBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29711z |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySensorNotificationsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29709x = onClickListener;
        synchronized (this) {
            this.f29711z |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29711z;
            this.f29711z = 0L;
        }
        View.OnClickListener onClickListener = this.f29709x;
        if ((j11 & 6) != 0) {
            this.f29695c.setOnClickListener(onClickListener);
            this.f29697e.setOnClickListener(onClickListener);
            this.f29698f.setOnClickListener(onClickListener);
            this.f29699g.setOnClickListener(onClickListener);
            this.f29700i.setOnClickListener(onClickListener);
            this.f29706s.setOnClickListener(onClickListener);
            this.f29707v.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f29694b);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29711z != 0) {
                return true;
            }
            return this.f29694b.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29711z = 4L;
        }
        this.f29694b.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((LayoutMeNotificationSwitchCloseTipsBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29694b.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivitySensorNotificationsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[13], (LayoutMeNotificationSwitchCloseTipsBinding) objArr[8], (ItemSettingLayout) objArr[7], (TextView) objArr[14], (RadioButton) objArr[1], (RadioButton) objArr[6], (RadioButton) objArr[2], (RadioButton) objArr[4], (RadioGroup) objArr[16], (TPSwitchCompat) objArr[12], (Toolbar) objArr[9], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[15]);
        this.f29711z = -1L;
        setContainedBinding(this.f29694b);
        this.f29695c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29710y = linearLayout;
        linearLayout.setTag(null);
        this.f29697e.setTag(null);
        this.f29698f.setTag(null);
        this.f29699g.setTag(null);
        this.f29700i.setTag(null);
        this.f29706s.setTag(null);
        this.f29707v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
