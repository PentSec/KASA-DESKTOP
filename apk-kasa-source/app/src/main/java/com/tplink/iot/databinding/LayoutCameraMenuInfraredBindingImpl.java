package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraMenuInfraredBindingImpl extends LayoutCameraMenuInfraredBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36978k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36979o = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36980g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36981i;

    public LayoutCameraMenuInfraredBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36978k, f36979o));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36981i |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36981i |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36981i |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuInfraredBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36975d = observableBoolean;
        synchronized (this) {
            this.f36981i |= 1;
        }
        notifyPropertyChanged(65);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuInfraredBinding
    public void e(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36977f = observableBoolean;
        synchronized (this) {
            this.f36981i |= 4;
        }
        notifyPropertyChanged(74);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int colorFromResource;
        Drawable drawable;
        Drawable drawable2;
        int colorFromResource2;
        Drawable drawable3;
        int colorFromResource3;
        long j12;
        long j13;
        Context context;
        int i11;
        long j14;
        long j15;
        long j16;
        long j17;
        synchronized (this) {
            j11 = this.f36981i;
            this.f36981i = 0L;
        }
        ObservableBoolean observableBoolean = this.f36975d;
        ObservableBoolean observableBoolean2 = this.f36976e;
        ObservableBoolean observableBoolean3 = this.f36977f;
        long j18 = j11 & 9;
        if (j18 != 0) {
            boolean z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j18 != 0) {
                if (z11) {
                    j16 = j11 | 32;
                    j17 = 8192;
                } else {
                    j16 = j11 | 16;
                    j17 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                }
                j11 = j16 | j17;
            }
            drawable = AppCompatResources.getDrawable(this.f36972a.getContext(), z11 ? 2131235093 : 2131235092);
            colorFromResource = z11 ? ViewDataBinding.getColorFromResource(this.f36972a, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(this.f36972a, R.color.white);
        } else {
            colorFromResource = 0;
            drawable = null;
        }
        long j19 = j11 & 10;
        if (j19 != 0) {
            boolean z12 = observableBoolean2 != null ? observableBoolean2.get() : false;
            if (j19 != 0) {
                if (z12) {
                    j14 = j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                    j15 = PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                } else {
                    j14 = j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                    j15 = 16384;
                }
                j11 = j14 | j15;
            }
            TextView textView = this.f36974c;
            colorFromResource2 = z12 ? ViewDataBinding.getColorFromResource(textView, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView, R.color.white);
            if (z12) {
                context = this.f36974c.getContext();
                i11 = 2131235099;
            } else {
                context = this.f36974c.getContext();
                i11 = 2131235098;
            }
            drawable2 = AppCompatResources.getDrawable(context, i11);
        } else {
            drawable2 = null;
            colorFromResource2 = 0;
        }
        long j21 = j11 & 12;
        if (j21 != 0) {
            boolean z13 = observableBoolean3 != null ? observableBoolean3.get() : false;
            if (j21 != 0) {
                if (z13) {
                    j12 = j11 | 128;
                    j13 = 512;
                } else {
                    j12 = j11 | 64;
                    j13 = 256;
                }
                j11 = j12 | j13;
            }
            drawable3 = AppCompatResources.getDrawable(this.f36973b.getContext(), z13 ? 2131235097 : 2131235096);
            colorFromResource3 = z13 ? ViewDataBinding.getColorFromResource(this.f36973b, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(this.f36973b, R.color.white);
        } else {
            drawable3 = null;
            colorFromResource3 = 0;
        }
        if ((9 & j11) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.f36972a, drawable);
            this.f36972a.setTextColor(colorFromResource);
        }
        if ((j11 & 12) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.f36973b, drawable3);
            this.f36973b.setTextColor(colorFromResource3);
        }
        if ((j11 & 10) != 0) {
            TextViewBindingAdapter.setDrawableStart(this.f36974c, drawable2);
            this.f36974c.setTextColor(colorFromResource2);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuInfraredBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36976e = observableBoolean;
        synchronized (this) {
            this.f36981i |= 2;
        }
        notifyPropertyChanged(92);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36981i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36981i = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (65 == i11) {
            d((ObservableBoolean) obj);
        } else if (92 == i11) {
            f((ObservableBoolean) obj);
        } else {
            if (74 != i11) {
                return false;
            }
            e((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutCameraMenuInfraredBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f36981i = -1L;
        this.f36972a.setTag(null);
        this.f36973b.setTag(null);
        this.f36974c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36980g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
