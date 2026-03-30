package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKe110HistoryDataDayBindingImpl extends FragmentKe110HistoryDataDayBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33412r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33413s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33414p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33415q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33413s = sparseIntArray;
        sparseIntArray.put(R.id.cv_temp, 6);
        sparseIntArray.put(R.id.temp_chart, 7);
        sparseIntArray.put(R.id.cv_humidity, 8);
        sparseIntArray.put(R.id.humidity_chart, 9);
    }

    public FragmentKe110HistoryDataDayBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f33412r, f33413s));
    }

    @Override // com.tplink.iot.databinding.FragmentKe110HistoryDataDayBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33411o = onClickListener;
        synchronized (this) {
            this.f33415q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33415q;
            this.f33415q = 0L;
        }
        View.OnClickListener onClickListener = this.f33411o;
        if ((j11 & 3) != 0) {
            this.f33405d.setOnClickListener(onClickListener);
            this.f33406e.setOnClickListener(onClickListener);
            this.f33408g.setOnClickListener(onClickListener);
            this.f33409i.setOnClickListener(onClickListener);
            this.f33410k.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33415q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33415q = 2L;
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

    private FragmentKe110HistoryDataDayBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[8], (CardView) objArr[6], (TempHumidityLineChartView) objArr[9], (ImageView) objArr[3], (ImageView) objArr[1], (TempHumidityLineChartView) objArr[7], (TextViewPlus) objArr[2], (TextViewPlus) objArr[5], (TextViewPlus) objArr[4]);
        this.f33415q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33414p = constraintLayout;
        constraintLayout.setTag(null);
        this.f33405d.setTag(null);
        this.f33406e.setTag(null);
        this.f33408g.setTag(null);
        this.f33409i.setTag(null);
        this.f33410k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
