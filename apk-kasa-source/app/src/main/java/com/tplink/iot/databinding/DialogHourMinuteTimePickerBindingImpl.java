package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.timepicker.HourMinuteTimePickerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class DialogHourMinuteTimePickerBindingImpl extends DialogHourMinuteTimePickerBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30854i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30855k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30857g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30855k = sparseIntArray;
        sparseIntArray.put(R.id.top_operation, 3);
        sparseIntArray.put(R.id.hour_minute_time_picker, 4);
    }

    public DialogHourMinuteTimePickerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30854i, f30855k));
    }

    @Override // com.tplink.iot.databinding.DialogHourMinuteTimePickerBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30853e = onClickListener;
        synchronized (this) {
            this.f30857g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30857g;
            this.f30857g = 0L;
        }
        View.OnClickListener onClickListener = this.f30853e;
        if ((j11 & 3) != 0) {
            this.f30851c.setOnClickListener(onClickListener);
            this.f30852d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30857g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30857g = 2L;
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

    private DialogHourMinuteTimePickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (HourMinuteTimePickerView) objArr[4], (RelativeLayout) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.f30857g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30856f = linearLayout;
        linearLayout.setTag(null);
        this.f30851c.setTag(null);
        this.f30852d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
