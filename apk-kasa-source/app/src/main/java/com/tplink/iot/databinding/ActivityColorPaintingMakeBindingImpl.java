package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingSegmentView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityColorPaintingMakeBindingImpl extends ActivityColorPaintingMakeBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26223r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26224s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f26226q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26224s = sparseIntArray;
        sparseIntArray.put(R.id.color_painting_segment, 7);
        sparseIntArray.put(R.id.brightness_seek_bar, 8);
    }

    public ActivityColorPaintingMakeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f26223r, f26224s));
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26226q |= 2;
        }
        return true;
    }

    private boolean h(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26226q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityColorPaintingMakeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26221k = onClickListener;
        synchronized (this) {
            this.f26226q |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityColorPaintingMakeBinding
    public void e(@Nullable ColorPaintingMakeViewModel colorPaintingMakeViewModel) {
        this.f26222o = colorPaintingMakeViewModel;
        synchronized (this) {
            this.f26226q |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26226q;
            this.f26226q = 0L;
        }
        View.OnClickListener onClickListener = this.f26221k;
        ColorPaintingMakeViewModel colorPaintingMakeViewModel = this.f26222o;
        long j12 = 20 & j11;
        int i11 = 0;
        String value = null;
        if ((27 & j11) != 0) {
            if ((j11 & 25) != 0) {
                ObservableInt paintColorInt = colorPaintingMakeViewModel != null ? colorPaintingMakeViewModel.getPaintColorInt() : null;
                updateRegistration(0, paintColorInt);
                if (paintColorInt != null) {
                    i11 = paintColorInt.get();
                }
            }
            if ((j11 & 26) != 0) {
                LiveData<?> liveDataN = colorPaintingMakeViewModel != null ? colorPaintingMakeViewModel.N() : null;
                updateLiveDataRegistration(1, liveDataN);
                if (liveDataN != null) {
                    value = liveDataN.getValue();
                }
            }
        }
        if (j12 != 0) {
            this.f26214b.setOnClickListener(onClickListener);
            this.f26215c.setOnClickListener(onClickListener);
            this.f26217e.setOnClickListener(onClickListener);
            this.f26218f.setOnClickListener(onClickListener);
        }
        if ((j11 & 26) != 0) {
            b.h(this.f26218f, value);
        }
        if ((j11 & 25) != 0) {
            b.f(this.f26219g, i11);
            this.f26220i.setTextColor(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26226q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26226q = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableInt) obj, i12);
        }
        if (i11 != 1) {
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
            e((ColorPaintingMakeViewModel) obj);
        }
        return true;
    }

    private ActivityColorPaintingMakeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (BrightnessSeekBar) objArr[8], (Button) objArr[6], (Button) objArr[5], (ColorPaintingSegmentView) objArr[7], (CardView) objArr[2], (ItemSettingLayout) objArr[1], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f26226q = -1L;
        this.f26214b.setTag(null);
        this.f26215c.setTag(null);
        this.f26217e.setTag(null);
        this.f26218f.setTag(null);
        this.f26219g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26225p = linearLayout;
        linearLayout.setTag(null);
        this.f26220i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
