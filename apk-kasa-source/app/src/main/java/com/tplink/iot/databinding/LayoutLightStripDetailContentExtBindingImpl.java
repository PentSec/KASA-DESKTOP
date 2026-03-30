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
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutLightStripDetailContentExtBindingImpl extends LayoutLightStripDetailContentExtBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37462r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37463s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f37464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37465q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37463s = sparseIntArray;
        sparseIntArray.put(R.id.normal_lightstrip_detail, 1);
        sparseIntArray.put(R.id.lighting_effect_preset, 2);
        sparseIntArray.put(R.id.tv_light_effect_name, 3);
        sparseIntArray.put(R.id.light_strip_controller, 4);
        sparseIntArray.put(R.id.rhythming_detail, 5);
        sparseIntArray.put(R.id.lottie_animation_view, 6);
        sparseIntArray.put(R.id.tv_note, 7);
        sparseIntArray.put(R.id.music_rhythm_iv_stop, 8);
    }

    public LayoutLightStripDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f37462r, f37463s));
    }

    public void d(@Nullable LightStripDetailViewModel lightStripDetailViewModel) {
        this.f37461o = lightStripDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f37460k = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37465q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37465q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37465q = 4L;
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
            d((LightStripDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutLightStripDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LightStripControllerLayout) objArr[4], (LightingEffectPresetLayout) objArr[2], (LottieAnimationView) objArr[6], (ImageView) objArr[8], (LinearLayout) objArr[1], (RelativeLayout) objArr[5], (TextView) objArr[3], (TextView) objArr[7]);
        this.f37465q = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f37464p = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
