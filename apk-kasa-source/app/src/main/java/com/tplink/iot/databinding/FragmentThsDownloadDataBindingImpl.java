package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.ths.THSCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentThsDownloadDataBindingImpl extends FragmentThsDownloadDataBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final ConstraintLayout W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.ll_done, 6);
        sparseIntArray.put(R.id.iv_export_success, 7);
        sparseIntArray.put(R.id.tv_export_success_tips, 8);
        sparseIntArray.put(R.id.nested_scroll_view, 9);
        sparseIntArray.put(R.id.tv_title, 10);
        sparseIntArray.put(R.id.tv_desc, 11);
        sparseIntArray.put(R.id.ll_input, 12);
        sparseIntArray.put(R.id.edit_email, 13);
        sparseIntArray.put(R.id.tv_interval, 14);
        sparseIntArray.put(R.id.fl_interval_picker, 15);
        sparseIntArray.put(R.id.number_picker, 16);
        sparseIntArray.put(R.id.unit_picker, 17);
        sparseIntArray.put(R.id.divider, 18);
        sparseIntArray.put(R.id.tv_interval_note, 19);
        sparseIntArray.put(R.id.tv_date_from, 20);
        sparseIntArray.put(R.id.start_calendar_view, 21);
        sparseIntArray.put(R.id.divider_from, 22);
        sparseIntArray.put(R.id.tv_date_to, 23);
        sparseIntArray.put(R.id.end_calendar_View, 24);
        sparseIntArray.put(R.id.tv_select_date_warning, 25);
        sparseIntArray.put(R.id.fl_btn, 26);
    }

    public FragmentThsDownloadDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 27, Y, Z));
    }

    @Override // com.tplink.iot.databinding.FragmentThsDownloadDataBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.Q = onClickListener;
        synchronized (this) {
            this.X |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.X;
            this.X = 0L;
        }
        View.OnClickListener onClickListener = this.Q;
        if ((j11 & 3) != 0) {
            this.f35858a.setOnClickListener(onClickListener);
            this.f35865i.setOnClickListener(onClickListener);
            this.f35871s.setOnClickListener(onClickListener);
            this.f35872v.setOnClickListener(onClickListener);
            this.f35873w.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.X != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.X = 2L;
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

    private FragmentThsDownloadDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[5], (View) objArr[18], (View) objArr[22], (DrawableEditText) objArr[13], (THSCalendarView) objArr[24], (FrameLayout) objArr[26], (FrameLayout) objArr[15], (ImageView) objArr[1], (ImageView) objArr[7], (LinearLayout) objArr[6], (LinearLayout) objArr[12], (NestedScrollView) objArr[9], (NumberPickerView) objArr[16], (RelativeLayout) objArr[4], (RelativeLayout) objArr[3], (RelativeLayout) objArr[2], (THSCalendarView) objArr[21], (TextView) objArr[20], (TextView) objArr[23], (TextView) objArr[11], (TextView) objArr[8], (TextView) objArr[14], (TextView) objArr[19], (TextView) objArr[25], (TextView) objArr[10], (NumberPickerView) objArr[17]);
        this.X = -1L;
        this.f35858a.setTag(null);
        this.f35865i.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.W = constraintLayout;
        constraintLayout.setTag(null);
        this.f35871s.setTag(null);
        this.f35872v.setTag(null);
        this.f35873w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
