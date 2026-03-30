package com.tplink.libbaseui.base.view.effects;

import android.view.View;
import android.widget.SeekBar;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.colorbulb.ColorTempWrapView;
import com.tplink.libbaseui.databinding.FragmentColorTemperatureSettingBinding;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import df0.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: ColorTemperatureSettingFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/libbaseui/base/view/effects/ColorTemperatureSettingFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/libbaseui/databinding/FragmentColorTemperatureSettingBinding;", "Lpf0/j;", "le", "yd", "ne", "Cd", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "de", "", "getLayoutId", "onStop", "initView", "Lwz/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "je", "Ad", "min", "max", "Wd", "Ed", "Dd", "ce", "Gd", "Lt00/b;", "fe", "", "Ljava/lang/Runnable;", "i", "Ljava/util/List;", "mPendingViewRunQueue", "Lcom/tplink/libbaseui/base/widget/colorbulb/ColorTempWrapView;", "k", "Lpf0/f;", "Od", "()Lcom/tplink/libbaseui/base/widget/colorbulb/ColorTempWrapView;", "mColorTempWrapView", "Lcom/tplink/libbaseui/base/widget/BrightnessSeekBar;", "o", "Ld", "()Lcom/tplink/libbaseui/base/widget/BrightnessSeekBar;", "mBrightnessSeekBar", "p", "Lt00/b;", "mLightTypeSelectListener", "q", "Lwz/a;", "mSimpleLightStateChangedListener", "r", "I", "mLastBrightness", "Lio/reactivex/disposables/b;", "s", "Lio/reactivex/disposables/b;", "mSampleDisposable", "<init>", "()V", "w", "a", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorTemperatureSettingFragment extends IoTMVVMBaseFragment<FragmentColorTemperatureSettingBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private t00.b mLightTypeSelectListener;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private wz.a mSimpleLightStateChangedListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mLastBrightness;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mSampleDisposable;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f64370v = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<Runnable> mPendingViewRunQueue = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mColorTempWrapView = kotlin.b.b(new yf0.a<ColorTempWrapView>() { // from class: com.tplink.libbaseui.base.view.effects.ColorTemperatureSettingFragment$mColorTempWrapView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ColorTempWrapView invoke() {
            ColorTempWrapView colorTempWrapView = this.this$0.getMBinding().f65304b;
            j.g(colorTempWrapView, "mBinding.colorTemperatureWrapView");
            return colorTempWrapView;
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBrightnessSeekBar = kotlin.b.b(new yf0.a<BrightnessSeekBar>() { // from class: com.tplink.libbaseui.base.view.effects.ColorTemperatureSettingFragment$mBrightnessSeekBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BrightnessSeekBar invoke() {
            BrightnessSeekBar brightnessSeekBar = this.this$0.getMBinding().f65303a;
            j.g(brightnessSeekBar, "mBinding.brightnessSeekBar");
            return brightnessSeekBar;
        }
    });

    /* JADX INFO: compiled from: ColorTemperatureSettingFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorTemperatureSettingFragment.this.Od().setSelectedStatus(false);
        }
    }

    /* JADX INFO: compiled from: ColorTemperatureSettingFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f64374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f64375c;

        public d(int i11, int i12) {
            this.f64374b = i11;
            this.f64375c = i12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorTemperatureSettingFragment.this.Od().setColorTempRange(this.f64374b, this.f64375c);
        }
    }

    /* JADX INFO: compiled from: ColorTemperatureSettingFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightStateBean f64377b;

        public e(LightStateBean lightStateBean) {
            this.f64377b = lightStateBean;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorTemperatureSettingFragment.this.de(this.f64377b);
        }
    }

    /* JADX INFO: compiled from: ColorTemperatureSettingFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t00.b f64379b;

        public f(t00.b bVar) {
            this.f64379b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorTemperatureSettingFragment.this.Od().setOnLightTypeSelectListener(this.f64379b);
        }
    }

    private final void Cd() {
        qb0.a.q("ColorTempSettingF", "executeViewRunQueue");
        if (!this.mPendingViewRunQueue.isEmpty()) {
            Iterator<Runnable> it = this.mPendingViewRunQueue.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        this.mPendingViewRunQueue.clear();
    }

    private final BrightnessSeekBar Ld() {
        return (BrightnessSeekBar) this.mBrightnessSeekBar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ColorTempWrapView Od() {
        return (ColorTempWrapView) this.mColorTempWrapView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(ColorTemperatureSettingFragment this$0, int i11, int i12, int i13) {
        j.h(this$0, "this$0");
        wz.a aVar = this$0.mSimpleLightStateChangedListener;
        if (aVar != null) {
            aVar.N4(i12, i13, this$0.Dd(), i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void de(LightStateBean lightStateBean) {
        if (lightStateBean != null) {
            Od().setColorTemp(lightStateBean.getColorTemp());
            Ld().d(lightStateBean.getBrightness());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void le() {
        this.mLastBrightness = Dd();
        q<Long> qVarO0 = q.c0(500L, 500L, TimeUnit.MILLISECONDS).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.libbaseui.base.view.effects.ColorTemperatureSettingFragment$startSample$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                int iDd = this.this$0.Dd();
                if (this.this$0.mLastBrightness != iDd) {
                    this.this$0.mLastBrightness = iDd;
                    this.this$0.yd();
                }
            }
        };
        this.mSampleDisposable = qVarO0.G(new g() { // from class: com.tplink.libbaseui.base.view.effects.d
            @Override // df0.g
            public final void accept(Object obj) {
                ColorTemperatureSettingFragment.me(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ne() {
        io.reactivex.disposables.b bVar = this.mSampleDisposable;
        boolean z11 = false;
        if (bVar != null && !bVar.isDisposed()) {
            z11 = true;
        }
        if (z11) {
            io.reactivex.disposables.b bVar2 = this.mSampleDisposable;
            if (bVar2 != null) {
                bVar2.dispose();
            }
            this.mSampleDisposable = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yd() {
        wz.a aVar = this.mSimpleLightStateChangedListener;
        if (aVar != null) {
            aVar.N4(0, 0, Dd(), Ed());
        }
    }

    public final void Ad() {
        if (!getMIsViewCreated()) {
            this.mPendingViewRunQueue.add(new b());
        } else {
            qb0.a.q("ColorTempSettingF", "executeOrPostViewRunnable directly");
            Od().setSelectedStatus(false);
        }
    }

    public final int Dd() {
        if (getMIsViewCreated()) {
            return Ld().getProgress();
        }
        return 100;
    }

    public final int Ed() {
        if (getMIsViewCreated()) {
            return Od().getColorTemp();
        }
        return 0;
    }

    public final LightStateBean Gd() {
        return getMIsViewCreated() ? new LightStateBean(0, 0, Od().getColorTemp(), Ld().getProgress()) : new LightStateBean(0, 0, 0, 100);
    }

    public final void Wd(int i11, int i12) {
        if (!getMIsViewCreated()) {
            this.mPendingViewRunQueue.add(new d(i11, i12));
        } else {
            qb0.a.q("ColorTempSettingF", "executeOrPostViewRunnable directly");
            Od().setColorTempRange(i11, i12);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f64370v.clear();
    }

    public final void ce(LightStateBean lightStateBean) {
        if (!getMIsViewCreated()) {
            this.mPendingViewRunQueue.add(new e(lightStateBean));
        } else {
            qb0.a.q("ColorTempSettingF", "executeOrPostViewRunnable directly");
            de(lightStateBean);
        }
    }

    public final void fe(t00.b listener) {
        j.h(listener, "listener");
        this.mLightTypeSelectListener = listener;
        if (!getMIsViewCreated()) {
            this.mPendingViewRunQueue.add(new f(listener));
        } else {
            qb0.a.q("ColorTempSettingF", "executeOrPostViewRunnable directly");
            Od().setOnLightTypeSelectListener(listener);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return rz.g.fragment_color_temperature_setting;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Od().setOnSampleLightStateCallback(new t00.c() { // from class: com.tplink.libbaseui.base.view.effects.c
            @Override // t00.c
            public final void a(int i11, int i12, int i13) {
                ColorTemperatureSettingFragment.Sd(this.f64382a, i11, i12, i13);
            }
        });
        Ld().c(100);
        Ld().setOnSeekbarChangeListener(new c());
        Cd();
    }

    public final void je(wz.a listener) {
        j.h(listener, "listener");
        this.mSimpleLightStateChangedListener = listener;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ne();
    }

    /* JADX INFO: compiled from: ColorTemperatureSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/libbaseui/base/view/effects/ColorTemperatureSettingFragment$c", "Lcom/tplink/libbaseui/base/widget/BrightnessSeekBar$b;", "", "fromUser", "Lpf0/j;", "a", "Landroid/widget/SeekBar;", "seekBar", "onStartTrackingTouch", "onStopTrackingTouch", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements BrightnessSeekBar.b {
        c() {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStartTrackingTouch(SeekBar seekBar) {
            ColorTemperatureSettingFragment.this.le();
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStopTrackingTouch(SeekBar seekBar) {
            ColorTemperatureSettingFragment.this.ne();
            ColorTemperatureSettingFragment.this.yd();
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void a(boolean z11) {
        }
    }
}
