package com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.work.WorkRequest;
import cc.g;
import cc.h;
import cc.i;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight.view.WhiteLightView;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.KCNightVisionActivity;
import com.tplink.hellotp.ui.TimeDonutProgress;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.SpotlightTime;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import qb.a;
import u7.p;

/* JADX INFO: compiled from: WhiteLightView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001NB\u001d\b\u0007\u0012\u0006\u0010H\u001a\u00020G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I¢\u0006\u0004\bK\u0010LJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0014J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0004J\u0018\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0017J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\b\u0010!\u001a\u00020\u0004H\u0016J\u0010\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"J\n\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010(\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010%H\u0014R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u0018R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u0018R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006O"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/outdoor/whitelight/view/WhiteLightView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpConstraintLayout;", "Lcc/h;", "Lcc/g;", "Lpf0/j;", "F0", "I0", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "r0", "show", "n0", "Lcom/tplinkra/iot/devices/camera/SpotlightTime;", "time", "", "i0", ExifInterface.LONGITUDE_WEST, PreviewAudio.AUDIO_ENABLE, "s0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "onFinishInflate", "onDetachedFromWindow", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Z", "Y", "", "forceTimeLeft", "p7", "Tf", "setForceLampStateSucceed", "setForceLampStateFailed", "getLampStateFailed", "Yd", "Landroidx/fragment/app/FragmentActivity;", "activity", "setActivity", "Landroid/os/Parcelable;", "onSaveInstanceState", DefaultStatesBean.KEY_STATE, "onRestoreInstanceState", "Landroid/widget/ImageButton;", "d", "Landroid/widget/ImageButton;", "whiteLightImageButton", "Lcom/tplink/hellotp/ui/TimeDonutProgress;", "e", "Lcom/tplink/hellotp/ui/TimeDonutProgress;", "progressTime", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "f", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "loadingProgressView", "g", "i", "needToShowToast", "k", "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Landroidx/fragment/app/FragmentActivity;", "p", "J", "forceTime", "Landroid/view/View$OnClickListener;", "q", "Landroid/view/View$OnClickListener;", "clickLampStateListener", "Ljava/lang/Runnable;", "r", "Ljava/lang/Runnable;", "refreshLampStateRunnable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "v", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WhiteLightView extends AbstractMvpConstraintLayout<h, g> implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageButton whiteLightImageButton;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TimeDonutProgress progressTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private CircularProgressView loadingProgressView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean enable;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean needToShowToast;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private FragmentActivity activity;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long forceTime;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener clickLampStateListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Runnable refreshLampStateRunnable;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f13211s;

    /* JADX INFO: compiled from: WhiteLightView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13212a;

        static {
            int[] iArr = new int[SpotlightTime.values().length];
            try {
                iArr[SpotlightTime.FIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpotlightTime.TEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpotlightTime.FIF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SpotlightTime.SIXTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13212a = iArr;
        }
    }

    /* JADX INFO: compiled from: WhiteLightView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/outdoor/whitelight/view/WhiteLightView$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            WhiteLightView.this.enable = !r2.enable;
            TimeDonutProgress timeDonutProgress = WhiteLightView.this.progressTime;
            if (timeDonutProgress == null) {
                j.y("progressTime");
                timeDonutProgress = null;
            }
            timeDonutProgress.setVisibility(4);
            WhiteLightView whiteLightView = WhiteLightView.this;
            whiteLightView.r0(whiteLightView.enable);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WhiteLightView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(WhiteLightView this$0, boolean z11, View view) {
        j.h(this$0, "this$0");
        this$0.n0(true);
        ((g) this$0.f22605a).c5(this$0.deviceContext, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(WhiteLightView this$0, View view) {
        j.h(this$0, "this$0");
        KCNightVisionActivity.Gh(this$0.activity, this$0.deviceContext, null);
    }

    private final void F0() {
        I0();
        postDelayed(this.refreshLampStateRunnable, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(WhiteLightView this$0) {
        j.h(this$0, "this$0");
        this$0.getPresenter().b4(this$0.deviceContext);
    }

    private final void I0() {
        removeCallbacks(this.refreshLampStateRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(WhiteLightView this$0, Context context, View view) {
        j.h(this$0, "this$0");
        j.h(context, "$context");
        TimeDonutProgress timeDonutProgress = this$0.progressTime;
        if (timeDonutProgress == null) {
            j.y("progressTime");
            timeDonutProgress = null;
        }
        boolean z11 = false;
        if (timeDonutProgress.getVisibility() == 0) {
            this$0.n0(true);
            ((g) this$0.f22605a).i2(this$0.deviceContext);
            return;
        }
        i iVarA = i.INSTANCE.a(context);
        if (iVarA != null) {
            DeviceContext deviceContext = this$0.deviceContext;
            if (iVarA.d(deviceContext != null ? deviceContext.getDeviceId() : null)) {
                z11 = true;
            }
        }
        if (z11) {
            this$0.s0(!this$0.enable);
        } else {
            this$0.n0(true);
            ((g) this$0.f22605a).c5(this$0.deviceContext, !this$0.enable);
        }
    }

    private final boolean W() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.deviceContext, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(WhiteLightView this$0) {
        j.h(this$0, "this$0");
        this$0.getPresenter().b4(this$0.deviceContext);
    }

    private final long i0(SpotlightTime time) {
        int i11 = b.f13212a[time.ordinal()];
        if (i11 == 1) {
            return 5L;
        }
        if (i11 != 2) {
            return i11 != 3 ? 30L : 15L;
        }
        return 10L;
    }

    private final void n0(boolean z11) {
        ImageButton imageButton = this.whiteLightImageButton;
        CircularProgressView circularProgressView = null;
        if (imageButton == null) {
            j.y("whiteLightImageButton");
            imageButton = null;
        }
        imageButton.setEnabled(!z11);
        if (z11) {
            CircularProgressView circularProgressView2 = this.loadingProgressView;
            if (circularProgressView2 == null) {
                j.y("loadingProgressView");
            } else {
                circularProgressView = circularProgressView2;
            }
            circularProgressView.setVisibility(0);
            return;
        }
        CircularProgressView circularProgressView3 = this.loadingProgressView;
        if (circularProgressView3 == null) {
            j.y("loadingProgressView");
        } else {
            circularProgressView = circularProgressView3;
        }
        circularProgressView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(boolean z11) {
        Resources resources;
        int i11;
        ImageButton imageButton = null;
        if (W()) {
            ImageButton imageButton2 = this.whiteLightImageButton;
            if (imageButton2 == null) {
                j.y("whiteLightImageButton");
                imageButton2 = null;
            }
            imageButton2.setEnabled(false);
            ImageButton imageButton3 = this.whiteLightImageButton;
            if (imageButton3 == null) {
                j.y("whiteLightImageButton");
                imageButton3 = null;
            }
            imageButton3.setAlpha(0.4f);
        } else {
            ImageButton imageButton4 = this.whiteLightImageButton;
            if (imageButton4 == null) {
                j.y("whiteLightImageButton");
                imageButton4 = null;
            }
            imageButton4.setEnabled(true);
            ImageButton imageButton5 = this.whiteLightImageButton;
            if (imageButton5 == null) {
                j.y("whiteLightImageButton");
                imageButton5 = null;
            }
            imageButton5.setAlpha(1.0f);
        }
        ImageButton imageButton6 = this.whiteLightImageButton;
        if (imageButton6 == null) {
            j.y("whiteLightImageButton");
        } else {
            imageButton = imageButton6;
        }
        if (z11) {
            resources = getResources();
            i11 = u7.h.ic_white_light_on;
        } else {
            resources = getResources();
            i11 = u7.h.ic_white_light_off;
        }
        imageButton.setImageDrawable(resources.getDrawable(i11));
    }

    private final void s0(final boolean z11) {
        ThreeChoiceItemDialogFragment threeChoiceItemDialogFragment = new ThreeChoiceItemDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getContext().getString(p.kc420ws_switch_lamp_alert_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", z11 ? getContext().getString(p.kc420ws_switch_on_lamp_alert_msg, Long.valueOf(this.forceTime)) : getContext().getString(p.kc420ws_switch_off_lamp_alert_msg, Long.valueOf(this.forceTime)));
        threeChoiceItemDialogFragment.setArguments(bundle);
        threeChoiceItemDialogFragment.setCancelable(false);
        threeChoiceItemDialogFragment.Pc(getContext().getString(z11 ? p.button_turn_on_min : p.button_turn_off_min, Long.valueOf(this.forceTime)));
        threeChoiceItemDialogFragment.Rc(new View.OnClickListener() { // from class: cc.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhiteLightView.D0(this.f1899a, z11, view);
            }
        });
        threeChoiceItemDialogFragment.Jc(getContext().getString(p.qig_go_to_settings));
        threeChoiceItemDialogFragment.Lc(new View.OnClickListener() { // from class: cc.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhiteLightView.E0(this.f1901a, view);
            }
        });
        FragmentActivity fragmentActivity = this.activity;
        if (fragmentActivity != null) {
            threeChoiceItemDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "SWITCH_ALERT_DIALOG");
            i iVarA = i.INSTANCE.a(getContext());
            if (iVarA != null) {
                DeviceContext deviceContext = this.deviceContext;
                iVarA.e(deviceContext != null ? deviceContext.getDeviceId() : null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setForceLampStateSucceed$lambda$0(WhiteLightView this$0) {
        j.h(this$0, "this$0");
        this$0.getPresenter().b4(this$0.deviceContext);
    }

    @Override // cc.h
    public void Tf(SpotlightTime time) {
        j.h(time, "time");
        this.forceTime = i0(time);
        TimeDonutProgress timeDonutProgress = this.progressTime;
        if (timeDonutProgress == null) {
            j.y("progressTime");
            timeDonutProgress = null;
        }
        timeDonutProgress.setMaxDuration(this.forceTime * ((long) 60) * ((long) 1000));
        a.b().c(time);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public g i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new cc.j(aVarS);
    }

    public final void Y() {
        I0();
    }

    @Override // cc.h
    public void Yd() {
        n0(false);
        TimeDonutProgress timeDonutProgress = this.progressTime;
        TimeDonutProgress timeDonutProgress2 = null;
        if (timeDonutProgress == null) {
            j.y("progressTime");
            timeDonutProgress = null;
        }
        timeDonutProgress.k();
        TimeDonutProgress timeDonutProgress3 = this.progressTime;
        if (timeDonutProgress3 == null) {
            j.y("progressTime");
        } else {
            timeDonutProgress2 = timeDonutProgress3;
        }
        timeDonutProgress2.setVisibility(4);
        boolean z11 = !this.enable;
        this.enable = z11;
        r0(z11);
        I0();
        postDelayed(new Runnable() { // from class: cc.d
            @Override // java.lang.Runnable
            public final void run() {
                WhiteLightView.G0(this.f1898a);
            }
        }, 1000L);
    }

    public final void Z(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        r0(this.enable);
        i iVarA = i.INSTANCE.a(getContext());
        this.needToShowToast = iVarA != null ? iVarA.c(deviceContext.getDeviceId()) : false;
        if (a.b().a() != null) {
            SpotlightTime spotlightTimeA = a.b().a();
            j.g(spotlightTimeA, "newInstance().spotlightTime");
            this.forceTime = i0(spotlightTimeA);
            TimeDonutProgress timeDonutProgress = this.progressTime;
            if (timeDonutProgress == null) {
                j.y("progressTime");
                timeDonutProgress = null;
            }
            timeDonutProgress.setMaxDuration(this.forceTime * ((long) 60) * ((long) 1000));
        }
        I0();
        getPresenter().b4(deviceContext);
    }

    @Override // cc.h
    public void getLampStateFailed() {
        n0(false);
        ImageButton imageButton = this.whiteLightImageButton;
        ImageButton imageButton2 = null;
        if (imageButton == null) {
            j.y("whiteLightImageButton");
            imageButton = null;
        }
        imageButton.setEnabled(true);
        ImageButton imageButton3 = this.whiteLightImageButton;
        if (imageButton3 == null) {
            j.y("whiteLightImageButton");
        } else {
            imageButton2 = imageButton3;
        }
        imageButton2.setAlpha(1.0f);
        F0();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        I0();
        TimeDonutProgress timeDonutProgress = this.progressTime;
        if (timeDonutProgress == null) {
            j.y("progressTime");
            timeDonutProgress = null;
        }
        timeDonutProgress.k();
        a.b().c(null);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(u7.i.camera_white_light_btn);
        j.g(viewFindViewById, "findViewById(R.id.camera_white_light_btn)");
        ImageButton imageButton = (ImageButton) viewFindViewById;
        this.whiteLightImageButton = imageButton;
        TimeDonutProgress timeDonutProgress = null;
        if (imageButton == null) {
            j.y("whiteLightImageButton");
            imageButton = null;
        }
        imageButton.setOnClickListener(this.clickLampStateListener);
        View viewFindViewById2 = findViewById(u7.i.progress_white_light_time);
        j.g(viewFindViewById2, "findViewById(R.id.progress_white_light_time)");
        this.progressTime = (TimeDonutProgress) viewFindViewById2;
        setPresenter(i1());
        TimeDonutProgress timeDonutProgress2 = this.progressTime;
        if (timeDonutProgress2 == null) {
            j.y("progressTime");
        } else {
            timeDonutProgress = timeDonutProgress2;
        }
        timeDonutProgress.setTimeProgressListener(new c());
        View viewFindViewById3 = findViewById(u7.i.progress_view);
        j.g(viewFindViewById3, "findViewById(R.id.progress_view)");
        this.loadingProgressView = (CircularProgressView) viewFindViewById3;
        n0(true);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            long j11 = bundle.getLong("WHITE_LIGHT_KEY_SAVED_INSTANCE_FORCE_TIME");
            TimeDonutProgress timeDonutProgress = null;
            if (j11 >= 0) {
                this.forceTime = j11;
                TimeDonutProgress timeDonutProgress2 = this.progressTime;
                if (timeDonutProgress2 == null) {
                    j.y("progressTime");
                    timeDonutProgress2 = null;
                }
                timeDonutProgress2.setMaxDuration(j11 * ((long) 60) * ((long) 1000));
            }
            long j12 = bundle.getLong("WHITE_LIGHT_KEY_SAVED_INSTANCE_TIME_LEFT");
            if (j11 > 0 && j12 > 0) {
                n0(false);
                TimeDonutProgress timeDonutProgress3 = this.progressTime;
                if (timeDonutProgress3 == null) {
                    j.y("progressTime");
                    timeDonutProgress3 = null;
                }
                timeDonutProgress3.setVisibility(0);
                TimeDonutProgress timeDonutProgress4 = this.progressTime;
                if (timeDonutProgress4 == null) {
                    j.y("progressTime");
                } else {
                    timeDonutProgress = timeDonutProgress4;
                }
                timeDonutProgress.l(j12);
            }
            boolean z11 = bundle.getBoolean("WHITE_LIGHT_KEY_SAVED_INSTANCE_BUTTON_STATE");
            this.enable = z11;
            r0(z11);
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putLong("WHITE_LIGHT_KEY_SAVED_INSTANCE_FORCE_TIME", this.forceTime);
        TimeDonutProgress timeDonutProgress = this.progressTime;
        TimeDonutProgress timeDonutProgress2 = null;
        if (timeDonutProgress == null) {
            j.y("progressTime");
            timeDonutProgress = null;
        }
        long maxDuration = timeDonutProgress.getMaxDuration();
        TimeDonutProgress timeDonutProgress3 = this.progressTime;
        if (timeDonutProgress3 == null) {
            j.y("progressTime");
            timeDonutProgress3 = null;
        }
        long timeProgress = maxDuration - timeDonutProgress3.getTimeProgress();
        if (timeProgress > 0) {
            TimeDonutProgress timeDonutProgress4 = this.progressTime;
            if (timeDonutProgress4 == null) {
                j.y("progressTime");
            } else {
                timeDonutProgress2 = timeDonutProgress4;
            }
            if (timeDonutProgress2.getVisibility() == 0) {
                bundle.putLong("WHITE_LIGHT_KEY_SAVED_INSTANCE_TIME_LEFT", timeProgress);
            }
        }
        bundle.putBoolean("WHITE_LIGHT_KEY_SAVED_INSTANCE_BUTTON_STATE", this.enable);
        return bundle;
    }

    @Override // cc.h
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void p7(boolean z11, int i11) {
        n0(false);
        this.enable = z11;
        r0(z11);
        TimeDonutProgress timeDonutProgress = null;
        if (i11 != 0) {
            TimeDonutProgress timeDonutProgress2 = this.progressTime;
            if (timeDonutProgress2 == null) {
                j.y("progressTime");
                timeDonutProgress2 = null;
            }
            timeDonutProgress2.setVisibility(0);
            TimeDonutProgress timeDonutProgress3 = this.progressTime;
            if (timeDonutProgress3 == null) {
                j.y("progressTime");
                timeDonutProgress3 = null;
            }
            timeDonutProgress3.k();
            TimeDonutProgress timeDonutProgress4 = this.progressTime;
            if (timeDonutProgress4 == null) {
                j.y("progressTime");
            } else {
                timeDonutProgress = timeDonutProgress4;
            }
            timeDonutProgress.l(((long) i11) * ((long) 1000));
        } else {
            TimeDonutProgress timeDonutProgress5 = this.progressTime;
            if (timeDonutProgress5 == null) {
                j.y("progressTime");
                timeDonutProgress5 = null;
            }
            timeDonutProgress5.k();
            TimeDonutProgress timeDonutProgress6 = this.progressTime;
            if (timeDonutProgress6 == null) {
                j.y("progressTime");
            } else {
                timeDonutProgress = timeDonutProgress6;
            }
            timeDonutProgress.setVisibility(4);
        }
        F0();
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }

    @Override // cc.h
    public void setForceLampStateFailed() {
        n0(false);
    }

    @Override // cc.h
    public void setForceLampStateSucceed(boolean z11) {
        n0(false);
        this.enable = z11;
        r0(z11);
        TimeDonutProgress timeDonutProgress = this.progressTime;
        TimeDonutProgress timeDonutProgress2 = null;
        if (timeDonutProgress == null) {
            j.y("progressTime");
            timeDonutProgress = null;
        }
        if (timeDonutProgress.getVisibility() == 0) {
            TimeDonutProgress timeDonutProgress3 = this.progressTime;
            if (timeDonutProgress3 == null) {
                j.y("progressTime");
                timeDonutProgress3 = null;
            }
            timeDonutProgress3.k();
            TimeDonutProgress timeDonutProgress4 = this.progressTime;
            if (timeDonutProgress4 == null) {
                j.y("progressTime");
            } else {
                timeDonutProgress2 = timeDonutProgress4;
            }
            timeDonutProgress2.setVisibility(4);
        } else {
            if (this.needToShowToast) {
                TSnackbar.A(this, getContext().getString(z11 ? p.kc420ws_spotlight_switched_on_temporarily : p.kc420ws_spotlight_switche_off_temporarily, Long.valueOf(this.forceTime)), 3000).O();
            } else {
                this.needToShowToast = true;
            }
            TimeDonutProgress timeDonutProgress5 = this.progressTime;
            if (timeDonutProgress5 == null) {
                j.y("progressTime");
                timeDonutProgress5 = null;
            }
            timeDonutProgress5.setVisibility(0);
            TimeDonutProgress timeDonutProgress6 = this.progressTime;
            if (timeDonutProgress6 == null) {
                j.y("progressTime");
                timeDonutProgress6 = null;
            }
            timeDonutProgress6.k();
            TimeDonutProgress timeDonutProgress7 = this.progressTime;
            if (timeDonutProgress7 == null) {
                j.y("progressTime");
                timeDonutProgress7 = null;
            }
            TimeDonutProgress timeDonutProgress8 = this.progressTime;
            if (timeDonutProgress8 == null) {
                j.y("progressTime");
            } else {
                timeDonutProgress2 = timeDonutProgress8;
            }
            timeDonutProgress7.l(timeDonutProgress2.getMaxDuration());
        }
        I0();
        postDelayed(new Runnable() { // from class: cc.a
            @Override // java.lang.Runnable
            public final void run() {
                WhiteLightView.setForceLampStateSucceed$lambda$0(this.f1894a);
            }
        }, 1000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhiteLightView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f13211s = new LinkedHashMap();
        this.forceTime = 5L;
        this.clickLampStateListener = new View.OnClickListener() { // from class: cc.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhiteLightView.S(this.f1895a, context, view);
            }
        };
        this.refreshLampStateRunnable = new Runnable() { // from class: cc.c
            @Override // java.lang.Runnable
            public final void run() {
                WhiteLightView.a0(this.f1897a);
            }
        };
    }

    public /* synthetic */ WhiteLightView(Context context, AttributeSet attributeSet, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
