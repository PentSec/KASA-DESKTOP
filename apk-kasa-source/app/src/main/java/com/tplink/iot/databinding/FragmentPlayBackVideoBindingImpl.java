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
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerRelativeLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VodPlayRate;
import com.tplink.kasa_android.R;
import qw.a;
import r00.b;
import r00.c;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPlayBackVideoBindingImpl extends FragmentPlayBackVideoBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33771v2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33772x2;

    @Nullable
    private final View.OnClickListener M1;

    @Nullable
    private final View.OnClickListener V1;

    @NonNull
    private final FrameLayout Y;

    @NonNull
    private final RelativeLayout Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f33773b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33774b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f33775i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private long f33776i2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final ScrollPlayRatePicker f33777p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final TextView f33778p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private long f33779p2;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final ScrollPlayRatePicker f33780v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final TextView f33781x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33782y1;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(28);
        f33771v2 = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_playback_toolbar_bottom", "layout_playback_toolbar_popup", "layout_palyback_full_bottom", "layout_play_back_fullscreen_calendar"}, new int[]{21, 22, 23, 24}, new int[]{R.layout.layout_playback_toolbar_bottom, R.layout.layout_playback_toolbar_popup, R.layout.layout_palyback_full_bottom, R.layout.layout_play_back_fullscreen_calendar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33772x2 = sparseIntArray;
        sparseIntArray.put(R.id.live_surface_view, 25);
        sparseIntArray.put(R.id.no_record_icon, 26);
        sparseIntArray.put(R.id.live_network_error, 27);
    }

    public FragmentPlayBackVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 28, f33771v2, f33772x2));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 512;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean G(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 2;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 256;
        }
        return true;
    }

    private boolean K(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 64;
        }
        return true;
    }

    private boolean L(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean N(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean O(ObservableField<VodPlayRate> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean Q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 16;
        }
        return true;
    }

    private boolean R(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean S(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 1;
        }
        return true;
    }

    private boolean W(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean Y(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean Z(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean p(LayoutPalybackFullBottomBinding layoutPalybackFullBottomBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 8;
        }
        return true;
    }

    private boolean q(LayoutPlayBackFullscreenCalendarBinding layoutPlayBackFullscreenCalendarBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 16384;
        }
        return true;
    }

    private boolean s(LayoutPlaybackToolbarBottomBinding layoutPlaybackToolbarBottomBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 128;
        }
        return true;
    }

    private boolean t(LayoutPlaybackToolbarPopupBinding layoutPlaybackToolbarPopupBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 4;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 32;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 8388608;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33776i2 |= 8192;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.B;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.B;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.B;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.B;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void d(@Nullable a.InterfaceC0693a interfaceC0693a) {
        this.M = interfaceC0693a;
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void e(@Nullable b bVar) {
        this.Q = bVar;
        synchronized (this) {
            this.f33776i2 |= 67108864;
        }
        notifyPropertyChanged(BR.monthDateClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0920 A[PHI: r2
  0x0920: PHI (r2v9 long) = (r2v8 long), (r2v20 long) binds: [B:537:0x0902, B:546:0x091a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0947 A[PHI: r2
  0x0947: PHI (r2v11 long) = (r2v10 long), (r2v18 long) binds: [B:551:0x0927, B:560:0x0941] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x09d0  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x09dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:617:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0a23  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0a99  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0ad8  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0b34  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0b45  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0b6a  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x0b9c  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0bcf  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0c09  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x0c1f  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x0c30  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0c41  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0c5f  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0c7b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 3226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentPlayBackVideoBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void f(@Nullable c cVar) {
        this.X = cVar;
        synchronized (this) {
            this.f33776i2 |= 16777216;
        }
        notifyPropertyChanged(BR.monthSelectedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void h(@Nullable ScrollPlayRatePicker.a aVar) {
        this.P = aVar;
        synchronized (this) {
            this.f33776i2 |= 1073741824;
        }
        notifyPropertyChanged(BR.onItemClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f33776i2 == 0 && this.f33779p2 == 0) {
                return this.f33768x.hasPendingBindings() || this.f33770z.hasPendingBindings() || this.f33766v.hasPendingBindings() || this.f33767w.hasPendingBindings();
            }
            return true;
        }
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void i(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.L = playBackControlViewModel;
        synchronized (this) {
            this.f33776i2 |= 2147483648L;
        }
        notifyPropertyChanged(BR.playbackViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33776i2 = 8589934592L;
            this.f33779p2 = 0L;
        }
        this.f33768x.invalidateAll();
        this.f33770z.invalidateAll();
        this.f33766v.invalidateAll();
        this.f33767w.invalidateAll();
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void j(@Nullable f fVar) {
        this.B = fVar;
        synchronized (this) {
            this.f33776i2 |= 33554432;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void l(@Nullable TimeAxisLayout.b bVar) {
        this.W = bVar;
        synchronized (this) {
            this.f33776i2 |= 268435456;
        }
        notifyPropertyChanged(BR.timeChangedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void m(@Nullable PlaybackMainViewModel playbackMainViewModel) {
        this.H = playbackMainViewModel;
        synchronized (this) {
            this.f33776i2 |= 536870912;
        }
        notifyPropertyChanged(BR.videoPlayViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackVideoBinding
    public void o(@Nullable PlaybackVodViewModel playbackVodViewModel) {
        this.I = playbackVodViewModel;
        synchronized (this) {
            this.f33776i2 |= 134217728;
        }
        notifyPropertyChanged(BR.vodViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return S((ObservableField) obj, i12);
            case 1:
                return G((ObservableBoolean) obj, i12);
            case 2:
                return v((ObservableBoolean) obj, i12);
            case 3:
                return p((LayoutPalybackFullBottomBinding) obj, i12);
            case 4:
                return Q((ObservableField) obj, i12);
            case 5:
                return w((ObservableBoolean) obj, i12);
            case 6:
                return K((ObservableField) obj, i12);
            case 7:
                return s((LayoutPlaybackToolbarBottomBinding) obj, i12);
            case 8:
                return I((ObservableBoolean) obj, i12);
            case 9:
                return A((ObservableBoolean) obj, i12);
            case 10:
                return W((ObservableBoolean) obj, i12);
            case 11:
                return R((ObservableField) obj, i12);
            case 12:
                return B((ObservableBoolean) obj, i12);
            case 13:
                return y((ObservableBoolean) obj, i12);
            case 14:
                return q((LayoutPlayBackFullscreenCalendarBinding) obj, i12);
            case 15:
                return F((ObservableBoolean) obj, i12);
            case 16:
                return Y((ObservableField) obj, i12);
            case 17:
                return O((ObservableField) obj, i12);
            case 18:
                return N((ObservableBoolean) obj, i12);
            case 19:
                return Z((ObservableBoolean) obj, i12);
            case 20:
                return u((ObservableBoolean) obj, i12);
            case 21:
                return t((LayoutPlaybackToolbarPopupBinding) obj, i12);
            case 22:
                return L((ObservableBoolean) obj, i12);
            case 23:
                return x((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33768x.setLifecycleOwner(lifecycleOwner);
        this.f33770z.setLifecycleOwner(lifecycleOwner);
        this.f33766v.setLifecycleOwner(lifecycleOwner);
        this.f33767w.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (144 == i11) {
            f((c) obj);
        } else if (163 == i11) {
            j((f) obj);
        } else if (143 == i11) {
            e((b) obj);
        } else if (228 == i11) {
            o((PlaybackVodViewModel) obj);
        } else if (208 == i11) {
            l((TimeAxisLayout.b) obj);
        } else if (216 == i11) {
            m((PlaybackMainViewModel) obj);
        } else if (152 == i11) {
            h((ScrollPlayRatePicker.a) obj);
        } else if (160 == i11) {
            i((PlayBackControlViewModel) obj);
        } else {
            if (43 != i11) {
                return false;
            }
            d((a.InterfaceC0693a) obj);
        }
        return true;
    }

    private FragmentPlayBackVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 24, (ImageView) objArr[18], (RelativeLayout) objArr[6], (View) objArr[27], (FrameLayout) objArr[25], (ImageView) objArr[26], (ConstraintLayout) objArr[8], (TextView) objArr[3], (TextView) objArr[14], (ImageView) objArr[13], (FrameLayout) objArr[12], (ImageView) objArr[9], (TextView) objArr[10], (TextView) objArr[4], (ImageView) objArr[5], (LayoutPalybackFullBottomBinding) objArr[23], (LayoutPlayBackFullscreenCalendarBinding) objArr[24], (LayoutPlaybackToolbarBottomBinding) objArr[21], (RelativeLayout) objArr[2], (LayoutPlaybackToolbarPopupBinding) objArr[22], (TouchListenerRelativeLayout) objArr[1]);
        this.f33776i2 = -1L;
        this.f33779p2 = -1L;
        this.f33752a.setTag(null);
        this.f33753b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.Y = frameLayout;
        frameLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[11];
        this.Z = relativeLayout;
        relativeLayout.setTag(null);
        ScrollPlayRatePicker scrollPlayRatePicker = (ScrollPlayRatePicker) objArr[15];
        this.f33777p0 = scrollPlayRatePicker;
        scrollPlayRatePicker.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[16];
        this.f33773b1 = relativeLayout2;
        relativeLayout2.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[17];
        this.f33775i1 = relativeLayout3;
        relativeLayout3.setTag(null);
        TextView textView = (TextView) objArr[19];
        this.f33778p1 = textView;
        textView.setTag(null);
        ScrollPlayRatePicker scrollPlayRatePicker2 = (ScrollPlayRatePicker) objArr[20];
        this.f33780v1 = scrollPlayRatePicker2;
        scrollPlayRatePicker2.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.f33781x1 = textView2;
        textView2.setTag(null);
        this.f33757f.setTag(null);
        this.f33758g.setTag(null);
        this.f33759i.setTag(null);
        this.f33760k.setTag(null);
        this.f33761o.setTag(null);
        this.f33762p.setTag(null);
        this.f33763q.setTag(null);
        this.f33764r.setTag(null);
        this.f33765s.setTag(null);
        setContainedBinding(this.f33766v);
        setContainedBinding(this.f33767w);
        setContainedBinding(this.f33768x);
        this.f33769y.setTag(null);
        setContainedBinding(this.f33770z);
        this.A.setTag(null);
        setRootTag(view);
        this.f33782y1 = new wr.a(this, 3);
        this.M1 = new wr.a(this, 4);
        this.V1 = new wr.a(this, 1);
        this.f33774b2 = new wr.a(this, 2);
        invalidateAll();
    }
}
