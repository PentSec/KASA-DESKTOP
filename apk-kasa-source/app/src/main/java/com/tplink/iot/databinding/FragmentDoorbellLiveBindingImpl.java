package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDoorbellLiveBindingImpl extends FragmentDoorbellLiveBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts W = null;

    @Nullable
    private static final SparseIntArray X;

    @NonNull
    private final TextView A;

    @NonNull
    private final ConstraintLayout B;

    @Nullable
    private final View.OnClickListener H;

    @Nullable
    private final View.OnClickListener I;

    @Nullable
    private final View.OnClickListener L;

    @Nullable
    private final View.OnClickListener M;

    @Nullable
    private final View.OnClickListener P;
    private long Q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32699y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32700z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.live_surface_view, 13);
        sparseIntArray.put(R.id.live_network_error, 14);
        sparseIntArray.put(R.id.guideline_1, 15);
        sparseIntArray.put(R.id.guideline_2, 16);
        sparseIntArray.put(R.id.guideline_3, 17);
        sparseIntArray.put(R.id.guideline_4, 18);
    }

    public FragmentDoorbellLiveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, W, X));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 128;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 64;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 256;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 512;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 8;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 32;
        }
        return true;
    }

    private boolean q(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 2;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 4;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 16;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f32697w;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f32697w;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f32697w;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f32697w;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f32697w;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentDoorbellLiveBinding
    public void d(@Nullable f fVar) {
        this.f32697w = fVar;
        synchronized (this) {
            this.Q |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentDoorbellLiveBinding
    public void e(@Nullable DoorbellViewModel doorbellViewModel) {
        this.f32698x = doorbellViewModel;
        synchronized (this) {
            this.Q |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085 A[PHI: r2
  0x0085: PHI (r2v7 long) = (r2v0 long), (r2v15 long) binds: [B:29:0x0060, B:42:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0109  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentDoorbellLiveBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Q = 8192L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return h((ObservableBoolean) obj, i12);
            case 1:
                return q((ObservableField) obj, i12);
            case 2:
                return s((ObservableBoolean) obj, i12);
            case 3:
                return o((ObservableField) obj, i12);
            case 4:
                return t((ObservableBoolean) obj, i12);
            case 5:
                return p((ObservableField) obj, i12);
            case 6:
                return i((ObservableBoolean) obj, i12);
            case 7:
                return f((ObservableBoolean) obj, i12);
            case 8:
                return j((ObservableBoolean) obj, i12);
            case 9:
                return l((ObservableBoolean) obj, i12);
            case 10:
                return m((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DoorbellViewModel) obj);
        }
        return true;
    }

    private FragmentDoorbellLiveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 11, (Guideline) objArr[15], (Guideline) objArr[16], (Guideline) objArr[17], (Guideline) objArr[18], (ImageView) objArr[2], (View) objArr[14], (FrameLayout) objArr[13], (ConstraintLayout) objArr[3], (ImageView) objArr[8], (FrameLayout) objArr[7], (ImageView) objArr[4], (TextView) objArr[5], (ImageView) objArr[10], (ImageView) objArr[12], (ImageView) objArr[11]);
        this.Q = -1L;
        this.f32686e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32699y = constraintLayout;
        constraintLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.f32700z = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.A = textView;
        textView.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[9];
        this.B = constraintLayout2;
        constraintLayout2.setTag(null);
        this.f32689i.setTag(null);
        this.f32690k.setTag(null);
        this.f32691o.setTag(null);
        this.f32692p.setTag(null);
        this.f32693q.setTag(null);
        this.f32694r.setTag(null);
        this.f32695s.setTag(null);
        this.f32696v.setTag(null);
        setRootTag(view);
        this.H = new a(this, 5);
        this.I = new a(this, 1);
        this.L = new a(this, 2);
        this.M = new a(this, 3);
        this.P = new a(this, 4);
        invalidateAll();
    }
}
