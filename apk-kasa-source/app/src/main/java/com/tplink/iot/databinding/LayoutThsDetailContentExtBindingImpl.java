package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutThsDetailContentExtBindingImpl extends LayoutThsDetailContentExtBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38245p0;

    @NonNull
    private final RelativeLayout X;
    private long Y;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(28);
        Z = includedLayouts;
        includedLayouts.setIncludes(4, new String[]{"layout_hub_version_lower_tip_detail_card"}, new int[]{5}, new int[]{R.layout.layout_hub_version_lower_tip_detail_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38245p0 = sparseIntArray;
        sparseIntArray.put(R.id.fl_warning, 6);
        sparseIntArray.put(R.id.cv_uncomfortable_warning, 7);
        sparseIntArray.put(R.id.tv_warning, 8);
        sparseIntArray.put(R.id.cv_low_battery, 9);
        sparseIntArray.put(R.id.tv_replace_battery, 10);
        sparseIntArray.put(R.id.ll_feature_content, 11);
        sparseIntArray.put(R.id.firmware_error_status_view, 12);
        sparseIntArray.put(R.id.cv_current_info, 13);
        sparseIntArray.put(R.id.iv_temperature, 14);
        sparseIntArray.put(R.id.tv_temperature_title, 15);
        sparseIntArray.put(R.id.tv_temperature, 16);
        sparseIntArray.put(R.id.id_tv_humidity_unit, 17);
        sparseIntArray.put(R.id.divider, 18);
        sparseIntArray.put(R.id.iv_humidity, 19);
        sparseIntArray.put(R.id.tv_humidity_title, 20);
        sparseIntArray.put(R.id.tv_humidity, 21);
        sparseIntArray.put(R.id.id_tv_temperature_unit, 22);
        sparseIntArray.put(R.id.tv_history_title, 23);
        sparseIntArray.put(R.id.cv_chart, 24);
        sparseIntArray.put(R.id.temp_chart, 25);
        sparseIntArray.put(R.id.humidity_chart, 26);
        sparseIntArray.put(R.id.tv_note_mark_red, 27);
    }

    public LayoutThsDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 28, Z, f38245p0));
    }

    private boolean d(LayoutHubVersionLowerTipDetailCardBinding layoutHubVersionLowerTipDetailCardBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 1;
        }
        return true;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.W = onClickListener;
        synchronized (this) {
            this.Y |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.Y;
            this.Y = 0L;
        }
        View.OnClickListener onClickListener = this.W;
        if ((j11 & 6) != 0) {
            this.f38237q.setOnClickListener(onClickListener);
            this.f38239s.setOnClickListener(onClickListener);
            this.f38241w.d(onClickListener);
            this.P.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f38241w);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Y != 0) {
                return true;
            }
            return this.f38241w.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Y = 4L;
        }
        this.f38241w.invalidateAll();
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
        this.f38241w.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        e((View.OnClickListener) obj);
        return true;
    }

    private LayoutThsDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CardView) objArr[24], (CardView) objArr[13], (CardView) objArr[9], (CardView) objArr[7], (View) objArr[18], (FirmwareErrorStatusView) objArr[12], (FrameLayout) objArr[4], (FrameLayout) objArr[6], (TempHumidityLineChart) objArr[26], (TextView) objArr[17], (TextView) objArr[22], (ImageView) objArr[1], (ImageView) objArr[19], (ImageView) objArr[2], (ImageView) objArr[14], (LayoutHubVersionLowerTipDetailCardBinding) objArr[5], (LinearLayout) objArr[11], (TempHumidityLineChart) objArr[25], (TextView) objArr[23], (TextView) objArr[21], (TextView) objArr[20], (TextView) objArr[27], (TextView) objArr[10], (TextView) objArr[16], (TextView) objArr[15], (TextView) objArr[3], (TextView) objArr[8]);
        this.Y = -1L;
        this.f38232g.setTag(null);
        this.f38237q.setTag(null);
        this.f38239s.setTag(null);
        setContainedBinding(this.f38241w);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.X = relativeLayout;
        relativeLayout.setTag(null);
        this.P.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
