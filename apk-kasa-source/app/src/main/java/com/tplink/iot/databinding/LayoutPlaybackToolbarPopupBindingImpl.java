package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutPlaybackToolbarPopupBindingImpl extends LayoutPlaybackToolbarPopupBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37690o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37691p = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37693g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37694i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f37695k;

    public LayoutPlaybackToolbarPopupBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f37690o, f37691p));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37695k |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37695k |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f37687c;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f37687c;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutPlaybackToolbarPopupBinding
    public void d(@Nullable f fVar) {
        this.f37687c = fVar;
        synchronized (this) {
            this.f37695k |= 8;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutPlaybackToolbarPopupBinding
    public void e(@Nullable PlaybackMainViewModel playbackMainViewModel) {
        this.f37689e = playbackMainViewModel;
        synchronized (this) {
            this.f37695k |= 4;
        }
        notifyPropertyChanged(BR.videoPlayViewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f37695k     // Catch: java.lang.Throwable -> L95
            r2 = 0
            r15.f37695k = r2     // Catch: java.lang.Throwable -> L95
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L95
            com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel r4 = r15.f37689e
            com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel r5 = r15.f37688d
            r6 = 37
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L26
            if (r4 == 0) goto L1b
            androidx.databinding.ObservableBoolean r4 = r4.f59318w
            goto L1c
        L1b:
            r4 = r10
        L1c:
            r15.updateRegistration(r9, r4)
            if (r4 == 0) goto L26
            boolean r4 = r4.get()
            goto L27
        L26:
            r4 = r9
        L27:
            r11 = 50
            long r13 = r0 & r11
            int r8 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r8 == 0) goto L5d
            if (r5 == 0) goto L34
            androidx.databinding.ObservableBoolean r5 = r5.f59343y
            goto L35
        L34:
            r5 = r10
        L35:
            r13 = 1
            r15.updateRegistration(r13, r5)
            if (r5 == 0) goto L3f
            boolean r9 = r5.get()
        L3f:
            if (r8 == 0) goto L49
            if (r9 == 0) goto L46
            r13 = 128(0x80, double:6.3E-322)
            goto L48
        L46:
            r13 = 64
        L48:
            long r0 = r0 | r13
        L49:
            android.widget.ImageView r5 = r15.f37686b
            android.content.Context r5 = r5.getContext()
            if (r9 == 0) goto L55
            r8 = 2131236019(0x7f0814b3, float:1.8088248E38)
            goto L58
        L55:
            r8 = 2131236018(0x7f0814b2, float:1.8088246E38)
        L58:
            android.graphics.drawable.Drawable r5 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r5, r8)
            goto L5e
        L5d:
            r5 = r10
        L5e:
            r8 = 32
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L73
            android.widget.ImageView r8 = r15.f37685a
            android.view.View$OnClickListener r9 = r15.f37693g
            r8.setOnClickListener(r9)
            android.widget.ImageView r8 = r15.f37686b
            android.view.View$OnClickListener r9 = r15.f37694i
            r8.setOnClickListener(r9)
        L73:
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L8a
            android.widget.ImageView r6 = r15.f37685a
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            vv.b.d(r6, r7, r10)
            android.widget.ImageView r6 = r15.f37686b
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            vv.b.d(r6, r4, r10)
        L8a:
            long r0 = r0 & r11
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L94
            android.widget.ImageView r0 = r15.f37686b
            androidx.databinding.adapters.ImageViewBindingAdapter.setImageDrawable(r0, r5)
        L94:
            return
        L95:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L95
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutPlaybackToolbarPopupBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutPlaybackToolbarPopupBinding
    public void f(@Nullable PlaybackVodViewModel playbackVodViewModel) {
        this.f37688d = playbackVodViewModel;
        synchronized (this) {
            this.f37695k |= 16;
        }
        notifyPropertyChanged(BR.vodViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37695k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37695k = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (216 == i11) {
            e((PlaybackMainViewModel) obj);
        } else if (163 == i11) {
            d((f) obj);
        } else {
            if (228 != i11) {
                return false;
            }
            f((PlaybackVodViewModel) obj);
        }
        return true;
    }

    private LayoutPlaybackToolbarPopupBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[1], (ImageView) objArr[2]);
        this.f37695k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37692f = linearLayout;
        linearLayout.setTag(null);
        this.f37685a.setTag(null);
        this.f37686b.setTag(null);
        setRootTag(view);
        this.f37693g = new a(this, 1);
        this.f37694i = new a(this, 2);
        invalidateAll();
    }
}
