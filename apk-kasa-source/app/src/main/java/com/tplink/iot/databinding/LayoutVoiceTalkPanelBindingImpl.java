package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.libbaseui.base.widget.RippleLayout;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutVoiceTalkPanelBindingImpl extends LayoutVoiceTalkPanelBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38481v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38482w = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38483i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38484k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f38489s;

    public LayoutVoiceTalkPanelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f38481v, f38482w));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38489s |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38489s |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38489s |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38489s |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f38480g;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f38480g;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f38480g;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f38480g;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f38480g;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutVoiceTalkPanelBinding
    public void d(@Nullable f fVar) {
        this.f38480g = fVar;
        synchronized (this) {
            this.f38489s |= 16;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutVoiceTalkPanelBinding
    public void e(@Nullable TalkViewModel talkViewModel) {
        this.f38479f = talkViewModel;
        synchronized (this) {
            this.f38489s |= 32;
        }
        notifyPropertyChanged(BR.talkVM);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        Drawable drawable;
        Drawable drawable2;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        int i13;
        Context context;
        int i14;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f38489s;
            this.f38489s = 0L;
        }
        TalkViewModel talkViewModel = this.f38479f;
        float f12 = 0.0f;
        if ((111 & j11) != 0) {
            long j14 = j11 & 97;
            if (j14 != 0) {
                ObservableBoolean observableBoolean = talkViewModel != null ? talkViewModel.f59395o : null;
                updateRegistration(0, observableBoolean);
                z12 = observableBoolean != null ? observableBoolean.get() : false;
                if (j14 != 0) {
                    j11 |= z12 ? PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                }
                f12 = z12 ? 1.0f : 0.3f;
            } else {
                z12 = false;
            }
            long j15 = j11 & 98;
            if (j15 != 0) {
                ObservableBoolean observableBoolean2 = talkViewModel != null ? talkViewModel.f59393i : null;
                updateRegistration(1, observableBoolean2);
                boolean z13 = observableBoolean2 != null ? observableBoolean2.get() : false;
                if (j15 != 0) {
                    j11 |= z13 ? 256L : 128L;
                }
                drawable2 = AppCompatResources.getDrawable(this.f38475b.getContext(), z13 ? 2131232958 : 2131232959);
            } else {
                drawable2 = null;
            }
            long j16 = j11 & 100;
            if (j16 != 0) {
                ObservableBoolean observableBoolean3 = talkViewModel != null ? talkViewModel.f59398r : null;
                updateRegistration(2, observableBoolean3);
                z11 = observableBoolean3 != null ? observableBoolean3.get() : false;
                if (j16 != 0) {
                    if (z11) {
                        j12 = j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                        j13 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                    } else {
                        j12 = j11 | 512;
                        j13 = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                    }
                    j11 = j12 | j13;
                }
                i13 = 8;
                i11 = z11 ? 8 : 0;
                if (z11) {
                    i13 = 0;
                }
            } else {
                z11 = false;
                i13 = 0;
                i11 = 0;
            }
            long j17 = j11 & 104;
            if (j17 != 0) {
                ObservableBoolean observableBoolean4 = talkViewModel != null ? talkViewModel.f59394k : null;
                updateRegistration(3, observableBoolean4);
                boolean z14 = observableBoolean4 != null ? observableBoolean4.get() : false;
                if (j17 != 0) {
                    j11 |= z14 ? 16384L : 8192L;
                }
                if (z14) {
                    context = this.f38477d.getContext();
                    i14 = 2131232960;
                } else {
                    context = this.f38477d.getContext();
                    i14 = 2131232961;
                }
                drawable = AppCompatResources.getDrawable(context, i14);
                f11 = f12;
                i12 = i13;
            } else {
                i12 = i13;
                f11 = f12;
                drawable = null;
            }
        } else {
            f11 = 0.0f;
            drawable = null;
            drawable2 = null;
            z11 = false;
            z12 = false;
            i11 = 0;
            i12 = 0;
        }
        if ((j11 & 64) != 0) {
            this.f38474a.setOnClickListener(this.f38488r);
            this.f38475b.setOnClickListener(this.f38486p);
            this.f38476c.setOnClickListener(this.f38485o);
            this.f38477d.setOnClickListener(this.f38484k);
            this.f38478e.setOnClickListener(this.f38487q);
        }
        if ((j11 & 100) != 0) {
            this.f38474a.setVisibility(i12);
            b.f0(this.f38475b, z11);
            this.f38476c.setVisibility(i11);
            b.B(this.f38477d, z11);
        }
        if ((98 & j11) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f38475b, drawable2);
        }
        if ((104 & j11) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f38477d, drawable);
        }
        if ((j11 & 97) != 0) {
            this.f38478e.setEnabled(z12);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f38478e.setAlpha(f11);
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38489s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38489s = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else {
            if (204 != i11) {
                return false;
            }
            e((TalkViewModel) obj);
        }
        return true;
    }

    private LayoutVoiceTalkPanelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[1], (ImageView) objArr[5], (RippleLayout) objArr[2], (ImageView) objArr[4], (ImageButton) objArr[3]);
        this.f38489s = -1L;
        this.f38474a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38483i = relativeLayout;
        relativeLayout.setTag(null);
        this.f38475b.setTag(null);
        this.f38476c.setTag(null);
        this.f38477d.setTag(null);
        this.f38478e.setTag(null);
        setRootTag(view);
        this.f38484k = new a(this, 4);
        this.f38485o = new a(this, 2);
        this.f38486p = new a(this, 5);
        this.f38487q = new a(this, 3);
        this.f38488r = new a(this, 1);
        invalidateAll();
    }
}
