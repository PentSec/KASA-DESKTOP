package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaThsDetailBindingImpl extends FragmentKasaThsDetailBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33244i1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33245p1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private long f33246b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33247p0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(31);
        f33244i1 = includedLayouts;
        includedLayouts.setIncludes(5, new String[]{"layout_hub_version_lower_tip_detail_card"}, new int[]{7}, new int[]{R.layout.layout_hub_version_lower_tip_detail_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33245p1 = sparseIntArray;
        sparseIntArray.put(R.id.ll_warning, 8);
        sparseIntArray.put(R.id.cv_uncomfortable_warning, 9);
        sparseIntArray.put(R.id.cv_low_battery, 10);
        sparseIntArray.put(R.id.tv_replace_battery, 11);
        sparseIntArray.put(R.id.ll_feature_content, 12);
        sparseIntArray.put(R.id.firmware_error_status_view, 13);
        sparseIntArray.put(R.id.cv_current_info, 14);
        sparseIntArray.put(R.id.iv_temperature, 15);
        sparseIntArray.put(R.id.tv_temperature_title, 16);
        sparseIntArray.put(R.id.tv_temperature, 17);
        sparseIntArray.put(R.id.id_tv_humidity_unit, 18);
        sparseIntArray.put(R.id.divider, 19);
        sparseIntArray.put(R.id.iv_humidity, 20);
        sparseIntArray.put(R.id.tv_humidity_title, 21);
        sparseIntArray.put(R.id.tv_humidity, 22);
        sparseIntArray.put(R.id.id_tv_temperature_unit, 23);
        sparseIntArray.put(R.id.tv_history_title, 24);
        sparseIntArray.put(R.id.cv_chart, 25);
        sparseIntArray.put(R.id.temp_chart, 26);
        sparseIntArray.put(R.id.humidity_chart, 27);
        sparseIntArray.put(R.id.tv_note_mark_red, 28);
        sparseIntArray.put(R.id.ll_smart_action, 29);
        sparseIntArray.put(R.id.tv_smart_action, 30);
    }

    public FragmentKasaThsDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 31, f33244i1, f33245p1));
    }

    private boolean d(LayoutHubVersionLowerTipDetailCardBinding layoutHubVersionLowerTipDetailCardBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33246b1 |= 1;
        }
        return true;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.Z = onClickListener;
        synchronized (this) {
            this.f33246b1 |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33246b1;
            this.f33246b1 = 0L;
        }
        View.OnClickListener onClickListener = this.Z;
        if ((j11 & 6) != 0) {
            this.f33228d.setOnClickListener(onClickListener);
            this.f33236q.setOnClickListener(onClickListener);
            this.f33238s.setOnClickListener(onClickListener);
            this.f33240w.d(onClickListener);
            this.X.setOnClickListener(onClickListener);
            this.Y.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f33240w);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f33246b1 != 0) {
                return true;
            }
            return this.f33240w.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33246b1 = 4L;
        }
        this.f33240w.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LayoutHubVersionLowerTipDetailCardBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33240w.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        e((View.OnClickListener) obj);
        return true;
    }

    private FragmentKasaThsDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CardView) objArr[25], (CardView) objArr[14], (CardView) objArr[10], (CardView) objArr[6], (CardView) objArr[9], (View) objArr[19], (FirmwareErrorStatusView) objArr[13], (FrameLayout) objArr[5], (TempHumidityLineChart) objArr[27], (TextView) objArr[18], (TextView) objArr[23], (ImageView) objArr[2], (ImageView) objArr[20], (ImageView) objArr[3], (ImageView) objArr[15], (LayoutHubVersionLowerTipDetailCardBinding) objArr[7], (LinearLayout) objArr[12], (LinearLayout) objArr[29], (LinearLayout) objArr[8], (TempHumidityLineChart) objArr[26], (TextView) objArr[24], (TextView) objArr[22], (TextView) objArr[21], (TextView) objArr[28], (TextView) objArr[11], (TextView) objArr[30], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[4], (TextView) objArr[1]);
        this.f33246b1 = -1L;
        this.f33228d.setTag(null);
        this.f33232i.setTag(null);
        this.f33236q.setTag(null);
        this.f33238s.setTag(null);
        setContainedBinding(this.f33240w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33247p0 = constraintLayout;
        constraintLayout.setTag(null);
        this.X.setTag(null);
        this.Y.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
