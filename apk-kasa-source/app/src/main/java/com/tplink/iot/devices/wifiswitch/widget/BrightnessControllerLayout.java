package com.tplink.iot.devices.wifiswitch.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.LayoutBrightnessControllerBinding;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import df0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: BrightnessControllerLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000bB'\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\b¢\u0006\u0004\b8\u00109J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\"\u0010\u0012\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\u0016\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010-¨\u0006:"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout;", "Landroid/widget/FrameLayout;", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView$a;", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat$a;", "Lpf0/j;", "k", "m", "onDetachedFromWindow", "", DefaultStatesBean.KEY_BRIGHTNESS, "c", "a", "b", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "on", "setStatusAndBrightness", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setControllerStateListener", "Lcom/tplink/iot/databinding/LayoutBrightnessControllerBinding;", "Lcom/tplink/iot/databinding/LayoutBrightnessControllerBinding;", "mBinding", "Lcom/tplink/libbaseui/base/widget/colorbulb/SimpleTextSwitcher;", "Lcom/tplink/libbaseui/base/widget/colorbulb/SimpleTextSwitcher;", "mTextSwitcher", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView;", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView;", "mBrightnessController", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "d", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "mSwitch", "Lio/reactivex/disposables/b;", "e", "Lio/reactivex/disposables/b;", "mSampleDisposable", "f", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout$a;", "mStateListener", "g", "Z", "mLastOn", "i", "I", "mLastBrightness", "mFirstIn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BrightnessControllerLayout extends FrameLayout implements BrightnessControllerView.a, TPCheckboxCompat.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutBrightnessControllerBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SimpleTextSwitcher mTextSwitcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final BrightnessControllerView mBrightnessController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPCheckboxCompat mSwitch;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mSampleDisposable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a mStateListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mLastOn;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mLastBrightness;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mFirstIn;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f42036o;

    /* JADX INFO: compiled from: BrightnessControllerLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout$a;", "", "", "isChecked", "Lpf0/j;", "Z", "", DefaultStatesBean.KEY_BRIGHTNESS, "isUp", "i0", "j1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void Z(boolean z11);

        void i0(int i11, boolean z11);

        void j1(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrightnessControllerLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(BrightnessControllerLayout this$0) {
        j.h(this$0, "this$0");
        this$0.mSwitch.setEnabled(true);
    }

    private final void k() {
        this.mLastBrightness = this.mBrightnessController.getMBrightness();
        q<Long> qVarO0 = q.c0(500L, 500L, TimeUnit.MILLISECONDS).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout$startSample$1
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
                    BrightnessControllerLayout.a aVar = this.this$0.mStateListener;
                    if (aVar != null) {
                        aVar.i0(mBrightness, false);
                    }
                }
            }
        };
        this.mSampleDisposable = qVarO0.G(new g() { // from class: com.tplink.iot.devices.wifiswitch.widget.a
            @Override // df0.g
            public final void accept(Object obj) {
                BrightnessControllerLayout.l(lVar, obj);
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

    @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            this.mSwitch.setEnabled(false);
            h0.a(getContext(), 200L);
            a aVar = this.mStateListener;
            if (aVar != null) {
                aVar.Z(z11);
            }
            this.mSwitch.postDelayed(new Runnable() { // from class: com.tplink.iot.devices.wifiswitch.widget.b
                @Override // java.lang.Runnable
                public final void run() {
                    BrightnessControllerLayout.j(this.f42090a);
                }
            }, 800L);
        }
    }

    @Override // com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView.a
    public void a() {
        k();
    }

    @Override // com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView.a
    public void b() {
        m();
        a aVar = this.mStateListener;
        if (aVar != null) {
            aVar.i0(this.mBrightnessController.getMBrightness(), true);
        }
    }

    @Override // com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView.a
    public void c(int i11) {
        this.mTextSwitcher.a(true, i11, false);
        a aVar = this.mStateListener;
        if (aVar != null) {
            aVar.j1(i11);
        }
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

    public final void setStatusAndBrightness(boolean z11, int i11) {
        this.mTextSwitcher.a(z11, i11, (this.mFirstIn || this.mLastOn == z11) ? false : true);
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
    public BrightnessControllerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessControllerLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f42036o = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_brightness_controller, this, true);
        j.g(viewDataBindingInflate, "inflate(\n        LayoutI…troller, this, true\n    )");
        LayoutBrightnessControllerBinding layoutBrightnessControllerBinding = (LayoutBrightnessControllerBinding) viewDataBindingInflate;
        this.mBinding = layoutBrightnessControllerBinding;
        SimpleTextSwitcher simpleTextSwitcher = layoutBrightnessControllerBinding.f36862b;
        j.g(simpleTextSwitcher, "mBinding.brightnessSwitcher");
        this.mTextSwitcher = simpleTextSwitcher;
        BrightnessControllerView brightnessControllerView = layoutBrightnessControllerBinding.f36861a;
        j.g(brightnessControllerView, "mBinding.brightnessController");
        this.mBrightnessController = brightnessControllerView;
        TPCheckboxCompat tPCheckboxCompat = layoutBrightnessControllerBinding.f36863c;
        j.g(tPCheckboxCompat, "mBinding.cbSwitch");
        this.mSwitch = tPCheckboxCompat;
        this.mFirstIn = true;
        brightnessControllerView.setOnBrightnessChangeListener(this);
        tPCheckboxCompat.setOnCheckedChangeListener(this);
    }

    public /* synthetic */ BrightnessControllerLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
