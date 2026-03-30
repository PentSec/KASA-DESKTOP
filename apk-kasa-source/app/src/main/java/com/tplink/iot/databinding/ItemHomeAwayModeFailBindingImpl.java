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
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfoWithConnectionError;
import gp.d;
import vv.b;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemHomeAwayModeFailBindingImpl extends ItemHomeAwayModeFailBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36385s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36386v = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36388q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f36389r;

    public ItemHomeAwayModeFailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f36385s, f36386v));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        d dVar = this.f36383k;
        Integer num = this.f36384o;
        if (dVar != null) {
            dVar.c(view, ViewDataBinding.safeUnbox(num));
        }
    }

    public void d(@Nullable d dVar) {
        this.f36383k = dVar;
        synchronized (this) {
            this.f36389r |= 4;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    public void e(@Nullable CameraPreviewInfoWithConnectionError cameraPreviewInfoWithConnectionError) {
        this.f36382i = cameraPreviewInfoWithConnectionError;
        synchronized (this) {
            this.f36389r |= 1;
        }
        notifyPropertyChanged(63);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String imageUrl;
        String location;
        String name;
        boolean z11;
        boolean online;
        boolean connectionError;
        boolean z12;
        int i11;
        boolean z13;
        CameraPreviewInfo info;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f36389r;
            this.f36389r = 0L;
        }
        CameraPreviewInfoWithConnectionError cameraPreviewInfoWithConnectionError = this.f36382i;
        long j14 = j11 & 9;
        if (j14 != 0) {
            if (cameraPreviewInfoWithConnectionError != null) {
                connectionError = cameraPreviewInfoWithConnectionError.getConnectionError();
                info = cameraPreviewInfoWithConnectionError.getInfo();
            } else {
                info = null;
                connectionError = false;
            }
            if (j14 != 0) {
                if (connectionError) {
                    j12 = j11 | 512;
                    j13 = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                } else {
                    j12 = j11 | 256;
                    j13 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                }
                j11 = j12 | j13;
            }
            z11 = !connectionError;
            if ((j11 & 9) != 0) {
                j11 |= z11 ? 128L : 64L;
            }
            if (info != null) {
                online = info.getOnline();
                location = info.getLocation();
                name = info.getName();
                imageUrl = info.getImageUrl();
            } else {
                imageUrl = null;
                location = null;
                name = null;
                online = false;
            }
            z12 = !online;
        } else {
            imageUrl = null;
            location = null;
            name = null;
            z11 = false;
            online = false;
            connectionError = false;
            z12 = false;
        }
        long j15 = j11 & 9;
        if (j15 != 0) {
            boolean z14 = z11 ? online : false;
            boolean z15 = connectionError ? true : z12;
            if (!connectionError) {
                online = false;
            }
            if (j15 != 0) {
                j11 |= z14 ? 32L : 16L;
            }
            i11 = z14 ? 0 : 4;
            z13 = z15;
        } else {
            i11 = 0;
            online = false;
            z13 = false;
        }
        if ((9 & j11) != 0) {
            b.f0(this.f36375a, online);
            b.f0(this.f36376b, z12);
            b.N(this.f36377c, imageUrl, false);
            this.f36378d.setVisibility(i11);
            b.f0(this.f36379e, z13);
            TextViewBindingAdapter.setText(this.f36380f, name);
            TextViewBindingAdapter.setText(this.f36381g, location);
        }
        if ((j11 & 8) != 0) {
            this.f36379e.setOnClickListener(this.f36388q);
        }
    }

    public void f(@Nullable Integer num) {
        this.f36384o = num;
        synchronized (this) {
            this.f36389r |= 2;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36389r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36389r = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (63 == i11) {
            e((CameraPreviewInfoWithConnectionError) obj);
        } else if (161 == i11) {
            f((Integer) obj);
        } else {
            if (23 != i11) {
                return false;
            }
            d((d) obj);
        }
        return true;
    }

    private ItemHomeAwayModeFailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[6], (ImageView) objArr[7], (TextView) objArr[4], (TextView) objArr[5]);
        this.f36389r = -1L;
        this.f36375a.setTag(null);
        this.f36376b.setTag(null);
        this.f36377c.setTag(null);
        this.f36378d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36387p = constraintLayout;
        constraintLayout.setTag(null);
        this.f36379e.setTag(null);
        this.f36380f.setTag(null);
        this.f36381g.setTag(null);
        setRootTag(view);
        this.f36388q = new a(this, 1);
        invalidateAll();
    }
}
