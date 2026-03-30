package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.iot.devices.lightstrip.widget.ColorEffectPlateView;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingRingView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import com.tplink.libbaseui.base.widget.WaveView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutLightStripGuidePageBindingImpl extends LayoutLightStripGuidePageBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37475q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37476r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f37477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f37478p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37476r = sparseIntArray;
        sparseIntArray.put(R.id.rl_top, 1);
        sparseIntArray.put(R.id.rl_wave, 2);
        sparseIntArray.put(R.id.wave_view, 3);
        sparseIntArray.put(R.id.selectable_color_point, 4);
        sparseIntArray.put(R.id.color_painting_ring, 5);
        sparseIntArray.put(R.id.color_effect_plate, 6);
        sparseIntArray.put(R.id.circle_effect_image, 7);
        sparseIntArray.put(R.id.tv_guide_tips, 8);
        sparseIntArray.put(R.id.btn_skip, 9);
    }

    public LayoutLightStripGuidePageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f37475q, f37476r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37478p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37478p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37478p = 1L;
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

    private LayoutLightStripGuidePageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[9], (CircleEffectImageView) objArr[7], (ColorEffectPlateView) objArr[6], (ColorPaintingRingView) objArr[5], (RelativeLayout) objArr[1], (RelativeLayout) objArr[2], (SelectableColorPointView) objArr[4], (TextView) objArr[8], (WaveView) objArr[3]);
        this.f37478p = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f37477o = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
