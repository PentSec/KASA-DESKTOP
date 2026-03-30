package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import gp.d;
import vv.b;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemModeSettingBindingImpl extends ItemModeSettingBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36425w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36426x = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ImageView f36428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36430s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f36431v;

    public ItemModeSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f36425w, f36426x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            d dVar = this.f36423k;
            Integer num = this.f36422i;
            if (dVar != null) {
                dVar.c(view, ViewDataBinding.safeUnbox(num));
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        d dVar2 = this.f36423k;
        Integer num2 = this.f36422i;
        if (dVar2 != null) {
            dVar2.c(view, ViewDataBinding.safeUnbox(num2));
        }
    }

    public void d(@Nullable d dVar) {
        this.f36423k = dVar;
        synchronized (this) {
            this.f36431v |= 16;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    public void e(@Nullable CameraPreviewInfo cameraPreviewInfo) {
        this.f36420f = cameraPreviewInfo;
        synchronized (this) {
            this.f36431v |= 2;
        }
        notifyPropertyChanged(63);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        int i11;
        boolean z11;
        float f11;
        String str;
        String str2;
        boolean online;
        String imageUrl;
        String name;
        synchronized (this) {
            j11 = this.f36431v;
            this.f36431v = 0L;
        }
        Boolean bool = this.f36424o;
        CameraPreviewInfo cameraPreviewInfo = this.f36420f;
        String str3 = this.f36421g;
        long j12 = j11 & 35;
        int i12 = 0;
        if (j12 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 = zSafeUnbox ? j11 | 128 : j11 | 64;
            }
            if ((j11 & 33) != 0) {
                j11 |= zSafeUnbox ? 8192L : PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
            i11 = ((j11 & 33) == 0 || zSafeUnbox) ? 0 : 4;
        } else {
            zSafeUnbox = false;
            i11 = 0;
        }
        long j13 = j11 & 34;
        if (j13 != 0) {
            if (cameraPreviewInfo != null) {
                online = cameraPreviewInfo.getOnline();
                imageUrl = cameraPreviewInfo.getImageUrl();
                name = cameraPreviewInfo.getName();
            } else {
                imageUrl = null;
                name = null;
                online = false;
            }
            if (j13 != 0) {
                j11 = online ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
            z11 = !online;
            f11 = online ? 1.0f : 0.5f;
            str = imageUrl;
            str2 = name;
        } else {
            z11 = false;
            f11 = 0.0f;
            str = null;
            str2 = null;
            online = false;
        }
        if ((64 & j11) != 0) {
            if (cameraPreviewInfo != null) {
                online = cameraPreviewInfo.getOnline();
            }
            if ((j11 & 34) != 0) {
                j11 = online ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
            z11 = !online;
        }
        boolean z12 = z11;
        long j14 = j11 & 35;
        if (j14 != 0) {
            boolean z13 = zSafeUnbox ? true : z12;
            if (j14 != 0) {
                j11 |= z13 ? 512L : 256L;
            }
            if (z13) {
                i12 = 4;
            }
        }
        int i13 = i12;
        if ((35 & j11) != 0) {
            this.f36415a.setVisibility(i13);
        }
        if ((32 & j11) != 0) {
            this.f36416b.setOnClickListener(this.f36429r);
            this.f36427p.setOnClickListener(this.f36430s);
        }
        if ((j11 & 33) != 0) {
            this.f36416b.setVisibility(i11);
        }
        if ((j11 & 34) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f36417c.setAlpha(f11);
                this.f36418d.setAlpha(f11);
                this.f36419e.setAlpha(f11);
            }
            b.N(this.f36417c, str, true);
            b.f0(this.f36428q, z12);
            TextViewBindingAdapter.setText(this.f36418d, str2);
        }
        if ((j11 & 40) != 0) {
            TextViewBindingAdapter.setText(this.f36419e, str3);
        }
    }

    public void f(@Nullable Boolean bool) {
        this.f36424o = bool;
        synchronized (this) {
            this.f36431v |= 1;
        }
        notifyPropertyChanged(78);
        super.requestRebind();
    }

    public void h(@Nullable String str) {
        this.f36421g = str;
        synchronized (this) {
            this.f36431v |= 8;
        }
        notifyPropertyChanged(BR.location);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36431v != 0;
        }
    }

    public void i(@Nullable Integer num) {
        this.f36422i = num;
        synchronized (this) {
            this.f36431v |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36431v = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (78 == i11) {
            f((Boolean) obj);
        } else if (63 == i11) {
            e((CameraPreviewInfo) obj);
        } else if (161 == i11) {
            i((Integer) obj);
        } else if (129 == i11) {
            h((String) obj);
        } else {
            if (23 != i11) {
                return false;
            }
            d((d) obj);
        }
        return true;
    }

    private ItemModeSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (ImageView) objArr[6], (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[4]);
        this.f36431v = -1L;
        this.f36415a.setTag(null);
        this.f36416b.setTag(null);
        this.f36417c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36427p = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f36428q = imageView;
        imageView.setTag(null);
        this.f36418d.setTag(null);
        this.f36419e.setTag(null);
        setRootTag(view);
        this.f36429r = new a(this, 2);
        this.f36430s = new a(this, 1);
        invalidateAll();
    }
}
