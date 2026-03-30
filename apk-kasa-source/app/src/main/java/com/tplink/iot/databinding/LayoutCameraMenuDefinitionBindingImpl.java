package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraMenuDefinitionBindingImpl extends LayoutCameraMenuDefinitionBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36967o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36968p = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36969g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final View f36970i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f36971k;

    public LayoutCameraMenuDefinitionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f36967o, f36968p));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36971k |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36971k |= 4;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36971k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuDefinitionBinding
    public void e(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36964d = observableBoolean;
        synchronized (this) {
            this.f36971k |= 2;
        }
        notifyPropertyChanged(81);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        boolean z13;
        int colorFromResource;
        boolean z14;
        int colorFromResource2;
        long j12;
        int colorFromResource3;
        synchronized (this) {
            j11 = this.f36971k;
            this.f36971k = 0L;
        }
        ObservableBoolean observableBoolean = this.f36965e;
        ObservableBoolean observableBoolean2 = this.f36964d;
        ObservableBoolean observableBoolean3 = this.f36966f;
        boolean z15 = ((j11 & 9) == 0 || observableBoolean == null) ? false : observableBoolean.get();
        long j13 = j11 & 14;
        if (j13 != 0) {
            z11 = observableBoolean2 != null ? observableBoolean2.get() : false;
            if (j13 != 0) {
                j11 |= z11 ? 512L : 256L;
            }
            z12 = !z11;
            if ((j11 & 14) != 0) {
                j11 |= z12 ? 128L : 64L;
            }
        } else {
            z11 = false;
            z12 = false;
        }
        long j14 = j11 & 12;
        if (j14 != 0) {
            z13 = observableBoolean3 != null ? observableBoolean3.get() : false;
            if (j14 != 0) {
                j11 = z13 ? j11 | 32 : j11 | 16;
            }
            TextView textView = this.f36963c;
            colorFromResource = z13 ? ViewDataBinding.getColorFromResource(textView, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView, R.color.white);
        } else {
            z13 = false;
            colorFromResource = 0;
        }
        if ((j11 & 640) != 0) {
            if (observableBoolean3 != null) {
                z13 = observableBoolean3.get();
            }
            if ((j11 & 12) != 0) {
                j11 = z13 ? j11 | 32 : j11 | 16;
            }
            z14 = !z13;
        } else {
            z14 = false;
        }
        long j15 = j11 & 14;
        if (j15 != 0) {
            boolean z16 = z12 ? z14 : false;
            boolean z17 = z11 ? z14 : false;
            if (j15 != 0) {
                j11 |= z16 ? 8192L : PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
            if ((j11 & 14) != 0) {
                j11 |= z17 ? PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
            TextView textView2 = this.f36962b;
            colorFromResource2 = z16 ? ViewDataBinding.getColorFromResource(textView2, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView2, R.color.white);
            TextView textView3 = this.f36961a;
            colorFromResource3 = z17 ? ViewDataBinding.getColorFromResource(textView3, R.color.camera_live_menu_selected) : ViewDataBinding.getColorFromResource(textView3, R.color.white);
            j12 = 14;
        } else {
            colorFromResource2 = 0;
            j12 = 14;
            colorFromResource3 = 0;
        }
        if ((j12 & j11) != 0) {
            this.f36961a.setTextColor(colorFromResource3);
            this.f36962b.setTextColor(colorFromResource2);
        }
        if ((j11 & 12) != 0) {
            this.f36963c.setTextColor(colorFromResource);
        }
        if ((j11 & 9) != 0) {
            b.f0(this.f36963c, z15);
            b.f0(this.f36970i, z15);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuDefinitionBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36966f = observableBoolean;
        synchronized (this) {
            this.f36971k |= 4;
        }
        notifyPropertyChanged(104);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuDefinitionBinding
    public void h(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36965e = observableBoolean;
        synchronized (this) {
            this.f36971k |= 1;
        }
        notifyPropertyChanged(109);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36971k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36971k = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (109 == i11) {
            h((ObservableBoolean) obj);
        } else if (81 == i11) {
            e((ObservableBoolean) obj);
        } else {
            if (104 != i11) {
                return false;
            }
            f((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutCameraMenuDefinitionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[4]);
        this.f36971k = -1L;
        this.f36961a.setTag(null);
        this.f36962b.setTag(null);
        this.f36963c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36969g = linearLayout;
        linearLayout.setTag(null);
        View view2 = (View) objArr[3];
        this.f36970i = view2;
        view2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
