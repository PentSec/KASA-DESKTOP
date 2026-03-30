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
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutFullScreenQualityBindingImpl extends LayoutFullScreenQualityBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37178r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37179s = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final View f37180i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37181k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37183p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37184q;

    public LayoutFullScreenQualityBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f37178r, f37179s));
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 16;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 32;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 64;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 8;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 4;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 1;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37184q |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f37176f;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f37176f;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f37176f;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenQualityBinding
    public void d(@Nullable f fVar) {
        this.f37176f = fVar;
        synchronized (this) {
            this.f37184q |= 128;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenQualityBinding
    public void e(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f37175e = videoPlayViewModel;
        synchronized (this) {
            this.f37184q |= 256;
        }
        notifyPropertyChanged(BR.videoPlayViewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutFullScreenQualityBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenQualityBinding
    public void f(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel) {
        this.f37177g = multiLiveVideoViewModel;
        synchronized (this) {
            this.f37184q |= 512;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37184q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37184q = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return o((ObservableBoolean) obj, i12);
            case 1:
                return p((ObservableBoolean) obj, i12);
            case 2:
                return m((ObservableBoolean) obj, i12);
            case 3:
                return l((ObservableBoolean) obj, i12);
            case 4:
                return h((ObservableField) obj, i12);
            case 5:
                return i((ObservableBoolean) obj, i12);
            case 6:
                return j((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else if (216 == i11) {
            e((VideoPlayViewModel) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            f((MultiLiveVideoViewModel) obj);
        }
        return true;
    }

    private LayoutFullScreenQualityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (LinearLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[4]);
        this.f37184q = -1L;
        this.f37171a.setTag(null);
        View view2 = (View) objArr[3];
        this.f37180i = view2;
        view2.setTag(null);
        this.f37172b.setTag(null);
        this.f37173c.setTag(null);
        this.f37174d.setTag(null);
        setRootTag(view);
        this.f37181k = new a(this, 2);
        this.f37182o = new a(this, 3);
        this.f37183p = new a(this, 1);
        invalidateAll();
    }
}
