package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.ths.view.chart.TempHumidityBarChart;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentThsHistoryDataBindingImpl extends FragmentThsHistoryDataBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35888s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35889v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ScrollView f35890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f35891r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35889v = sparseIntArray;
        sparseIntArray.put(R.id.rl_info, 1);
        sparseIntArray.put(R.id.cv_temp, 2);
        sparseIntArray.put(R.id.temp_chart, 3);
        sparseIntArray.put(R.id.temp_bar_chart, 4);
        sparseIntArray.put(R.id.cv_humidity, 5);
        sparseIntArray.put(R.id.humidity_chart, 6);
        sparseIntArray.put(R.id.humidity_bar_chart, 7);
        sparseIntArray.put(R.id.tv_humidity_note_mark_red, 8);
        sparseIntArray.put(R.id.rl_empty, 9);
        sparseIntArray.put(R.id.iv_no_data, 10);
        sparseIntArray.put(R.id.tv_no_data, 11);
    }

    public FragmentThsHistoryDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f35888s, f35889v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35891r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35891r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35891r = 1L;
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

    private FragmentThsHistoryDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[5], (CardView) objArr[2], (TempHumidityBarChart) objArr[7], (TempHumidityLineChart) objArr[6], (ImageView) objArr[10], (RelativeLayout) objArr[9], (LinearLayout) objArr[1], (TempHumidityBarChart) objArr[4], (TempHumidityLineChart) objArr[3], (TextView) objArr[8], (TextView) objArr[11]);
        this.f35891r = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f35890q = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
