package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMemoryBottomOperationBindingImpl extends DialogMemoryBottomOperationBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30904r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30905s = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30906i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30907k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30910q;

    public DialogMemoryBottomOperationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30904r, f30905s));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30910q |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30910q |= 16;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30910q |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30910q |= 8;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30910q |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f30902f;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f30902f;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f30902f;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f30902f;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.DialogMemoryBottomOperationBinding
    public void d(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f30903g = memoriesViewModel;
        synchronized (this) {
            this.f30910q |= 32;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogMemoryBottomOperationBinding
    public void e(@Nullable f fVar) {
        this.f30902f = fVar;
        synchronized (this) {
            this.f30910q |= 64;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Drawable drawable;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        synchronized (this) {
            j11 = this.f30910q;
            this.f30910q = 0L;
        }
        MemoriesViewModel memoriesViewModel = this.f30903g;
        if ((191 & j11) != 0) {
            long j12 = j11 & 161;
            if (j12 != 0) {
                ObservableBoolean observableBoolean = memoriesViewModel != null ? memoriesViewModel.f58925i : null;
                updateRegistration(0, observableBoolean);
                boolean z15 = observableBoolean != null ? observableBoolean.get() : false;
                if (j12 != 0) {
                    j11 |= z15 ? PlaybackStateCompat.ACTION_PREPARE_FROM_URI : PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                }
                drawable = AppCompatResources.getDrawable(this.f30900d.getContext(), z15 ? 2131235076 : 2131235079);
            } else {
                drawable = null;
            }
            long j13 = j11 & 162;
            if (j13 != 0) {
                ObservableBoolean observableBoolean2 = memoriesViewModel != null ? memoriesViewModel.f58923f : null;
                updateRegistration(1, observableBoolean2);
                z13 = observableBoolean2 != null ? observableBoolean2.get() : false;
                if (j13 != 0) {
                    j11 |= z13 ? PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : 16384L;
                }
            } else {
                z13 = false;
            }
            long j14 = j11 & 164;
            if (j14 != 0) {
                ObservableBoolean observableBoolean3 = memoriesViewModel != null ? memoriesViewModel.f58921d : null;
                updateRegistration(2, observableBoolean3);
                z14 = observableBoolean3 != null ? observableBoolean3.get() : false;
                if (j14 != 0) {
                    j11 |= z14 ? 8192L : PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                }
            } else {
                z14 = false;
            }
            long j15 = j11 & 168;
            if (j15 != 0) {
                ObservableBoolean observableBoolean4 = memoriesViewModel != null ? memoriesViewModel.f58924g : null;
                updateRegistration(3, observableBoolean4);
                z12 = observableBoolean4 != null ? observableBoolean4.get() : false;
                if (j15 != 0) {
                    j11 |= z12 ? PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                }
            } else {
                z12 = false;
            }
            long j16 = j11 & 176;
            if (j16 != 0) {
                ObservableBoolean observableBoolean5 = memoriesViewModel != null ? memoriesViewModel.f58922e : null;
                updateRegistration(4, observableBoolean5);
                z11 = observableBoolean5 != null ? observableBoolean5.get() : false;
                if (j16 != 0) {
                    j11 |= z11 ? 512L : 256L;
                }
            } else {
                z11 = false;
            }
        } else {
            drawable = null;
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if ((164 & j11) != 0) {
            this.f30898b.setEnabled(z14);
            ViewBindingAdapter.setOnClick(this.f30898b, this.f30906i, z14);
        }
        if ((176 & j11) != 0) {
            this.f30899c.setEnabled(z11);
            ViewBindingAdapter.setOnClick(this.f30899c, this.f30908o, z11);
        }
        if ((j11 & 161) != 0) {
            TextViewBindingAdapter.setDrawableTop(this.f30900d, drawable);
        }
        if ((168 & j11) != 0) {
            this.f30900d.setEnabled(z12);
            ViewBindingAdapter.setOnClick(this.f30900d, this.f30907k, z12);
        }
        if ((j11 & 162) != 0) {
            this.f30901e.setEnabled(z13);
            ViewBindingAdapter.setOnClick(this.f30901e, this.f30909p, z13);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30910q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30910q = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 == i11) {
            d((MemoriesViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            e((f) obj);
        }
        return true;
    }

    private DialogMemoryBottomOperationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (LinearLayout) objArr[0], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.f30910q = -1L;
        this.f30897a.setTag(null);
        this.f30898b.setTag(null);
        this.f30899c.setTag(null);
        this.f30900d.setTag(null);
        this.f30901e.setTag(null);
        setRootTag(view);
        this.f30906i = new a(this, 4);
        this.f30907k = new a(this, 2);
        this.f30908o = new a(this, 3);
        this.f30909p = new a(this, 1);
        invalidateAll();
    }
}
