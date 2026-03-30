package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel;
import com.tplink.iot.devices.lightstrip.widget.DiscreteSeekBarTextView;
import com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorPaletteView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCustomizedEffectsMakeBindingImpl extends ActivityCustomizedEffectsMakeBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26269v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26270w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f26272s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26270w = sparseIntArray;
        sparseIntArray.put(R.id.rv_predefined_effects, 5);
        sparseIntArray.put(R.id.multi_color_picker, 6);
        sparseIntArray.put(R.id.dtv_colors, 7);
        sparseIntArray.put(R.id.seekBar_colors, 8);
        sparseIntArray.put(R.id.seekBar_anim_speed, 9);
        sparseIntArray.put(R.id.brightness_seek_bar, 10);
    }

    public ActivityCustomizedEffectsMakeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f26269v, f26270w));
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26272s |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCustomizedEffectsMakeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26267p = onClickListener;
        synchronized (this) {
            this.f26272s |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCustomizedEffectsMakeBinding
    public void e(@Nullable CustomizedEffectsMakeViewModel customizedEffectsMakeViewModel) {
        this.f26268q = customizedEffectsMakeViewModel;
        synchronized (this) {
            this.f26272s |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26272s;
            this.f26272s = 0L;
        }
        View.OnClickListener onClickListener = this.f26267p;
        CustomizedEffectsMakeViewModel customizedEffectsMakeViewModel = this.f26268q;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        String value = null;
        if (j13 != 0) {
            LiveData<String> liveDataI = customizedEffectsMakeViewModel != null ? customizedEffectsMakeViewModel.I() : null;
            updateLiveDataRegistration(0, liveDataI);
            if (liveDataI != null) {
                value = liveDataI.getValue();
            }
        }
        if (j12 != 0) {
            this.f26258b.setOnClickListener(onClickListener);
            this.f26259c.setOnClickListener(onClickListener);
            this.f26261e.setOnClickListener(onClickListener);
            this.f26266o.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.h(this.f26261e, value);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26272s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26272s = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((CustomizedEffectsMakeViewModel) obj);
        }
        return true;
    }

    private ActivityCustomizedEffectsMakeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (BrightnessSeekBar) objArr[10], (Button) objArr[4], (Button) objArr[3], (DiscreteSeekBarTextView) objArr[7], (ItemSettingLayout) objArr[1], (MultiColorPaletteView) objArr[6], (RecyclerView) objArr[5], (SeekBar) objArr[9], (SeekBar) objArr[8], (TextView) objArr[2]);
        this.f26272s = -1L;
        this.f26258b.setTag(null);
        this.f26259c.setTag(null);
        this.f26261e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26271r = linearLayout;
        linearLayout.setTag(null);
        this.f26266o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
