package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutTurnOnOffMfaGuideBindingImpl extends LayoutTurnOnOffMfaGuideBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38452r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38453s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38455q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38453s = sparseIntArray;
        sparseIntArray.put(R.id.center_image, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.subtitle_1, 6);
        sparseIntArray.put(R.id.subtitle_2, 7);
    }

    public LayoutTurnOnOffMfaGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f38452r, f38453s));
    }

    @Override // com.tplink.iot.databinding.LayoutTurnOnOffMfaGuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f38449i = onClickListener;
        synchronized (this) {
            this.f38455q |= 4;
        }
        notifyPropertyChanged(57);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutTurnOnOffMfaGuideBinding
    public void e(@Nullable Boolean bool) {
        this.f38451o = bool;
        synchronized (this) {
            this.f38455q |= 2;
        }
        notifyPropertyChanged(83);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int colorFromResource;
        TextView textView;
        int i11;
        synchronized (this) {
            j11 = this.f38455q;
            this.f38455q = 0L;
        }
        View.OnClickListener onClickListener = this.f38450k;
        Boolean bool = this.f38451o;
        View.OnClickListener onClickListener2 = this.f38449i;
        long j12 = j11 & 10;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 32L : 16L;
            }
            if (zSafeUnbox) {
                textView = this.f38442a;
                i11 = R.color.common_iot_main_blue;
            } else {
                textView = this.f38442a;
                i11 = R.color.color_3742FA;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(textView, i11);
        } else {
            colorFromResource = 0;
        }
        long j13 = 12 & j11;
        if ((9 & j11) != 0) {
            this.f38442a.setOnClickListener(onClickListener);
            this.f38445d.setOnClickListener(onClickListener);
        }
        if ((j11 & 10) != 0) {
            this.f38442a.setTextColor(colorFromResource);
        }
        if (j13 != 0) {
            this.f38443b.setOnClickListener(onClickListener2);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutTurnOnOffMfaGuideBinding
    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f38450k = onClickListener;
        synchronized (this) {
            this.f38455q |= 1;
        }
        notifyPropertyChanged(BR.maybeLater);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38455q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38455q = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (140 == i11) {
            f((View.OnClickListener) obj);
        } else if (83 == i11) {
            e((Boolean) obj);
        } else {
            if (57 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutTurnOnOffMfaGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TextView) objArr[2], (ImageView) objArr[4], (ImageView) objArr[1], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[5]);
        this.f38455q = -1L;
        this.f38442a.setTag(null);
        this.f38443b.setTag(null);
        this.f38445d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38454p = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
