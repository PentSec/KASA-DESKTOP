package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentMultiLiveVideoBindingImpl extends FragmentMultiLiveVideoBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L;

    @Nullable
    private static final SparseIntArray M;

    @NonNull
    private final RelativeLayout A;

    @Nullable
    private final View.OnClickListener B;
    private long H;
    private long I;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f33589x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final View f33590y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final TextView f33591z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(15);
        L = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_multi_live_toolbar_bottom", "layout_full_screen_control", "layout_day_night_mode", "layout_full_screen_quality", "layout_full_screen_bottom_bar", "layout_voice_talk_panel"}, new int[]{7, 8, 9, 10, 11, 12}, new int[]{R.layout.layout_multi_live_toolbar_bottom, R.layout.layout_full_screen_control, R.layout.layout_day_night_mode, R.layout.layout_full_screen_quality, R.layout.layout_full_screen_bottom_bar, R.layout.layout_voice_talk_panel});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.live_surface_list_view, 13);
        sparseIntArray.put(R.id.tips_bar, 14);
    }

    public FragmentMultiLiveVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, L, M));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 16384;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 64;
        }
        return true;
    }

    private boolean G(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean K(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 512;
        }
        return true;
    }

    private boolean L(LayoutMultiLiveToolbarBottomBinding layoutMultiLiveToolbarBottomBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean j(LayoutFullScreenBottomBarBinding layoutFullScreenBottomBarBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean l(LayoutFullScreenControlBinding layoutFullScreenControlBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean m(LayoutDayNightModeBinding layoutDayNightModeBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 256;
        }
        return true;
    }

    private boolean o(LayoutFullScreenQualityBinding layoutFullScreenQualityBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 8192;
        }
        return true;
    }

    private boolean p(LayoutVoiceTalkPanelBinding layoutVoiceTalkPanelBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 128;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 8;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 4;
        }
        return true;
    }

    private boolean v(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 16;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 32;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f33584q;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentMultiLiveVideoBinding
    public void d(@Nullable CloudTerraceControlViewModel cloudTerraceControlViewModel) {
        this.f33588w = cloudTerraceControlViewModel;
    }

    @Override // com.tplink.iot.databinding.FragmentMultiLiveVideoBinding
    public void e(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel) {
        this.f33587v = multiLiveVideoViewModel;
        synchronized (this) {
            this.H |= 8388608;
        }
        notifyPropertyChanged(BR.multiVM);
        super.requestRebind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0444 A[PHI: r2
  0x0444: PHI (r2v15 long) = (r2v14 long), (r2v51 long) binds: [B:305:0x0429, B:314:0x043e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x055a A[PHI: r0 r44
  0x055a: PHI (r0v7 boolean) = (r0v6 boolean), (r0v47 boolean) binds: [B:379:0x0510, B:399:0x0558] A[DONT_GENERATE, DONT_INLINE]
  0x055a: PHI (r44v18 long) = (r44v17 long), (r44v27 long) binds: [B:379:0x0510, B:399:0x0558] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0670 A[PHI: r2
  0x0670: PHI (r2v27 long) = (r2v26 long), (r2v41 long) binds: [B:482:0x0658, B:491:0x066a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0694 A[PHI: r2
  0x0694: PHI (r2v29 long) = (r2v28 long), (r2v39 long) binds: [B:496:0x0677, B:505:0x068e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x074b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011b  */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v54 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r66v0, types: [androidx.databinding.ViewDataBinding, com.tplink.iot.databinding.FragmentMultiLiveVideoBinding, com.tplink.iot.databinding.FragmentMultiLiveVideoBindingImpl] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentMultiLiveVideoBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.FragmentMultiLiveVideoBinding
    public void f(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f33585r = videoPlayViewModel;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        notifyPropertyChanged(BR.playVM);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentMultiLiveVideoBinding
    public void h(@Nullable f fVar) {
        this.f33584q = fVar;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.H == 0 && this.I == 0) {
                return this.f33583p.hasPendingBindings() || this.f33575c.hasPendingBindings() || this.f33576d.hasPendingBindings() || this.f33577e.hasPendingBindings() || this.f33574b.hasPendingBindings() || this.f33578f.hasPendingBindings();
            }
            return true;
        }
    }

    @Override // com.tplink.iot.databinding.FragmentMultiLiveVideoBinding
    public void i(@Nullable TalkViewModel talkViewModel) {
        this.f33586s = talkViewModel;
        synchronized (this) {
            this.H |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        notifyPropertyChanged(BR.talkVM);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H = 33554432L;
            this.I = 0L;
        }
        this.f33583p.invalidateAll();
        this.f33575c.invalidateAll();
        this.f33576d.invalidateAll();
        this.f33577e.invalidateAll();
        this.f33574b.invalidateAll();
        this.f33578f.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return A((ObservableBoolean) obj, i12);
            case 1:
                return y((ObservableBoolean) obj, i12);
            case 2:
                return u((ObservableBoolean) obj, i12);
            case 3:
                return t((ObservableBoolean) obj, i12);
            case 4:
                return w((ObservableBoolean) obj, i12);
            case 5:
                return x((ObservableBoolean) obj, i12);
            case 6:
                return F((ObservableBoolean) obj, i12);
            case 7:
                return q((ObservableBoolean) obj, i12);
            case 8:
                return m((LayoutDayNightModeBinding) obj, i12);
            case 9:
                return K((ObservableField) obj, i12);
            case 10:
                return p((LayoutVoiceTalkPanelBinding) obj, i12);
            case 11:
                return G((ObservableBoolean) obj, i12);
            case 12:
                return l((LayoutFullScreenControlBinding) obj, i12);
            case 13:
                return o((LayoutFullScreenQualityBinding) obj, i12);
            case 14:
                return B((ObservableBoolean) obj, i12);
            case 15:
                return s((ObservableBoolean) obj, i12);
            case 16:
                return L((LayoutMultiLiveToolbarBottomBinding) obj, i12);
            case 17:
                return v((MutableLiveData) obj, i12);
            case 18:
                return I((ObservableBoolean) obj, i12);
            case 19:
                return j((LayoutFullScreenBottomBarBinding) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33583p.setLifecycleOwner(lifecycleOwner);
        this.f33575c.setLifecycleOwner(lifecycleOwner);
        this.f33576d.setLifecycleOwner(lifecycleOwner);
        this.f33577e.setLifecycleOwner(lifecycleOwner);
        this.f33574b.setLifecycleOwner(lifecycleOwner);
        this.f33578f.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (159 == i11) {
            f((VideoPlayViewModel) obj);
        } else if (163 == i11) {
            h((f) obj);
        } else if (204 == i11) {
            i((TalkViewModel) obj);
        } else if (146 == i11) {
            e((MultiLiveVideoViewModel) obj);
        } else {
            if (27 != i11) {
                return false;
            }
            d((CloudTerraceControlViewModel) obj);
        }
        return true;
    }

    private FragmentMultiLiveVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 20, (ImageView) objArr[5], (LayoutFullScreenBottomBarBinding) objArr[11], (LayoutFullScreenControlBinding) objArr[8], (LayoutDayNightModeBinding) objArr[9], (LayoutFullScreenQualityBinding) objArr[10], (LayoutVoiceTalkPanelBinding) objArr[12], (RecyclerView) objArr[13], (TextView) objArr[1], (CloudTerraceControlPanel) objArr[6], (TipsBar) objArr[14], (LayoutMultiLiveToolbarBottomBinding) objArr[7]);
        this.H = -1L;
        this.I = -1L;
        this.f33573a.setTag(null);
        setContainedBinding(this.f33574b);
        setContainedBinding(this.f33575c);
        setContainedBinding(this.f33576d);
        setContainedBinding(this.f33577e);
        setContainedBinding(this.f33578f);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f33589x = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.f33590y = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f33591z = textView;
        textView.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[4];
        this.A = relativeLayout2;
        relativeLayout2.setTag(null);
        this.f33580i.setTag(null);
        this.f33581k.setTag(null);
        setContainedBinding(this.f33583p);
        setRootTag(view);
        this.B = new a(this, 1);
        invalidateAll();
    }
}
