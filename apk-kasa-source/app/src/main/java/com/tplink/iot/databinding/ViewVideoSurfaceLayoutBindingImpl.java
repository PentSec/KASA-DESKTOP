package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.widget.BatteryView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewVideoSurfaceLayoutBindingImpl extends ViewVideoSurfaceLayoutBinding {

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38825y4 = null;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38826z4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38827q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @NonNull
    private final FrameLayout f38828r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @NonNull
    private final ImageView f38829s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    @NonNull
    private final ImageView f38830t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    @NonNull
    private final TextView f38831u4;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    @NonNull
    private final TextView f38832v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private long f38833w4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private long f38834x4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38826z4 = sparseIntArray;
        sparseIntArray.put(R.id.live_surface_view, 29);
        sparseIntArray.put(R.id.touch_mask, 30);
        sparseIntArray.put(R.id.network_speed, 31);
    }

    public ViewVideoSurfaceLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 32, f38825y4, f38826z4));
    }

    private boolean Q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean R(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean S(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 512;
        }
        return true;
    }

    private boolean W(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 8192;
        }
        return true;
    }

    private boolean Y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean Z(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 4;
        }
        return true;
    }

    private boolean a0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 16384;
        }
        return true;
    }

    private boolean b0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean c0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 16;
        }
        return true;
    }

    private boolean d0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 8;
        }
        return true;
    }

    private boolean e0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 1;
        }
        return true;
    }

    private boolean f0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean g0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean h0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 128;
        }
        return true;
    }

    private boolean i0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean j0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 256;
        }
        return true;
    }

    private boolean k0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 2;
        }
        return true;
    }

    private boolean l0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 32;
        }
        return true;
    }

    private boolean m0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean n0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean o0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean p0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38833w4 |= 64;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void A(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f38823y2 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 2;
        }
        notifyPropertyChanged(103);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void B(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(5, observableBoolean);
        this.f38797i1 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 32;
        }
        notifyPropertyChanged(112);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void F(int i11) {
        this.f38800m4 = i11;
        synchronized (this) {
            this.f38833w4 |= 8388608;
        }
        notifyPropertyChanged(120);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void G(@Nullable ObservableField<String> observableField) {
        updateRegistration(10, observableField);
        this.f38801n4 = observableField;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(121);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void I(@Nullable Boolean bool) {
        this.f38822y1 = bool;
        synchronized (this) {
            this.f38833w4 |= 67108864;
        }
        notifyPropertyChanged(BR.liveTagVisible);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void K(@Nullable ObservableField<String> observableField) {
        updateRegistration(16, observableField);
        this.f38803o4 = observableField;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.privacyOnHintText);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void L(@Nullable ObservableField<String> observableField) {
        updateRegistration(18, observableField);
        this.f38806p1 = observableField;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        notifyPropertyChanged(BR.recordDuration);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void N(@Nullable ObservableField<String> observableField) {
        updateRegistration(6, observableField);
        this.V1 = observableField;
        synchronized (this) {
            this.f38833w4 |= 64;
        }
        notifyPropertyChanged(BR.speedTagValue);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void O(@Nullable Boolean bool) {
        this.M1 = bool;
        synchronized (this) {
            this.f38833w4 |= 16777216;
        }
        notifyPropertyChanged(BR.speedTagVisible);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void d(int i11) {
        this.f38815v2 = i11;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void e(int i11) {
        this.f38807p2 = i11;
        synchronized (this) {
            this.f38833w4 |= 33554432;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:720:0x09a7 A[PHI: r83
  0x09a7: PHI (r83v14 boolean) = (r83v8 boolean), (r83v7 boolean) binds: [B:713:0x0997, B:711:0x098d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x09f3 A[PHI: r38
  0x09f3: PHI (r38v12 boolean) = (r38v11 boolean), (r38v18 boolean) binds: [B:740:0x09e2, B:742:0x09ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0a55 A[PHI: r82
  0x0a55: PHI (r82v16 boolean) = (r82v15 boolean), (r82v20 boolean) binds: [B:767:0x0a3f, B:771:0x0a50] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 3107
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ViewVideoSurfaceLayoutBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void f(@Nullable ObservableField<String> observableField) {
        updateRegistration(12, observableField);
        this.f38820x2 = observableField;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(10);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void h(@Nullable ObservableField<String> observableField) {
        updateRegistration(11, observableField);
        this.f38809p4 = observableField;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(41);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f38833w4 == 0 && this.f38834x4 == 0) {
                return false;
            }
            return true;
        }
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void i(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(9, observableBoolean);
        this.f38805p0 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 512;
        }
        notifyPropertyChanged(61);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38833w4 = 134217728L;
            this.f38834x4 = 0L;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void j(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(13, observableBoolean);
        this.Y = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 8192;
        }
        notifyPropertyChanged(62);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void l(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(19, observableBoolean);
        this.f38798i2 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        notifyPropertyChanged(67);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void m(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f38790b2 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 4;
        }
        notifyPropertyChanged(69);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void o(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(14, observableBoolean);
        this.f38816v3 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 16384;
        }
        notifyPropertyChanged(73);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return e0((ObservableBoolean) obj, i12);
            case 1:
                return k0((ObservableBoolean) obj, i12);
            case 2:
                return Z((ObservableBoolean) obj, i12);
            case 3:
                return d0((ObservableBoolean) obj, i12);
            case 4:
                return c0((ObservableBoolean) obj, i12);
            case 5:
                return l0((ObservableBoolean) obj, i12);
            case 6:
                return p0((ObservableField) obj, i12);
            case 7:
                return h0((ObservableBoolean) obj, i12);
            case 8:
                return j0((ObservableBoolean) obj, i12);
            case 9:
                return S((ObservableBoolean) obj, i12);
            case 10:
                return m0((ObservableField) obj, i12);
            case 11:
                return R((ObservableField) obj, i12);
            case 12:
                return Q((ObservableField) obj, i12);
            case 13:
                return W((ObservableBoolean) obj, i12);
            case 14:
                return a0((ObservableBoolean) obj, i12);
            case 15:
                return g0((ObservableBoolean) obj, i12);
            case 16:
                return n0((ObservableField) obj, i12);
            case 17:
                return f0((ObservableBoolean) obj, i12);
            case 18:
                return o0((ObservableField) obj, i12);
            case 19:
                return Y((ObservableBoolean) obj, i12);
            case 20:
                return i0((ObservableBoolean) obj, i12);
            case 21:
                return b0((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void p(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(21, observableBoolean);
        this.V2 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        notifyPropertyChanged(76);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void q(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(4, observableBoolean);
        this.f38819x1 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 16;
        }
        notifyPropertyChanged(79);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void s(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.f38808p3 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 8;
        }
        notifyPropertyChanged(84);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (85 == i11) {
            t((ObservableBoolean) obj);
        } else if (103 == i11) {
            A((ObservableBoolean) obj);
        } else if (69 == i11) {
            m((ObservableBoolean) obj);
        } else if (84 == i11) {
            s((ObservableBoolean) obj);
        } else if (79 == i11) {
            q((ObservableBoolean) obj);
        } else if (112 == i11) {
            B((ObservableBoolean) obj);
        } else if (7 == i11) {
            d(((Integer) obj).intValue());
        } else if (120 == i11) {
            F(((Integer) obj).intValue());
        } else if (192 == i11) {
            N((ObservableField) obj);
        } else if (90 == i11) {
            w((ObservableBoolean) obj);
        } else if (97 == i11) {
            y((ObservableBoolean) obj);
        } else if (193 == i11) {
            O((Boolean) obj);
        } else if (61 == i11) {
            i((ObservableBoolean) obj);
        } else if (121 == i11) {
            G((ObservableField) obj);
        } else if (41 == i11) {
            h((ObservableField) obj);
        } else if (10 == i11) {
            f((ObservableField) obj);
        } else if (62 == i11) {
            j((ObservableBoolean) obj);
        } else if (73 == i11) {
            o((ObservableBoolean) obj);
        } else if (89 == i11) {
            v((ObservableBoolean) obj);
        } else if (166 == i11) {
            K((ObservableField) obj);
        } else if (86 == i11) {
            u((ObservableBoolean) obj);
        } else if (170 == i11) {
            L((ObservableField) obj);
        } else if (67 == i11) {
            l((ObservableBoolean) obj);
        } else if (96 == i11) {
            x((ObservableBoolean) obj);
        } else if (8 == i11) {
            e(((Integer) obj).intValue());
        } else if (76 == i11) {
            p((ObservableBoolean) obj);
        } else {
            if (127 != i11) {
                return false;
            }
            I((Boolean) obj);
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void t(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.Q = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 1;
        }
        notifyPropertyChanged(85);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void u(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(17, observableBoolean);
        this.W = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(86);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void v(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(15, observableBoolean);
        this.Z = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(89);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void w(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(7, observableBoolean);
        this.X = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 128;
        }
        notifyPropertyChanged(90);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void x(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(20, observableBoolean);
        this.f38789b1 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        notifyPropertyChanged(96);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewVideoSurfaceLayoutBinding
    public void y(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(8, observableBoolean);
        this.f38814v1 = observableBoolean;
        synchronized (this) {
            this.f38833w4 |= 256;
        }
        notifyPropertyChanged(97);
        super.requestRebind();
    }

    private ViewVideoSurfaceLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 22, (ImageView) objArr[2], (BatteryView) objArr[8], (LinearLayout) objArr[7], (View) objArr[27], (ImageView) objArr[17], (View) objArr[19], (FrameLayout) objArr[29], (LinearLayout) objArr[4], (LinearLayout) objArr[28], (LinearLayout) objArr[9], (LinearLayout) objArr[12], (LottieAnimationView) objArr[18], (View) objArr[22], (TextView) objArr[31], (TextView) objArr[24], (ImageView) objArr[25], (ImageView) objArr[3], (LinearLayout) objArr[5], (ImageView) objArr[20], (TextView) objArr[21], (TextView) objArr[23], (View) objArr[30], (TextView) objArr[11], (TextView) objArr[14], (TextView) objArr[6], (ImageView) objArr[15]);
        this.f38833w4 = -1L;
        this.f38834x4 = -1L;
        this.f38787a.setTag(null);
        this.f38788b.setTag(null);
        this.f38791c.setTag(null);
        this.f38792d.setTag(null);
        this.f38793e.setTag(null);
        this.f38794f.setTag(null);
        this.f38796i.setTag(null);
        this.f38799k.setTag(null);
        this.f38802o.setTag(null);
        this.f38804p.setTag(null);
        this.f38810q.setTag(null);
        this.f38811r.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38827q4 = constraintLayout;
        constraintLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f38828r4 = frameLayout;
        frameLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[10];
        this.f38829s4 = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArr[13];
        this.f38830t4 = imageView2;
        imageView2.setTag(null);
        TextView textView = (TextView) objArr[16];
        this.f38831u4 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[26];
        this.f38832v4 = textView2;
        textView2.setTag(null);
        this.f38813v.setTag(null);
        this.f38817w.setTag(null);
        this.f38818x.setTag(null);
        this.f38821y.setTag(null);
        this.f38824z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.P.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
