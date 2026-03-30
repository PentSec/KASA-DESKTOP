package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAwayModeKasaStyleBindingImpl extends ActivityAwayModeKasaStyleBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25688w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25689x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25690s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f25691v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25689x = sparseIntArray;
        sparseIntArray.put(R.id.tv_away_mode_instr, 1);
        sparseIntArray.put(R.id.tv_period_start_time, 2);
        sparseIntArray.put(R.id.iv_arrow, 3);
        sparseIntArray.put(R.id.tv_period_end_time, 4);
        sparseIntArray.put(R.id.tv_start_offset, 5);
        sparseIntArray.put(R.id.tv_end_offset, 6);
        sparseIntArray.put(R.id.tv_next_day, 7);
        sparseIntArray.put(R.id.layout_selected_weekday_display, 8);
        sparseIntArray.put(R.id.selected_weekday_display, 9);
        sparseIntArray.put(R.id.layout_weekday_repeat_display, 10);
        sparseIntArray.put(R.id.weekday_picker_view, 11);
        sparseIntArray.put(R.id.btn_start, 12);
        sparseIntArray.put(R.id.btn_stop, 13);
    }

    public ActivityAwayModeKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f25688w, f25689x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f25691v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25691v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25691v = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityAwayModeKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton) objArr[12], (Button) objArr[13], (ImageView) objArr[3], (LinearLayout) objArr[8], (LinearLayout) objArr[10], (TextView) objArr[9], (TextView) objArr[1], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[5], (WeekdayPickerView) objArr[11]);
        this.f25691v = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25690s = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
