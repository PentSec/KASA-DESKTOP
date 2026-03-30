package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.libbaseui.base.widget.FullScreenControlShowView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutFullScreenControlBindingImpl extends LayoutFullScreenControlBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37162x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37163y = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final FullScreenControlShowView f37164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37168s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37169v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f37170w;

    public LayoutFullScreenControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f37162x, f37163y));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 8;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 64;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 4;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 1;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 16;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37170w |= 32;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f37158f;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f37158f;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f37158f;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f37158f;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f37158f;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenControlBinding
    public void d(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel) {
        this.f37159g = multiLiveVideoViewModel;
        synchronized (this) {
            this.f37170w |= 512;
        }
        notifyPropertyChanged(BR.multiVM);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenControlBinding
    public void e(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f37160i = videoPlayViewModel;
        synchronized (this) {
            this.f37170w |= 128;
        }
        notifyPropertyChanged(BR.playVM);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutFullScreenControlBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenControlBinding
    public void f(@Nullable f fVar) {
        this.f37158f = fVar;
        synchronized (this) {
            this.f37170w |= 256;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenControlBinding
    public void h(@Nullable TalkViewModel talkViewModel) {
        this.f37161k = talkViewModel;
        synchronized (this) {
            this.f37170w |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.talkVM);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37170w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37170w = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return o((ObservableBoolean) obj, i12);
            case 1:
                return j((ObservableBoolean) obj, i12);
            case 2:
                return m((ObservableBoolean) obj, i12);
            case 3:
                return i((ObservableBoolean) obj, i12);
            case 4:
                return p((ObservableBoolean) obj, i12);
            case 5:
                return q((ObservableBoolean) obj, i12);
            case 6:
                return l((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (159 == i11) {
            e((VideoPlayViewModel) obj);
        } else if (163 == i11) {
            f((f) obj);
        } else if (146 == i11) {
            d((MultiLiveVideoViewModel) obj);
        } else {
            if (204 != i11) {
                return false;
            }
            h((TalkViewModel) obj);
        }
        return true;
    }

    private LayoutFullScreenControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (ImageView) objArr[3], (ImageView) objArr[1], (ImageView) objArr[4], (ImageView) objArr[2], (ImageView) objArr[5]);
        this.f37170w = -1L;
        this.f37153a.setTag(null);
        this.f37154b.setTag(null);
        this.f37155c.setTag(null);
        this.f37156d.setTag(null);
        this.f37157e.setTag(null);
        FullScreenControlShowView fullScreenControlShowView = (FullScreenControlShowView) objArr[0];
        this.f37164o = fullScreenControlShowView;
        fullScreenControlShowView.setTag(null);
        setRootTag(view);
        this.f37165p = new a(this, 4);
        this.f37166q = new a(this, 5);
        this.f37167r = new a(this, 2);
        this.f37168s = new a(this, 1);
        this.f37169v = new a(this, 3);
        invalidateAll();
    }
}
