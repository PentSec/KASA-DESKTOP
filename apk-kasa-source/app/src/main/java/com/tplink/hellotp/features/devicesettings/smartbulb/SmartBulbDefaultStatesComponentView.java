package com.tplink.hellotp.features.devicesettings.smartbulb;

import ae.f;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDefaultStatesComponentView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.RePowerState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import gh.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qg.d;
import qg.e;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: SmartBulbDefaultStatesComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0002?@B\u0013\b\u0016\u0012\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108B\u001d\b\u0016\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b7\u0010;B%\b\u0016\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\b\u0010:\u001a\u0004\u0018\u000109\u0012\u0006\u0010<\u001a\u00020\u0012¢\u0006\u0004\b7\u0010=J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\"\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0002J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\"\u0010\u0014\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0014J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001f\u0010,\u001a\n '*\u0004\u0018\u00010&0&8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006A"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "Lqg/e;", "Lqg/d;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "setupSubText", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "", "preferredStates", "", "y", "Lcom/tplinkra/iot/devices/common/RePowerState;", DefaultStatesBean.KEY_STATE, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "lightStateList", "", FirebaseAnalytics.Param.INDEX, "B", "onFinishInflate", "M", "Lqg/f;", "x", "i9", "Lgh/a;", "e", "Lgh/a;", "onFromAppViewDelegate", "f", "onFromPowerViewDelegate", "g", "rePowerViewDelegate", "Landroid/view/View;", "i", "Landroid/view/View;", "rePowerDivider", "Lx7/i;", "kotlin.jvm.PlatformType", "k", "Lx7/i;", "getApp", "()Lx7/i;", "app", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView$b;", "o", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView$b;", "getListener", "()Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView$b;", "setListener", "(Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "q", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartBulbDefaultStatesComponentView extends AbstractMvpLinearLayout<e, d> implements e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f17025r = SmartBulbDefaultStatesComponentView.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a onFromAppViewDelegate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a onFromPowerViewDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a rePowerViewDelegate;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View rePowerDivider;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i app;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f17032p = new LinkedHashMap();

    /* JADX INFO: compiled from: SmartBulbDefaultStatesComponentView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/SmartBulbDefaultStatesComponentView$b;", "", "Lpf0/j;", "a", "b", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        void b();

        void c();
    }

    /* JADX INFO: compiled from: SmartBulbDefaultStatesComponentView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f17034b;

        static {
            int[] iArr = new int[LightMode.values().length];
            try {
                iArr[LightMode.CIRCADIAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightMode.LAST_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightMode.CUSTOMIZE_PRESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17033a = iArr;
            int[] iArr2 = new int[RePowerState.values().length];
            try {
                iArr2[RePowerState.LAST_STATES.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RePowerState.ALWAYS_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f17034b = iArr2;
        }
    }

    public SmartBulbDefaultStatesComponentView(Context context) {
        super(context);
        this.app = i.u();
    }

    private final String A(RePowerState state) {
        int i11 = state == null ? -1 : c.f17034b[state.ordinal()];
        if (i11 == 1) {
            String string = getContext().getString(p.text_turn_on_off);
            j.g(string, "context.getString(R.string.text_turn_on_off)");
            return string;
        }
        if (i11 != 2) {
            return "";
        }
        String string2 = getContext().getString(p.turn_on);
        j.g(string2, "context.getString(R.string.turn_on)");
        return string2;
    }

    private final LightState B(List<? extends LightState> lightStateList, int index) {
        if (lightStateList == null) {
            return null;
        }
        for (LightState lightState : lightStateList) {
            Integer index2 = lightState.getIndex();
            if (index2 != null && index2.intValue() == index) {
                return lightState;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(SmartBulbDefaultStatesComponentView this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(SmartBulbDefaultStatesComponentView this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(SmartBulbDefaultStatesComponentView this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setupSubText(com.tplinkra.iot.devices.DeviceContext r7) {
        /*
            r6 = this;
            java.lang.String r7 = r7.getModel()
            if (r7 == 0) goto L5e
            int r0 = r7.hashCode()
            switch(r0) {
                case 68616412: goto L4a;
                case 68675994: goto L36;
                case 71579792: goto L22;
                case 2127108696: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L5e
        Le:
            java.lang.String r0 = "KL400L10"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L17
            goto L5e
        L17:
            android.content.res.Resources r7 = r6.getResources()
            int r0 = u7.p.light_strip
            java.lang.String r7 = r7.getString(r0)
            goto L68
        L22:
            java.lang.String r0 = "KL430"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L2b
            goto L5e
        L2b:
            android.content.res.Resources r7 = r6.getResources()
            int r0 = u7.p.light_strip
            java.lang.String r7 = r7.getString(r0)
            goto L68
        L36:
            java.lang.String r0 = "KL420L5"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L3f
            goto L5e
        L3f:
            android.content.res.Resources r7 = r6.getResources()
            int r0 = u7.p.light_strip
            java.lang.String r7 = r7.getString(r0)
            goto L68
        L4a:
            java.lang.String r0 = "KL400L5"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L53
            goto L5e
        L53:
            android.content.res.Resources r7 = r6.getResources()
            int r0 = u7.p.light_strip
            java.lang.String r7 = r7.getString(r0)
            goto L68
        L5e:
            android.content.res.Resources r7 = r6.getResources()
            int r0 = u7.p.smart_bulb
            java.lang.String r7 = r7.getString(r0)
        L68:
            java.lang.String r0 = "when(deviceContext.model…ing.smart_bulb)\n        }"
            kotlin.jvm.internal.j.g(r7, r0)
            int r0 = u7.i.tvOnFromAppDescription
            android.view.View r0 = r6.w(r0)
            com.tplink.hellotp.ui.TextViewPlus r0 = (com.tplink.hellotp.ui.TextViewPlus) r0
            android.content.res.Resources r1 = r6.getResources()
            int r2 = u7.p.smart_light_default_states_on_from_app_desc
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r5 = 0
            r4[r5] = r7
            java.lang.String r1 = r1.getString(r2, r4)
            r0.setText(r1)
            int r0 = u7.i.tvOnFromPowerDescription
            android.view.View r0 = r6.w(r0)
            com.tplink.hellotp.ui.TextViewPlus r0 = (com.tplink.hellotp.ui.TextViewPlus) r0
            android.content.res.Resources r1 = r6.getResources()
            int r2 = u7.p.smart_light_default_states_on_from_power_desc
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r5] = r7
            java.lang.String r7 = r1.getString(r2, r3)
            r0.setText(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDefaultStatesComponentView.setupSubText(com.tplinkra.iot.devices.DeviceContext):void");
    }

    private final String y(LightState lightState, List<? extends LightState> preferredStates) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        LightMode mode = lightState != null ? lightState.getMode() : null;
        int i11 = mode == null ? -1 : c.f17033a[mode.ordinal()];
        if (i11 == 1) {
            String string = getContext().getString(p.bulb_circadian);
            j.g(string, "context.getString(R.string.bulb_circadian)");
            return string;
        }
        if (i11 == 2) {
            String string2 = getContext().getString(p.bulb_last_on_state);
            j.g(string2, "context.getString(R.string.bulb_last_on_state)");
            return string2;
        }
        if (i11 == 3 && preferredStates != null) {
            Integer index = lightState.getIndex();
            j.g(index, "lightState.index");
            LightState lightStateB = B(preferredStates, index.intValue());
            if (lightStateB != null) {
                if (ae.d.e(lightStateB)) {
                    return lightStateB.getLightingEffectState().getName() + ' ' + lightStateB.getBrightness() + '%';
                }
                Context context = getContext();
                Integer hue = lightStateB.getHue();
                int iIntValue4 = 0;
                if (hue == null) {
                    iIntValue = 0;
                } else {
                    j.g(hue, "preset.hue ?: 0");
                    iIntValue = hue.intValue();
                }
                Integer saturation = lightStateB.getSaturation();
                if (saturation == null) {
                    iIntValue2 = 0;
                } else {
                    j.g(saturation, "preset.saturation  ?: 0");
                    iIntValue2 = saturation.intValue();
                }
                Integer colorTemperature = lightStateB.getColorTemperature();
                if (colorTemperature == null) {
                    iIntValue3 = 0;
                } else {
                    j.g(colorTemperature, "preset.colorTemperature ?: 0");
                    iIntValue3 = colorTemperature.intValue();
                }
                String strC = ae.a.c(context, iIntValue, iIntValue2, iIntValue3);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strC);
                sb2.append(' ');
                Integer brightness = lightState.getBrightness();
                if (brightness != null) {
                    j.g(brightness, "lightState.brightness ?: 0");
                    iIntValue4 = brightness.intValue();
                }
                sb2.append(iIntValue4);
                sb2.append('%');
                return sb2.toString();
            }
        }
        return "";
    }

    public final void M(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        setupSubText(deviceContext);
        i9(deviceContext);
        UserContext userContext = td0.c.o(zd0.a.r());
        d presenter = getPresenter();
        if (presenter != null) {
            j.g(userContext, "userContext");
            presenter.B5(deviceContext, userContext);
        }
    }

    public final i getApp() {
        return this.app;
    }

    public final b getListener() {
        return this.listener;
    }

    @Override // qg.e
    public void i9(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        boolean zM = f.m(deviceContext);
        a aVar = this.rePowerViewDelegate;
        a aVar2 = null;
        if (aVar == null) {
            j.y("rePowerViewDelegate");
            aVar = null;
        }
        aVar.d().setVisibility(zM ? 0 : 8);
        View view = this.rePowerDivider;
        if (view == null) {
            j.y("rePowerDivider");
            view = null;
        }
        view.setVisibility(zM ? 0 : 8);
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        List<LightState> preferredState = lightDeviceState != null ? lightDeviceState.getPreferredState() : null;
        LightState defaultLightStateApp = lightDeviceState != null ? lightDeviceState.getDefaultLightStateApp() : null;
        LightState defaultLightStatePower = lightDeviceState != null ? lightDeviceState.getDefaultLightStatePower() : null;
        RePowerState defaultRePowerState = lightDeviceState != null ? lightDeviceState.getDefaultRePowerState() : null;
        a aVar3 = this.onFromAppViewDelegate;
        if (aVar3 == null) {
            j.y("onFromAppViewDelegate");
            aVar3 = null;
        }
        aVar3.x(y(defaultLightStateApp, preferredState));
        a aVar4 = this.onFromPowerViewDelegate;
        if (aVar4 == null) {
            j.y("onFromPowerViewDelegate");
            aVar4 = null;
        }
        aVar4.x(y(defaultLightStatePower, preferredState));
        a aVar5 = this.rePowerViewDelegate;
        if (aVar5 == null) {
            j.y("rePowerViewDelegate");
        } else {
            aVar2 = aVar5;
        }
        aVar2.x(A(defaultRePowerState));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(i1());
        a aVar = new a(w(u7.i.view_on_from_app));
        this.onFromAppViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getContext().getString(p.bulb_default_states_picker_title_on_from_app)).p(new View.OnClickListener() { // from class: qg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartBulbDefaultStatesComponentView.E(this.f87132a, view);
            }
        }).n());
        a aVar2 = new a(w(u7.i.view_on_from_power));
        this.onFromPowerViewDelegate = aVar2;
        aVar2.a(new b.C0502b().o(getContext().getString(p.bulb_default_states_picker_title_on_from_pwr)).p(new View.OnClickListener() { // from class: qg.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartBulbDefaultStatesComponentView.G(this.f87133a, view);
            }
        }).n());
        a aVar3 = new a(w(u7.i.view_re_power));
        this.rePowerViewDelegate = aVar3;
        aVar3.a(new b.C0502b().o(getContext().getString(p.smart_light_default_states_re_power_title)).p(new View.OnClickListener() { // from class: qg.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartBulbDefaultStatesComponentView.K(this.f87134a, view);
            }
        }).n());
        View divider_re_power = w(u7.i.divider_re_power);
        j.g(divider_re_power, "divider_re_power");
        this.rePowerDivider = divider_re_power;
    }

    public final void setListener(b bVar) {
        this.listener = bVar;
    }

    public View w(int i11) {
        Map<Integer, View> map = this.f17032p;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public qg.f i1() {
        Executor executorG = this.app.g();
        j.g(executorG, "app.executor");
        return new qg.f(executorG);
    }

    public SmartBulbDefaultStatesComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.app = i.u();
    }

    public SmartBulbDefaultStatesComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.app = i.u();
    }
}
