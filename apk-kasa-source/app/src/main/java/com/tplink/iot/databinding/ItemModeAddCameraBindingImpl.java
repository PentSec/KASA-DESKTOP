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
public class ItemModeAddCameraBindingImpl extends ItemModeAddCameraBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36409x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36410y = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ImageView f36412s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f36414w;

    public ItemModeAddCameraBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f36409x, f36410y));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        d dVar = this.f36406o;
        Integer num = this.f36405k;
        if (dVar != null) {
            dVar.c(view, ViewDataBinding.safeUnbox(num));
        }
    }

    public void d(@Nullable d dVar) {
        this.f36406o = dVar;
        synchronized (this) {
            this.f36414w |= 32;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    public void e(@Nullable Integer num) {
        this.f36408q = num;
        synchronized (this) {
            this.f36414w |= 2;
        }
        notifyPropertyChanged(51);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        boolean z11;
        boolean z12;
        boolean z13;
        String str;
        String str2;
        boolean online;
        float f11;
        int i11;
        boolean z14;
        boolean z15;
        String imageUrl;
        String name;
        synchronized (this) {
            j11 = this.f36414w;
            this.f36414w = 0L;
        }
        Boolean bool = this.f36407p;
        Integer num = this.f36408q;
        CameraPreviewInfo cameraPreviewInfo = this.f36403g;
        Integer num2 = this.f36405k;
        String str3 = this.f36404i;
        long j12 = j11 & 69;
        if (j12 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
            }
            z11 = !zSafeUnbox;
            if ((j11 & 69) != 0) {
                j11 |= z11 ? 256L : 128L;
            }
        } else {
            zSafeUnbox = false;
            z11 = false;
        }
        long j13 = j11 & 74;
        if (j13 != 0) {
            z12 = !(num != null ? num.equals(0) : false);
            if (j13 != 0) {
                j11 = z12 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
            }
        } else {
            z12 = false;
        }
        long j14 = j11 & 68;
        if (j14 != 0) {
            if (cameraPreviewInfo != null) {
                online = cameraPreviewInfo.getOnline();
                imageUrl = cameraPreviewInfo.getImageUrl();
                name = cameraPreviewInfo.getName();
            } else {
                imageUrl = null;
                name = null;
                online = false;
            }
            if (j14 != 0) {
                j11 = online ? j11 | 16384 : j11 | 8192;
            }
            f11 = online ? 1.0f : 0.5f;
            str2 = imageUrl;
            str = name;
            z13 = !online;
        } else {
            z13 = false;
            str = null;
            str2 = null;
            online = false;
            f11 = 0.0f;
        }
        if ((j11 & 1280) != 0) {
            if (cameraPreviewInfo != null) {
                online = cameraPreviewInfo.getOnline();
            }
            if ((j11 & 68) != 0) {
                j11 = online ? j11 | 16384 : j11 | 8192;
            }
        }
        boolean zEquals = ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == 0 || num == null) ? false : num.equals(num2);
        long j15 = j11 & 69;
        if (j15 != 0) {
            z14 = z11 ? online : false;
            if (!zSafeUnbox) {
                online = false;
            }
            if (j15 != 0) {
                j11 |= online ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
            i11 = online ? 0 : 4;
        } else {
            i11 = 0;
            z14 = false;
        }
        long j16 = j11 & 74;
        if (j16 != 0) {
            z15 = z12 ? zEquals : false;
        } else {
            z15 = false;
        }
        if (j16 != 0) {
            b.f0(this.f36397a, z15);
        }
        if ((j11 & 68) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f36398b.setAlpha(f11);
                this.f36401e.setAlpha(f11);
                this.f36402f.setAlpha(f11);
            }
            b.N(this.f36398b, str2, true);
            b.f0(this.f36412s, z13);
            TextViewBindingAdapter.setText(this.f36401e, str);
        }
        if ((j11 & 69) != 0) {
            this.f36399c.setVisibility(i11);
            b.f0(this.f36400d, z14);
        }
        if ((64 & j11) != 0) {
            this.f36411r.setOnClickListener(this.f36413v);
        }
        if ((j11 & 80) != 0) {
            TextViewBindingAdapter.setText(this.f36402f, str3);
        }
    }

    public void f(@Nullable CameraPreviewInfo cameraPreviewInfo) {
        this.f36403g = cameraPreviewInfo;
        synchronized (this) {
            this.f36414w |= 4;
        }
        notifyPropertyChanged(63);
        super.requestRebind();
    }

    public void h(@Nullable Boolean bool) {
        this.f36407p = bool;
        synchronized (this) {
            this.f36414w |= 1;
        }
        notifyPropertyChanged(102);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36414w != 0;
        }
    }

    public void i(@Nullable String str) {
        this.f36404i = str;
        synchronized (this) {
            this.f36414w |= 16;
        }
        notifyPropertyChanged(BR.location);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36414w = 64L;
        }
        requestRebind();
    }

    public void j(@Nullable Integer num) {
        this.f36405k = num;
        synchronized (this) {
            this.f36414w |= 8;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (102 == i11) {
            h((Boolean) obj);
        } else if (51 == i11) {
            e((Integer) obj);
        } else if (63 == i11) {
            f((CameraPreviewInfo) obj);
        } else if (161 == i11) {
            j((Integer) obj);
        } else if (129 == i11) {
            i((String) obj);
        } else {
            if (23 != i11) {
                return false;
            }
            d((d) obj);
        }
        return true;
    }

    private ItemModeAddCameraBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[1], (ImageView) objArr[2], (ImageView) objArr[6], (ImageView) objArr[7], (TextView) objArr[4], (TextView) objArr[5]);
        this.f36414w = -1L;
        this.f36397a.setTag(null);
        this.f36398b.setTag(null);
        this.f36399c.setTag(null);
        this.f36400d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36411r = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[3];
        this.f36412s = imageView;
        imageView.setTag(null);
        this.f36401e.setTag(null);
        this.f36402f.setTag(null);
        setRootTag(view);
        this.f36413v = new a(this, 1);
        invalidateAll();
    }
}
