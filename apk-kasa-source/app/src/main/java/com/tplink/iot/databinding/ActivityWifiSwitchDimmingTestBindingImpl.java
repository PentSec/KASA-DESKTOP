package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWifiSwitchDimmingTestBindingImpl extends ActivityWifiSwitchDimmingTestBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30661g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30662i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f30664f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30662i = sparseIntArray;
        sparseIntArray.put(R.id.iv_nav_close, 1);
        sparseIntArray.put(R.id.tv_how_to_judge, 2);
        sparseIntArray.put(R.id.pag_wifi_switch, 3);
        sparseIntArray.put(R.id.btn_test, 4);
    }

    public ActivityWifiSwitchDimmingTestBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30661g, f30662i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30664f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30664f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30664f = 1L;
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

    private ActivityWifiSwitchDimmingTestBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (KasaProgressBarButton) objArr[4], (ImageView) objArr[1], (PAGView) objArr[3], (TextView) objArr[2]);
        this.f30664f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30663e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
