package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutFullScreenBottomBarBindingImpl extends LayoutFullScreenBottomBarBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H = null;
    private long A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37147s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37148v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37149w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37150x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37151y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f37152z;

    public LayoutFullScreenBottomBarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, B, H));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 16;
        }
        return true;
    }

    private boolean G(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 8192;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 1;
        }
        return true;
    }

    private boolean K(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 32;
        }
        return true;
    }

    private boolean L(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean N(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 2;
        }
        return true;
    }

    private boolean O(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 512;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 128;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 8;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 4;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 256;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 16384;
        }
        return true;
    }

    private boolean v(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean w(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= 64;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37152z |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                f fVar = this.f37141i;
                if (fVar != null) {
                    fVar.onClick(view);
                }
                break;
            case 2:
                f fVar2 = this.f37141i;
                if (fVar2 != null) {
                    fVar2.onClick(view);
                }
                break;
            case 3:
                f fVar3 = this.f37141i;
                if (fVar3 != null) {
                    fVar3.onClick(view);
                }
                break;
            case 4:
                f fVar4 = this.f37141i;
                if (fVar4 != null) {
                    fVar4.onClick(view);
                }
                break;
            case 5:
                f fVar5 = this.f37141i;
                if (fVar5 != null) {
                    fVar5.onClick(view);
                }
                break;
            case 6:
                f fVar6 = this.f37141i;
                if (fVar6 != null) {
                    fVar6.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenBottomBarBinding
    public void d(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel) {
        this.f37142k = multiLiveVideoViewModel;
        synchronized (this) {
            this.f37152z |= 33554432;
        }
        notifyPropertyChanged(BR.multiVM);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenBottomBarBinding
    public void e(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f37143o = videoPlayViewModel;
        synchronized (this) {
            this.f37152z |= 16777216;
        }
        notifyPropertyChanged(BR.playVM);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x086f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutFullScreenBottomBarBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenBottomBarBinding
    public void f(@Nullable f fVar) {
        this.f37141i = fVar;
        synchronized (this) {
            this.f37152z |= 8388608;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutFullScreenBottomBarBinding
    public void h(@Nullable TalkViewModel talkViewModel) {
        this.f37144p = talkViewModel;
        synchronized (this) {
            this.f37152z |= 67108864;
        }
        notifyPropertyChanged(BR.talkVM);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f37152z == 0 && this.A == 0) {
                return false;
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37152z = 134217728L;
            this.A = 0L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return I((ObservableBoolean) obj, i12);
            case 1:
                return N((ObservableBoolean) obj, i12);
            case 2:
                return p((ObservableBoolean) obj, i12);
            case 3:
                return o((ObservableBoolean) obj, i12);
            case 4:
                return F((ObservableBoolean) obj, i12);
            case 5:
                return K((ObservableField) obj, i12);
            case 6:
                return w((ObservableField) obj, i12);
            case 7:
                return m((ObservableBoolean) obj, i12);
            case 8:
                return t((ObservableBoolean) obj, i12);
            case 9:
                return l((ObservableBoolean) obj, i12);
            case 10:
                return s((ObservableBoolean) obj, i12);
            case 11:
                return v((MutableLiveData) obj, i12);
            case 12:
                return y((ObservableBoolean) obj, i12);
            case 13:
                return G((ObservableBoolean) obj, i12);
            case 14:
                return u((ObservableBoolean) obj, i12);
            case 15:
                return i((ObservableBoolean) obj, i12);
            case 16:
                return L((ObservableInt) obj, i12);
            case 17:
                return B((ObservableBoolean) obj, i12);
            case 18:
                return j((ObservableBoolean) obj, i12);
            case 19:
                return O((ObservableBoolean) obj, i12);
            case 20:
                return x((ObservableBoolean) obj, i12);
            case 21:
                return A((ObservableBoolean) obj, i12);
            case 22:
                return q((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            f((f) obj);
        } else if (159 == i11) {
            e((VideoPlayViewModel) obj);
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

    private LayoutFullScreenBottomBarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 23, (TextView) objArr[1], (TextView) objArr[3], (TextView) objArr[2], (ImageView) objArr[5], (ImageView) objArr[6], (ImageView) objArr[7], (ImageView) objArr[4]);
        this.f37152z = -1L;
        this.A = -1L;
        this.f37134a.setTag(null);
        this.f37135b.setTag(null);
        this.f37136c.setTag(null);
        this.f37137d.setTag(null);
        this.f37138e.setTag(null);
        this.f37139f.setTag(null);
        this.f37140g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37145q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f37146r = new a(this, 6);
        this.f37147s = new a(this, 4);
        this.f37148v = new a(this, 5);
        this.f37149w = new a(this, 2);
        this.f37150x = new a(this, 3);
        this.f37151y = new a(this, 1);
        invalidateAll();
    }
}
