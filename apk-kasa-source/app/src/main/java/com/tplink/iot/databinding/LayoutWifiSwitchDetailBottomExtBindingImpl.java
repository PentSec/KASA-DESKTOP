package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutWifiSwitchDetailBottomExtBindingImpl extends LayoutWifiSwitchDetailBottomExtBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38495i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38496k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38498g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38496k = sparseIntArray;
        sparseIntArray.put(R.id.multi_features_grid, 1);
        sparseIntArray.put(R.id.thing_next_event_view, 2);
        sparseIntArray.put(R.id.thing_usage_view, 3);
    }

    public LayoutWifiSwitchDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f38495i, f38496k));
    }

    public void d(@Nullable WiFiSwitchDetailViewModel wiFiSwitchDetailViewModel) {
        this.f38494e = wiFiSwitchDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f38493d = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38498g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38498g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38498g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((WiFiSwitchDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutWifiSwitchDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MultiFeaturesGridView) objArr[1], (ThingNextEventView) objArr[2], (ThingUsageView) objArr[3]);
        this.f38498g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38497f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
