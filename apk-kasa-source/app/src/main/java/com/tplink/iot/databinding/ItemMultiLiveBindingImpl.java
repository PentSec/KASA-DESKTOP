package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import gp.d;
import gp.e;
import io.reactivex.subjects.PublishSubject;
import wr.a;
import wr.b;

/* JADX INFO: loaded from: classes4.dex */
public class ItemMultiLiveBindingImpl extends ItemMultiLiveBinding implements b.a, a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts X = null;

    @Nullable
    private static final SparseIntArray Y = null;

    @NonNull
    private final View A;

    @Nullable
    private final View.OnLongClickListener B;

    @Nullable
    private final View.OnClickListener H;

    @Nullable
    private final View.OnClickListener I;

    @Nullable
    private final View.OnClickListener L;

    @Nullable
    private final View.OnLongClickListener M;

    @Nullable
    private final View.OnClickListener P;

    @Nullable
    private final View.OnClickListener Q;
    private long W;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final View f36450z;

    public ItemMultiLiveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, X, Y));
    }

    private boolean d(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 1;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 16;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 8;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 2;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 32;
        }
        return true;
    }

    private boolean j(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 4;
        }
        return true;
    }

    public void A(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(2, mutableLiveData);
        this.f36449y = mutableLiveData;
        synchronized (this) {
            this.W |= 4;
        }
        notifyPropertyChanged(BR.videoResolution);
        super.requestRebind();
    }

    public void B(@Nullable PublishSubject<String> publishSubject) {
        this.f36446v = publishSubject;
        synchronized (this) {
            this.W |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.viewChangeEventSubject);
        super.requestRebind();
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            d dVar = this.f36443q;
            Integer num = this.f36437f;
            if (dVar != null) {
                dVar.c(view, ViewDataBinding.safeUnbox(num));
                return;
            }
            return;
        }
        if (i11 == 2) {
            d dVar2 = this.f36443q;
            Integer num2 = this.f36437f;
            if (dVar2 != null) {
                dVar2.c(view, ViewDataBinding.safeUnbox(num2));
                return;
            }
            return;
        }
        if (i11 == 3) {
            d dVar3 = this.f36443q;
            Integer num3 = this.f36437f;
            if (dVar3 != null) {
                dVar3.c(view, ViewDataBinding.safeUnbox(num3));
                return;
            }
            return;
        }
        if (i11 == 4) {
            d dVar4 = this.f36443q;
            Integer num4 = this.f36437f;
            if (dVar4 != null) {
                dVar4.c(view, ViewDataBinding.safeUnbox(num4));
                return;
            }
            return;
        }
        if (i11 != 6) {
            return;
        }
        d dVar5 = this.f36443q;
        Integer num5 = this.f36437f;
        if (dVar5 != null) {
            dVar5.c(view, ViewDataBinding.safeUnbox(num5));
        }
    }

    @Override // wr.b.a
    public final boolean c(int i11, View view) {
        if (i11 == 5) {
            e eVar = this.f36444r;
            Integer num = this.f36437f;
            if (eVar != null) {
                return eVar.a(view, ViewDataBinding.safeUnbox(num));
            }
            return false;
        }
        if (i11 != 7) {
            return false;
        }
        e eVar2 = this.f36444r;
        Integer num2 = this.f36437f;
        if (eVar2 != null) {
            return eVar2.a(view, ViewDataBinding.safeUnbox(num2));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0184 A[PHI: r2 r31
  0x0184: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:78:0x015c, B:87:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r31v2 boolean) = (r31v1 boolean), (r31v4 boolean) binds: [B:78:0x015c, B:87:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3, types: [int] */
    /* JADX WARN: Type inference failed for: r25v4 */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ItemMultiLiveBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.W = 16384L;
        }
        requestRebind();
    }

    public void l(@Nullable d dVar) {
        this.f36443q = dVar;
        synchronized (this) {
            this.W |= 64;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    public void m(@Nullable MutableLiveData<Integer> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f36438g = mutableLiveData;
        synchronized (this) {
            this.W |= 1;
        }
        notifyPropertyChanged(31);
        super.requestRebind();
    }

    public void o(@Nullable String str) {
        this.f36436e = str;
        synchronized (this) {
            this.W |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(37);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 3) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return i((MutableLiveData) obj, i12);
    }

    public void p(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(4, observableBoolean);
        this.f36442p = observableBoolean;
        synchronized (this) {
            this.W |= 16;
        }
        notifyPropertyChanged(54);
        super.requestRebind();
    }

    public void q(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.f36441o = observableBoolean;
        synchronized (this) {
            this.W |= 8;
        }
        notifyPropertyChanged(80);
        super.requestRebind();
    }

    public void s(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36439i = observableBoolean;
        synchronized (this) {
            this.W |= 2;
        }
        notifyPropertyChanged(91);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (31 == i11) {
            m((MutableLiveData) obj);
        } else if (91 == i11) {
            s((ObservableBoolean) obj);
        } else if (23 == i11) {
            l((d) obj);
        } else if (217 == i11) {
            A((MutableLiveData) obj);
        } else if (80 == i11) {
            q((ObservableBoolean) obj);
        } else if (130 == i11) {
            t((e) obj);
        } else if (172 == i11) {
            x((PublishSubject) obj);
        } else if (161 == i11) {
            u((Integer) obj);
        } else if (37 == i11) {
            o((String) obj);
        } else if (218 == i11) {
            B((PublishSubject) obj);
        } else if (54 == i11) {
            p((ObservableBoolean) obj);
        } else if (171 == i11) {
            w((PublishSubject) obj);
        } else if (168 == i11) {
            v((MutableLiveData) obj);
        } else {
            if (197 != i11) {
                return false;
            }
            y((PublishSubject) obj);
        }
        return true;
    }

    public void t(@Nullable e eVar) {
        this.f36444r = eVar;
        synchronized (this) {
            this.W |= 128;
        }
        notifyPropertyChanged(BR.longClickListener);
        super.requestRebind();
    }

    public void u(@Nullable Integer num) {
        this.f36437f = num;
        synchronized (this) {
            this.W |= 512;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    public void v(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(5, mutableLiveData);
        this.f36440k = mutableLiveData;
        synchronized (this) {
            this.W |= 32;
        }
        notifyPropertyChanged(BR.rearranging);
        super.requestRebind();
    }

    public void w(@Nullable PublishSubject<Integer> publishSubject) {
        this.f36445s = publishSubject;
        synchronized (this) {
            this.W |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.relayEventSubject);
        super.requestRebind();
    }

    public void x(@Nullable PublishSubject<String> publishSubject) {
        this.f36447w = publishSubject;
        synchronized (this) {
            this.W |= 256;
        }
        notifyPropertyChanged(BR.resolutionEventSubject);
        super.requestRebind();
    }

    public void y(@Nullable PublishSubject<String> publishSubject) {
        this.f36448x = publishSubject;
        synchronized (this) {
            this.W |= 8192;
        }
        notifyPropertyChanged(BR.streamBitrateEventSubject);
        super.requestRebind();
    }

    private ItemMultiLiveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (RelativeLayout) objArr[2], (RelativeLayout) objArr[3], (FrameLayout) objArr[0], (VideoSurfaceViewLayout) objArr[5]);
        this.W = -1L;
        this.f36432a.setTag(null);
        this.f36433b.setTag(null);
        View view2 = (View) objArr[1];
        this.f36450z = view2;
        view2.setTag(null);
        View view3 = (View) objArr[4];
        this.A = view3;
        view3.setTag(null);
        this.f36434c.setTag(null);
        this.f36435d.setTag(null);
        setRootTag(view);
        this.B = new b(this, 5);
        this.H = new a(this, 1);
        this.I = new a(this, 6);
        this.L = new a(this, 2);
        this.M = new b(this, 7);
        this.P = new a(this, 3);
        this.Q = new a(this, 4);
        invalidateAll();
    }
}
