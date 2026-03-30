package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmTypeViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlarmTypeBindingImpl extends ActivityAlarmTypeBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25534o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25535p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25536i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f25537k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25535p = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.radio_group, 5);
    }

    public ActivityAlarmTypeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f25534o, f25535p));
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmTypeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25532f = onClickListener;
        synchronized (this) {
            this.f25537k |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmTypeBinding
    public void e(@Nullable AlarmTypeViewModel alarmTypeViewModel) {
        this.f25533g = alarmTypeViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25537k;
            this.f25537k = 0L;
        }
        View.OnClickListener onClickListener = this.f25532f;
        if ((j11 & 5) != 0) {
            this.f25527a.setOnClickListener(onClickListener);
            this.f25529c.setOnClickListener(onClickListener);
            this.f25530d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25537k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25537k = 4L;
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
            e((AlarmTypeViewModel) obj);
        }
        return true;
    }

    private ActivityAlarmTypeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RadioButton) objArr[2], (RadioGroup) objArr[5], (RadioButton) objArr[1], (RadioButton) objArr[3], (Toolbar) objArr[4]);
        this.f25537k = -1L;
        this.f25527a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25536i = linearLayout;
        linearLayout.setTag(null);
        this.f25529c.setTag(null);
        this.f25530d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
