package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityEffectiveTimeBindingImpl extends ActivityEffectiveTimeBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26668v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26669w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f26671s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26669w = sparseIntArray;
        sparseIntArray.put(R.id.cv_all_day, 1);
        sparseIntArray.put(R.id.tv_all_day, 2);
        sparseIntArray.put(R.id.cv_custom, 3);
        sparseIntArray.put(R.id.tv_custom_time, 4);
        sparseIntArray.put(R.id.ll_custom_time, 5);
        sparseIntArray.put(R.id.start_time, 6);
        sparseIntArray.put(R.id.tv_start_offset, 7);
        sparseIntArray.put(R.id.iv_icon, 8);
        sparseIntArray.put(R.id.end_time, 9);
        sparseIntArray.put(R.id.tv_end_offset, 10);
        sparseIntArray.put(R.id.item_schedule_next_day_tv, 11);
        sparseIntArray.put(R.id.weekday_picker_view, 12);
    }

    public ActivityEffectiveTimeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f26668v, f26669w));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26671s = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26671s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26671s = 1L;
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

    private ActivityEffectiveTimeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[1], (CardView) objArr[3], (TextView) objArr[9], (TextView) objArr[11], (ImageView) objArr[8], (LinearLayout) objArr[5], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[10], (TextView) objArr[7], (WeekdayPickerView) objArr[12]);
        this.f26671s = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26670r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
