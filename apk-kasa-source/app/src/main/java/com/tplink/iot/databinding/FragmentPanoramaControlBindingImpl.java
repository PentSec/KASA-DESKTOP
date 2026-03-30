package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.PanoramaViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.panoramic.PanoramaLayout;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPanoramaControlBindingImpl extends FragmentPanoramaControlBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z = null;

    @NonNull
    private final TextView A;

    @NonNull
    private final TextView B;

    @NonNull
    private final TextView H;

    @Nullable
    private final View.OnClickListener I;

    @Nullable
    private final View.OnClickListener L;

    @Nullable
    private final View.OnClickListener M;

    @Nullable
    private final View.OnClickListener P;

    @Nullable
    private final View.OnClickListener Q;

    @Nullable
    private final View.OnClickListener W;
    private long X;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ScrollView f33691w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f33692x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ImageView f33693y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final TextView f33694z;

    public FragmentPanoramaControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, Y, Z));
    }

    private boolean h(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 16;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 32;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 2;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 64;
        }
        return true;
    }

    private boolean o(ObservableField<Animation> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 8;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                f fVar = this.f33688r;
                if (fVar != null) {
                    fVar.onClick(view);
                }
                break;
            case 2:
                f fVar2 = this.f33688r;
                if (fVar2 != null) {
                    fVar2.onClick(view);
                }
                break;
            case 3:
                f fVar3 = this.f33688r;
                if (fVar3 != null) {
                    fVar3.onClick(view);
                }
                break;
            case 4:
                f fVar4 = this.f33688r;
                if (fVar4 != null) {
                    fVar4.onClick(view);
                }
                break;
            case 5:
                f fVar5 = this.f33688r;
                if (fVar5 != null) {
                    fVar5.onClick(view);
                }
                break;
            case 6:
                f fVar6 = this.f33688r;
                if (fVar6 != null) {
                    fVar6.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.FragmentPanoramaControlBinding
    public void d(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f33690v = videoPlayViewModel;
    }

    @Override // com.tplink.iot.databinding.FragmentPanoramaControlBinding
    public void e(@Nullable f fVar) {
        this.f33688r = fVar;
        synchronized (this) {
            this.X |= 256;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0170  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentPanoramaControlBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.FragmentPanoramaControlBinding
    public void f(@Nullable PanoramaViewModel panoramaViewModel) {
        this.f33689s = panoramaViewModel;
        synchronized (this) {
            this.X |= 512;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.X != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.X = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return i((ObservableBoolean) obj, i12);
            case 1:
                return l((ObservableBoolean) obj, i12);
            case 2:
                return p((ObservableField) obj, i12);
            case 3:
                return o((ObservableField) obj, i12);
            case 4:
                return h((ObservableInt) obj, i12);
            case 5:
                return j((ObservableBoolean) obj, i12);
            case 6:
                return m((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (159 == i11) {
            d((VideoPlayViewModel) obj);
        } else if (163 == i11) {
            e((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((PanoramaViewModel) obj);
        }
        return true;
    }

    private FragmentPanoramaControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (TextView) objArr[1], (CameraLoadingView) objArr[18], (CardView) objArr[7], (CardView) objArr[5], (CardView) objArr[3], (Button) objArr[17], (PanoramaLayout) objArr[10], (ConstraintLayout) objArr[2], (CardView) objArr[14], (TextView) objArr[11], (ImageView) objArr[9], (ImageView) objArr[12]);
        this.X = -1L;
        this.f33676a.setTag(null);
        this.f33677b.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f33691w = scrollView;
        scrollView.setTag(null);
        TextView textView = (TextView) objArr[13];
        this.f33692x = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArr[15];
        this.f33693y = imageView;
        imageView.setTag(null);
        TextView textView2 = (TextView) objArr[16];
        this.f33694z = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[4];
        this.A = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[6];
        this.B = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[8];
        this.H = textView5;
        textView5.setTag(null);
        this.f33678c.setTag(null);
        this.f33679d.setTag(null);
        this.f33680e.setTag(null);
        this.f33681f.setTag(null);
        this.f33682g.setTag(null);
        this.f33683i.setTag(null);
        this.f33684k.setTag(null);
        this.f33685o.setTag(null);
        this.f33686p.setTag(null);
        this.f33687q.setTag(null);
        setRootTag(view);
        this.I = new a(this, 3);
        this.L = new a(this, 4);
        this.M = new a(this, 5);
        this.P = new a(this, 1);
        this.Q = new a(this, 6);
        this.W = new a(this, 2);
        invalidateAll();
    }
}
