package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevices.kasatrv.view.chart.HeatingTimeBarChartView;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityBarChartView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKe110HistoryDataMonthAndYearBindingImpl extends FragmentKe110HistoryDataMonthAndYearBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33422k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33423o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ScrollView f33424g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f33425i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33423o = sparseIntArray;
        sparseIntArray.put(R.id.rl_info, 1);
        sparseIntArray.put(R.id.cv_temp, 2);
        sparseIntArray.put(R.id.temp_bar_chart, 3);
        sparseIntArray.put(R.id.cv_humidity, 4);
        sparseIntArray.put(R.id.humidity_bar_chart, 5);
        sparseIntArray.put(R.id.heating_time_bar_chart, 6);
    }

    public FragmentKe110HistoryDataMonthAndYearBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f33422k, f33423o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33425i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33425i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33425i = 1L;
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

    private FragmentKe110HistoryDataMonthAndYearBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[4], (CardView) objArr[2], (HeatingTimeBarChartView) objArr[6], (TempHumidityBarChartView) objArr[5], (LinearLayout) objArr[1], (TempHumidityBarChartView) objArr[3]);
        this.f33425i = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f33424g = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
