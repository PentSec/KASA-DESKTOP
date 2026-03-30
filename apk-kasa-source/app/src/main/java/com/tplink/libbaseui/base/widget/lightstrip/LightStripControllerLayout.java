package com.tplink.libbaseui.base.widget.lightstrip;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripBrightnessController;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout;
import com.tplink.libbaseui.databinding.LayoutLightStripControllerBinding;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import df0.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: LightStripControllerLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB'\b\u0007\u0012\u0006\u0010=\u001a\u00020<\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010@\u001a\u00020\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003J\b\u0010\n\u001a\u00020\u0004H\u0014J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\"\u0010\u0014\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u001e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0014\u0010\u0019\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0014\u0010&\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00107¨\u0006C"}, d2 = {"Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout;", "Landroid/widget/FrameLayout;", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripBrightnessController$a;", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat$a;", "Lpf0/j;", "k", "m", "", "colorTemp", "o", "onDetachedFromWindow", DefaultStatesBean.KEY_BRIGHTNESS, "c", "a", "b", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "on", "setStatusAndBrightness", "", "colors", "n", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setControllerStateListener", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripBrightnessController;", "getBrightnessController", "Lcom/tplink/libbaseui/databinding/LayoutLightStripControllerBinding;", "Lcom/tplink/libbaseui/databinding/LayoutLightStripControllerBinding;", "mBinding", "Lcom/tplink/libbaseui/base/widget/colorbulb/SimpleTextSwitcher;", "Lcom/tplink/libbaseui/base/widget/colorbulb/SimpleTextSwitcher;", "mTextSwitcher", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripBrightnessController;", "mBrightnessController", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "d", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "mSwitch", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "mColorTempTv", "Lio/reactivex/disposables/b;", "f", "Lio/reactivex/disposables/b;", "mSampleDisposable", "g", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout$a;", "mStateListener", "i", "Z", "mLastOn", "I", "mLastBrightness", "mFirstIn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripControllerLayout extends FrameLayout implements LightStripBrightnessController.a, TPCheckboxCompat.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutLightStripControllerBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SimpleTextSwitcher mTextSwitcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LightStripBrightnessController mBrightnessController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPCheckboxCompat mSwitch;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextView mColorTempTv;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mSampleDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a mStateListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mLastOn;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mLastBrightness;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mFirstIn;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f65169p;

    /* JADX INFO: compiled from: LightStripControllerLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripControllerLayout$a;", "", "", "isChecked", "Lpf0/j;", "Z", "", DefaultStatesBean.KEY_BRIGHTNESS, "isUp", "i0", "j1", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void Z(boolean z11);

        void i0(int i11, boolean z11);

        void j1(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripControllerLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(LightStripControllerLayout this$0) {
        j.h(this$0, "this$0");
        this$0.mSwitch.setEnabled(true);
    }

    private final void k() {
        this.mLastBrightness = this.mBrightnessController.getMBrightness();
        q<Long> qVarO0 = q.c0(500L, 500L, TimeUnit.MILLISECONDS).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout$startSample$1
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
                int mBrightness = this.this$0.mBrightnessController.getMBrightness();
                if (this.this$0.mLastBrightness != mBrightness) {
                    this.this$0.mLastBrightness = mBrightness;
                    LightStripControllerLayout.a aVar = this.this$0.mStateListener;
                    if (aVar != null) {
                        aVar.i0(mBrightness, false);
                    }
                }
            }
        };
        this.mSampleDisposable = qVarO0.G(new g() { // from class: com.tplink.libbaseui.base.widget.lightstrip.b
            @Override // df0.g
            public final void accept(Object obj) {
                LightStripControllerLayout.l(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void m() {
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

    @SuppressLint({"SetTextI18n"})
    private final void o(int i11) {
        this.mColorTempTv.setVisibility(i11 != 0 ? 0 : 8);
        TextView textView = this.mColorTempTv;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        sb2.append('K');
        textView.setText(sb2.toString());
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            this.mSwitch.setEnabled(false);
            h0.a(getContext(), 200L);
            a aVar = this.mStateListener;
            if (aVar != null) {
                aVar.Z(z11);
            }
            this.mSwitch.postDelayed(new Runnable() { // from class: com.tplink.libbaseui.base.widget.lightstrip.c
                @Override // java.lang.Runnable
                public final void run() {
                    LightStripControllerLayout.j(this.f65201a);
                }
            }, 800L);
        }
    }

    @Override // com.tplink.libbaseui.base.widget.lightstrip.LightStripBrightnessController.a
    public void a() {
        k();
    }

    @Override // com.tplink.libbaseui.base.widget.lightstrip.LightStripBrightnessController.a
    public void b() {
        m();
        a aVar = this.mStateListener;
        if (aVar != null) {
            aVar.i0(this.mBrightnessController.getMBrightness(), true);
        }
    }

    @Override // com.tplink.libbaseui.base.widget.lightstrip.LightStripBrightnessController.a
    public void c(int i11) {
        this.mTextSwitcher.a(true, i11, false);
        a aVar = this.mStateListener;
        if (aVar != null) {
            aVar.j1(i11);
        }
    }

    /* JADX INFO: renamed from: getBrightnessController, reason: from getter */
    public final LightStripBrightnessController getMBrightnessController() {
        return this.mBrightnessController;
    }

    public final void n(List<Integer> colors) {
        j.h(colors, "colors");
        this.mBrightnessController.m(colors);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m();
    }

    public final void setControllerStateListener(a listener) {
        j.h(listener, "listener");
        this.mStateListener = listener;
    }

    public final void setStatusAndBrightness(boolean z11, int i11, int i12) {
        this.mTextSwitcher.a(z11, i11, (this.mFirstIn || this.mLastOn == z11) ? false : true);
        o(i12);
        this.mSwitch.setChecked(z11);
        if (z11) {
            this.mBrightnessController.setBrightness(i11, !this.mFirstIn);
        } else {
            this.mBrightnessController.c(!this.mFirstIn);
        }
        this.mLastOn = z11;
        if (this.mFirstIn) {
            this.mFirstIn = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripControllerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripControllerLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f65169p = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), rz.g.layout_light_strip_controller, this, true);
        j.g(viewDataBindingInflate, "inflate(\n        LayoutI…troller, this, true\n    )");
        LayoutLightStripControllerBinding layoutLightStripControllerBinding = (LayoutLightStripControllerBinding) viewDataBindingInflate;
        this.mBinding = layoutLightStripControllerBinding;
        SimpleTextSwitcher simpleTextSwitcher = layoutLightStripControllerBinding.f65340a;
        j.g(simpleTextSwitcher, "mBinding.brightnessSwitcher");
        this.mTextSwitcher = simpleTextSwitcher;
        LightStripBrightnessController lightStripBrightnessController = layoutLightStripControllerBinding.f65342c;
        j.g(lightStripBrightnessController, "mBinding.lsBrightnessController");
        this.mBrightnessController = lightStripBrightnessController;
        TPCheckboxCompat tPCheckboxCompat = layoutLightStripControllerBinding.f65341b;
        j.g(tPCheckboxCompat, "mBinding.lightStripSwitch");
        this.mSwitch = tPCheckboxCompat;
        TextView textView = layoutLightStripControllerBinding.f65343d;
        j.g(textView, "mBinding.tvColorTempValue");
        this.mColorTempTv = textView;
        this.mFirstIn = true;
        lightStripBrightnessController.setOnBrightnessChangeListener(this);
        tPCheckboxCompat.setOnCheckedChangeListener(this);
    }

    public /* synthetic */ LightStripControllerLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
