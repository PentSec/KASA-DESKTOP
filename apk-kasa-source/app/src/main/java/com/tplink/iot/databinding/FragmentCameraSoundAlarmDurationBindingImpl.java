package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraSoundAlarmDurationBindingImpl extends FragmentCameraSoundAlarmDurationBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31855r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31856s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f31858q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31856s = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.radio_group, 3);
        sparseIntArray.put(R.id.rb_default, 4);
        sparseIntArray.put(R.id.rb_custom, 5);
        sparseIntArray.put(R.id.layout_custom, 6);
        sparseIntArray.put(R.id.divider_custom, 7);
        sparseIntArray.put(R.id.rv_durations, 8);
        sparseIntArray.put(R.id.sec_picker, 9);
    }

    public FragmentCameraSoundAlarmDurationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f31855r, f31856s));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraSoundAlarmDurationBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31854o = onClickListener;
        synchronized (this) {
            this.f31858q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31858q;
            this.f31858q = 0L;
        }
        View.OnClickListener onClickListener = this.f31854o;
        if ((j11 & 3) != 0) {
            this.f31846b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31858q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31858q = 2L;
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

    private FragmentCameraSoundAlarmDurationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[7], (ImageView) objArr[1], (NestedScrollView) objArr[6], (RadioGroup) objArr[3], (RadioButton) objArr[5], (RadioButton) objArr[4], (RecyclerView) objArr[8], (NumberPickerView) objArr[9], (TextView) objArr[2]);
        this.f31858q = -1L;
        this.f31846b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31857p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
