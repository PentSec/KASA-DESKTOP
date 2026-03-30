package com.tplink.hellotp.appwidget.preset;

import ad0.b;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libwidgetui.bulbwidget.BulbWidgetConfigureActivity;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import com.tplink.libwidgetui.view.WidgetClickActivity;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PresetAppWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10659b = "PresetAppWidgetProvider";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f10660a;

    class a implements df0.g<BrightnessPresetsBean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteViews f10661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f10662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f10663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ EnumActionState f10665e;

        a(RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice, Context context, int i11, EnumActionState enumActionState) {
            this.f10661a = remoteViews;
            this.f10662b = baseALIoTDevice;
            this.f10663c = context;
            this.f10664d = i11;
            this.f10665e = enumActionState;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BrightnessPresetsBean brightnessPresetsBean) throws Exception {
            int i11 = 0;
            if (brightnessPresetsBean != null) {
                this.f10661a.setViewVisibility(zc0.d.bulb_widget_gap_no_preset_text, 4);
                this.f10661a.setViewVisibility(zc0.d.view_preset_container, 0);
                qb0.a.d(PresetAppWidgetProvider.f10659b, "tapo bulb datastruct " + brightnessPresetsBean.getPresets().getBrightness().size());
                qb0.a.d(PresetAppWidgetProvider.f10659b, "tapo bulb datastruct " + brightnessPresetsBean.getPresets().getStates().size());
                BaseALIoTDevice baseALIoTDevice = this.f10662b;
                ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDevice;
                if (ad0.b.c(baseALIoTDevice.getDeviceIdMD5())) {
                    List<LightStateBean> states = brightnessPresetsBean.getPresets().getStates();
                    while (i11 < states.size()) {
                        ad0.a.b(this.f10661a, PresetAppWidgetProvider.this.x(i11), PresetAppWidgetProvider.this.z(i11), PresetAppWidgetProvider.this.y(i11), states.get(i11), this.f10663c, true, false);
                        if (i11 != 0) {
                            PresetAppWidgetProvider presetAppWidgetProvider = PresetAppWidgetProvider.this;
                            presetAppWidgetProvider.T(this.f10663c, this.f10664d, this.f10661a, presetAppWidgetProvider.v(i11), PresetAppWidgetProvider.this.w(i11), states.get(i11), PresetAppWidgetProvider.this.u(i11), false);
                        } else {
                            PresetAppWidgetProvider presetAppWidgetProvider2 = PresetAppWidgetProvider.this;
                            presetAppWidgetProvider2.T(this.f10663c, this.f10664d, this.f10661a, presetAppWidgetProvider2.v(i11), -1, states.get(i11), PresetAppWidgetProvider.this.u(i11), false);
                        }
                        i11++;
                    }
                    if (ad0.a.r(aLIoTDevice)) {
                        LightStateBean lightStateBean = new LightStateBean();
                        ad0.a.b(this.f10661a, PresetAppWidgetProvider.this.x(states.size()), PresetAppWidgetProvider.this.z(states.size()), PresetAppWidgetProvider.this.y(states.size()), lightStateBean, this.f10663c, true, true);
                        PresetAppWidgetProvider presetAppWidgetProvider3 = PresetAppWidgetProvider.this;
                        presetAppWidgetProvider3.T(this.f10663c, this.f10664d, this.f10661a, presetAppWidgetProvider3.v(states.size()), PresetAppWidgetProvider.this.w(states.size()), lightStateBean, PresetAppWidgetProvider.this.u(states.size()), true);
                    }
                } else {
                    List<Integer> brightness = brightnessPresetsBean.getPresets().getBrightness();
                    while (i11 < brightness.size()) {
                        LightStateBean lightStateBean2 = new LightStateBean();
                        lightStateBean2.setBrightness(brightness.get(i11).intValue());
                        ad0.a.b(this.f10661a, PresetAppWidgetProvider.this.x(i11), PresetAppWidgetProvider.this.z(i11), PresetAppWidgetProvider.this.y(i11), lightStateBean2, this.f10663c, false, false);
                        PresetAppWidgetProvider presetAppWidgetProvider4 = PresetAppWidgetProvider.this;
                        presetAppWidgetProvider4.T(this.f10663c, this.f10664d, this.f10661a, presetAppWidgetProvider4.v(i11), PresetAppWidgetProvider.this.w(i11), lightStateBean2, PresetAppWidgetProvider.this.u(i11), false);
                        i11++;
                    }
                    if (ad0.a.r(aLIoTDevice)) {
                        LightStateBean lightStateBean3 = new LightStateBean();
                        ad0.a.b(this.f10661a, PresetAppWidgetProvider.this.x(brightness.size()), PresetAppWidgetProvider.this.z(brightness.size()), PresetAppWidgetProvider.this.y(brightness.size()), lightStateBean3, this.f10663c, true, true);
                        PresetAppWidgetProvider presetAppWidgetProvider5 = PresetAppWidgetProvider.this;
                        presetAppWidgetProvider5.T(this.f10663c, this.f10664d, this.f10661a, presetAppWidgetProvider5.v(brightness.size()), PresetAppWidgetProvider.this.w(brightness.size()), lightStateBean3, PresetAppWidgetProvider.this.u(brightness.size()), true);
                    }
                }
            } else {
                this.f10661a.setViewVisibility(zc0.d.bulb_widget_gap_no_preset_text, 0);
                this.f10661a.setViewVisibility(zc0.d.view_preset_container, 4);
            }
            PresetAppWidgetProvider.this.G(this.f10663c, this.f10661a, this.f10664d, this.f10665e);
            AppWidgetManager.getInstance(this.f10663c).updateAppWidget(this.f10664d, this.f10661a);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10667a;

        static {
            int[] iArr = new int[EnumActionState.values().length];
            f10667a = iArr;
            try {
                iArr[EnumActionState.PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10667a[EnumActionState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10667a[EnumActionState.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class c implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10670c;

        c(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10668a = context;
            this.f10669b = appWidgetManager;
            this.f10670c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                PresetAppWidgetProvider.this.a0(this.f10668a, this.f10669b, this.f10670c, EnumActionState.SUCCESS);
            } else {
                PresetAppWidgetProvider.this.a0(this.f10668a, this.f10669b, this.f10670c, EnumActionState.FAILURE);
            }
        }
    }

    class d implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10674c;

        d(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10672a = context;
            this.f10673b = appWidgetManager;
            this.f10674c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d(PresetAppWidgetProvider.f10659b, "handleOnReceiveClickActionOnOff failed reason = " + th2);
            PresetAppWidgetProvider.this.a0(this.f10672a, this.f10673b, this.f10674c, EnumActionState.FAILURE);
        }
    }

    class e implements b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AutoLightBean f10677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f10678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f10680e;

        class a implements df0.g<Throwable> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                qb0.a.d(PresetAppWidgetProvider.f10659b, "handleOnReceiveClickActionOnOff failed reason = " + th2);
                e eVar = e.this;
                PresetAppWidgetProvider.this.a0(eVar.f10678c, eVar.f10679d, eVar.f10680e, EnumActionState.FAILURE);
            }
        }

        e(String str, AutoLightBean autoLightBean, Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10676a = str;
            this.f10677b = autoLightBean;
            this.f10678c = context;
            this.f10679d = appWidgetManager;
            this.f10680e = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Context context, AppWidgetManager appWidgetManager, int i11) throws Exception {
            PresetAppWidgetProvider.this.a0(context, appWidgetManager, i11, EnumActionState.SUCCESS);
        }

        @Override // ad0.b.c
        public void C1() {
            ze0.a aVarU = f30.d.k(this.f10676a, this.f10677b).m(new a()).u(bf0.a.a());
            final Context context = this.f10678c;
            final AppWidgetManager appWidgetManager = this.f10679d;
            final int i11 = this.f10680e;
            aVarU.D(new df0.a() { // from class: com.tplink.hellotp.appwidget.preset.a
                @Override // df0.a
                public final void run() throws Exception {
                    this.f10709a.b(context, appWidgetManager, i11);
                }
            });
        }

        @Override // ad0.b.c
        public void D1(Throwable th2) {
            PresetAppWidgetProvider.this.a0(this.f10678c, this.f10679d, this.f10680e, EnumActionState.FAILURE);
            Toast.makeText(this.f10678c, zc0.g.widgetui_need_location_permission, 1).show();
            qb0.a.d(PresetAppWidgetProvider.f10659b, "handleOnReceiveClickActionOnOff no noLocationPermission" + th2.getMessage());
        }
    }

    class f implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10685c;

        f(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10683a = context;
            this.f10684b = appWidgetManager;
            this.f10685c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d(PresetAppWidgetProvider.f10659b, "accept err");
            PresetAppWidgetProvider.this.a0(this.f10683a, this.f10684b, this.f10685c, EnumActionState.FAILURE);
        }
    }

    class g implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10689c;

        g(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10687a = context;
            this.f10688b = appWidgetManager;
            this.f10689c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            qb0.a.d(PresetAppWidgetProvider.f10659b, "handlePresetLightChange " + bool);
            if (bool.booleanValue()) {
                PresetAppWidgetProvider.this.a0(this.f10687a, this.f10688b, this.f10689c, EnumActionState.SUCCESS);
            } else {
                PresetAppWidgetProvider.this.a0(this.f10687a, this.f10688b, this.f10689c, EnumActionState.FAILURE);
            }
        }
    }

    class h implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LightStateBean f10691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10694d;

        h(LightStateBean lightStateBean, Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10691a = lightStateBean;
            this.f10692b = context;
            this.f10693c = appWidgetManager;
            this.f10694d = i11;
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.d(PresetAppWidgetProvider.f10659b, "setTapoDevicePreset succ" + this.f10691a.getBrightness());
            PresetAppWidgetProvider.this.a0(this.f10692b, this.f10693c, this.f10694d, EnumActionState.SUCCESS);
        }
    }

    class i implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppWidgetManager f10697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10698c;

        i(Context context, AppWidgetManager appWidgetManager, int i11) {
            this.f10696a = context;
            this.f10697b = appWidgetManager;
            this.f10698c = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d(PresetAppWidgetProvider.f10659b, "setTapoDevicePreset fail");
            PresetAppWidgetProvider.this.a0(this.f10696a, this.f10697b, this.f10698c, EnumActionState.FAILURE);
        }
    }

    class j implements df0.g<Throwable> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d(PresetAppWidgetProvider.f10659b, "onReceive setLightButtons  err");
        }
    }

    class k implements df0.g<List<LightState>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteViews f10701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f10702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f10703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ EnumActionState f10705e;

        k(RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice, Context context, int i11, EnumActionState enumActionState) {
            this.f10701a = remoteViews;
            this.f10702b = baseALIoTDevice;
            this.f10703c = context;
            this.f10704d = i11;
            this.f10705e = enumActionState;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<LightState> list) throws Exception {
            if (list == null || list.size() == 0) {
                this.f10701a.setViewVisibility(zc0.d.bulb_widget_gap_no_preset_text, 0);
                this.f10701a.setViewVisibility(zc0.d.view_preset_container, 4);
            } else {
                this.f10701a.setViewVisibility(zc0.d.bulb_widget_gap_no_preset_text, 4);
                this.f10701a.setViewVisibility(zc0.d.view_preset_container, 0);
                DeviceContextImpl localIoTDevice = ((ALKasaDevice) this.f10702b).getLocalIoTDevice();
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ad0.a.a(this.f10701a, PresetAppWidgetProvider.this.x(i11), PresetAppWidgetProvider.this.z(i11), PresetAppWidgetProvider.this.y(i11), list.get(i11), this.f10703c, ad0.b.c(this.f10702b.getDeviceIdMD5()), false);
                    if (i11 != 0) {
                        PresetAppWidgetProvider presetAppWidgetProvider = PresetAppWidgetProvider.this;
                        presetAppWidgetProvider.N(this.f10703c, this.f10704d, this.f10701a, presetAppWidgetProvider.v(i11), PresetAppWidgetProvider.this.w(i11), list.get(i11), PresetAppWidgetProvider.this.u(i11), false);
                    } else {
                        PresetAppWidgetProvider presetAppWidgetProvider2 = PresetAppWidgetProvider.this;
                        presetAppWidgetProvider2.N(this.f10703c, this.f10704d, this.f10701a, presetAppWidgetProvider2.v(i11), -1, list.get(i11), PresetAppWidgetProvider.this.u(i11), false);
                    }
                    if (i11 == list.size() - 1) {
                        for (int i12 = i11 + 1; i12 <= 7; i12++) {
                            this.f10701a.setViewVisibility(PresetAppWidgetProvider.this.v(i12), 8);
                        }
                    }
                }
                if (ad0.a.q((ALKasaDevice) this.f10702b, localIoTDevice.m129clone())) {
                    LightState lightStateC = ad0.a.c();
                    lightStateC.setMode(LightMode.CIRCADIAN);
                    ad0.a.a(this.f10701a, PresetAppWidgetProvider.this.x(list.size()), PresetAppWidgetProvider.this.z(list.size()), PresetAppWidgetProvider.this.y(list.size()), lightStateC, this.f10703c, ad0.b.c(this.f10702b.getDeviceIdMD5()), true);
                    PresetAppWidgetProvider presetAppWidgetProvider3 = PresetAppWidgetProvider.this;
                    presetAppWidgetProvider3.N(this.f10703c, this.f10704d, this.f10701a, presetAppWidgetProvider3.v(list.size()), PresetAppWidgetProvider.this.w(list.size()), lightStateC, PresetAppWidgetProvider.this.u(list.size()), true);
                }
            }
            PresetAppWidgetProvider.this.G(this.f10703c, this.f10701a, this.f10704d, this.f10705e);
            AppWidgetManager.getInstance(this.f10703c).updateAppWidget(this.f10704d, this.f10701a);
        }
    }

    private static class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f10707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10708b;

        l(Context context, int i11) {
            this.f10707a = context;
            this.f10708b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            PresetAppWidgetProvider.Z(this.f10707a, this.f10708b);
        }
    }

    private void A(Context context, Intent intent) {
        int iT = t(intent);
        StringBuilder sb2 = new StringBuilder();
        String str = f10659b;
        sb2.append(str);
        sb2.append("preset_view_SP");
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(sb2.toString(), 0);
        this.f10660a = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (this.f10660a.getBoolean("PRESET_OR_SWITCH" + iT, false)) {
            editorEdit.putBoolean("PRESET_OR_SWITCH" + iT, false);
        } else {
            editorEdit.putBoolean("PRESET_OR_SWITCH" + iT, true);
            z11 = true;
        }
        editorEdit.apply();
        qb0.a.d(str, "PRESET_OR_SWITCH =" + z11);
        if (iT != -1) {
            a0(context, AppWidgetManager.getInstance(context), iT, EnumActionState.INITIAL);
            qb0.a.d(str, "handleListItemClickAction " + iT);
        }
    }

    private void B(Context context, Intent intent) {
        int iT = t(intent);
        if (iT != -1) {
            a0(context, AppWidgetManager.getInstance(context), iT, s(intent));
            qb0.a.d(f10659b, "handleOnReceiveActionStateUpdate " + iT);
        }
    }

    private void C(Context context, Intent intent, boolean z11) {
        qb0.a.d(f10659b, "handleOnReceiveClickActionOnOff " + z11);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        int iT = t(intent);
        a0(context, appWidgetManager, iT, EnumActionState.PROGRESS);
        hd0.b.c(F(context, iT), z11).o0(bf0.a.a()).t0(Boolean.FALSE).G(new c(context, appWidgetManager, iT)).L0();
    }

    private void D(final Context context, Intent intent) {
        final int iT = t(intent);
        final AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        String strF = F(context, iT);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strF);
        boolean booleanExtra = intent.getBooleanExtra("com.tplink.tapo.EXTRA_IS_AUTOWHITE_DATA", false);
        a0(context, appWidgetManager, iT, EnumActionState.PROGRESS);
        if (booleanExtra && (baseALIoTDeviceW0 instanceof ALIoTDevice)) {
            AutoLightBean autoLightBean = (AutoLightBean) JsonUtils.c(intent.getStringExtra("com.tplink.tapo.EXTRA_LIST_ITEM_DATA"), AutoLightBean.class);
            if (!ad0.a.o(strF)) {
                ad0.b.e(strF, context, new e(strF, autoLightBean, context, appWidgetManager, iT));
                return;
            } else {
                qb0.a.d(f10659b, "handleOnReceiveClickActionOnOff has location info ");
                f30.d.k(strF, autoLightBean).m(new d(context, appWidgetManager, iT)).u(bf0.a.a()).D(new df0.a() { // from class: c8.a
                    @Override // df0.a
                    public final void run() throws Exception {
                        this.f1729a.E(context, appWidgetManager, iT);
                    }
                });
                return;
            }
        }
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            LightState lightState = (LightState) JsonUtils.c(intent.getStringExtra("com.tplink.tapo.EXTRA_LIST_ITEM_DATA"), LightState.class);
            if (lightState != null) {
                qb0.a.d(f10659b, "handleOnReceiveClickActionOnOff " + lightState.getBrightness());
            }
            a20.e.n(strF, lightState).o0(bf0.a.a()).t0(Boolean.FALSE).G(new g(context, appWidgetManager, iT)).E(new f(context, appWidgetManager, iT)).L0();
            return;
        }
        if (baseALIoTDeviceW0 instanceof ALIoTDevice) {
            LightStateBean lightStateBean = (LightStateBean) JsonUtils.c(intent.getStringExtra("com.tplink.tapo.EXTRA_LIST_ITEM_DATA"), LightStateBean.class);
            if (lightStateBean != null) {
                qb0.a.d(f10659b, "handleOnReceiveClickActionOnOff " + lightStateBean.getBrightness());
            }
            f30.d.n(strF, lightStateBean).u(bf0.a.a()).m(new i(context, appWidgetManager, iT)).l(new h(lightStateBean, context, appWidgetManager, iT)).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Context context, AppWidgetManager appWidgetManager, int i11) throws Exception {
        a0(context, appWidgetManager, i11, EnumActionState.SUCCESS);
    }

    @Nullable
    private String F(Context context, int i11) {
        String strN = ed0.e.n(context, i11);
        if (TextUtils.isEmpty(strN)) {
            return null;
        }
        return ac0.a.h(strN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Context context, RemoteViews remoteViews, int i11, EnumActionState enumActionState) {
        int i12 = b.f10667a[enumActionState.ordinal()];
        if (i12 == 1) {
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_bulb, 4);
            remoteViews.setViewVisibility(zc0.d.view_preset_container, 4);
            remoteViews.setViewVisibility(zc0.d.iv_preset_type_indicator, 4);
            remoteViews.setViewVisibility(zc0.d.progress_view, 0);
            remoteViews.setViewVisibility(zc0.d.image_action_state, 4);
            return;
        }
        if (i12 != 2 && i12 != 3) {
            X(remoteViews, i11);
            return;
        }
        remoteViews.setViewVisibility(zc0.d.view_on_off_container_bulb, 4);
        remoteViews.setViewVisibility(zc0.d.view_preset_container, 4);
        remoteViews.setViewVisibility(zc0.d.iv_preset_type_indicator, 4);
        remoteViews.setViewVisibility(zc0.d.progress_view, 4);
        int i13 = m.i() ? zc0.c.widgetui_kasa_ic_action_success : zc0.c.widgetui_action_success;
        int i14 = m.i() ? zc0.c.widgetui_kasa_ic_action_fail : zc0.c.widgetui_action_fail;
        int i15 = zc0.d.image_action_state;
        if (enumActionState != EnumActionState.SUCCESS) {
            i13 = i14;
        }
        remoteViews.setImageViewResource(i15, i13);
        remoteViews.setViewVisibility(i15, 0);
        new Handler().postDelayed(new l(context, i11), 500L);
        qb0.a.d(f10659b, "setActionStateView " + i11);
    }

    private void H(Context context, RemoteViews remoteViews, int i11, BaseALIoTDevice baseALIoTDevice) {
        remoteViews.setTextViewText(zc0.d.text_error, baseALIoTDevice.getDeviceName());
        int i12 = zc0.d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_device_offline));
        Intent intentM = m(context, i11);
        intentM.putExtra("WIDGET_LAUNCH_PAGE", 2);
        intentM.putExtra("troubleshooting_device_id_md5", baseALIoTDevice.getDeviceIdMD5());
        intentM.putExtra("device_hw_ver", baseALIoTDevice.getDeviceHwVer());
        intentM.putExtra("device_model", baseALIoTDevice.getDeviceModel());
        intentM.putExtra("device_type", baseALIoTDevice.getDeviceType());
        remoteViews.setOnClickPendingIntent(i12, n(context, i11, intentM));
    }

    private void I(Context context, RemoteViews remoteViews, BaseALIoTDevice baseALIoTDevice) {
        boolean zIsDeviceOn = baseALIoTDevice.isDeviceOn();
        qb0.a.d(f10659b, "iotDevice.isDeviceOn() =" + baseALIoTDevice.isDeviceOn());
        if (zIsDeviceOn) {
            int i11 = zc0.d.bulb_button_on;
            remoteViews.setInt(i11, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_on);
            int i12 = zc0.d.bulb_button_off;
            remoteViews.setInt(i12, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_off);
            remoteViews.setTextColor(i11, context.getResources().getColor(zc0.b.white));
            remoteViews.setTextColor(i12, context.getResources().getColor(zc0.b.grey_empress));
            return;
        }
        int i13 = zc0.d.bulb_button_off;
        remoteViews.setInt(i13, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_on);
        int i14 = zc0.d.bulb_button_on;
        remoteViews.setInt(i14, "setBackgroundResource", zc0.c.widgetui_kasa_app_button_off);
        remoteViews.setTextColor(i13, context.getResources().getColor(zc0.b.white));
        remoteViews.setTextColor(i14, context.getResources().getColor(zc0.b.grey_empress));
    }

    private void J(Context context, RemoteViews remoteViews, int i11) {
        Intent intentO = o(context, i11);
        intentO.setAction("com.tplink.tapo.ACTION_OFF_CLICK");
        remoteViews.setOnClickPendingIntent(zc0.d.bulb_button_off, q(context, i11, intentO));
    }

    private void K(Context context, RemoteViews remoteViews, int i11) {
        Intent intentO = o(context, i11);
        intentO.setAction("com.tplink.tapo.ACTION_ON_CLICK");
        remoteViews.setOnClickPendingIntent(zc0.d.bulb_button_on, q(context, i11, intentO));
    }

    private void L(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(zc0.d.text_error, 4);
        remoteViews.setViewVisibility(zc0.d.text_no_network, 8);
        int i12 = zc0.d.button_primary;
        remoteViews.setViewVisibility(i12, 0);
        remoteViews.setViewVisibility(zc0.d.no_network_layout, 8);
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_go_to_kasa));
        Intent intentM = m(context, i11);
        intentM.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(zc0.d.widget_invalid_case_root_view, n(context, i11, intentM));
    }

    private void M(Context context, RemoteViews remoteViews, int i11) {
        Intent intentM = m(context, i11);
        intentM.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(zc0.d.image_device, n(context, i11, intentM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(Context context, int i11, RemoteViews remoteViews, int i12, int i13, LightState lightState, String str, boolean z11) {
        remoteViews.setViewVisibility(i12, 0);
        if (i13 != -1) {
            remoteViews.setViewVisibility(i13, 0);
        }
        Bundle bundle = new Bundle();
        bundle.putString("com.tplink.tapo.EXTRA_LIST_ITEM_DATA", JsonUtils.p(lightState));
        bundle.putBoolean("com.tplink.tapo.EXTRA_IS_AUTOWHITE_DATA", z11);
        Intent intentO = o(context, i11);
        intentO.setAction(str);
        intentO.putExtras(bundle);
        remoteViews.setOnClickPendingIntent(i12, q(context, i11, intentO));
    }

    private void O(Context context, RemoteViews remoteViews, int i11, BaseALIoTDevice baseALIoTDevice, EnumActionState enumActionState) {
        qb0.a.d(f10659b, "setLightButtons");
        remoteViews.setViewVisibility(zc0.d.bulb_widget_gap_no_preset_text, 4);
        for (int i12 = 0; i12 < 8; i12++) {
            remoteViews.setViewVisibility(v(i12), 8);
            if (i12 != 0) {
                remoteViews.setViewVisibility(w(i12), 8);
            }
        }
        if (baseALIoTDevice instanceof ALKasaDevice) {
            qb0.a.d(f10659b, "setLightButtons =KASA");
            a20.e.e(baseALIoTDevice.getDeviceIdMD5(), !baseALIoTDevice.isOnline()).o0(jf0.a.d()).t0(new ArrayList()).G(new k(remoteViews, baseALIoTDevice, context, i11, enumActionState)).E(new j()).L0();
        } else if (baseALIoTDevice instanceof ALIoTDevice) {
            qb0.a.d(f10659b, "setLightButtons =TAPO");
            ad0.b.b(baseALIoTDevice.getDeviceIdMD5()).o0(jf0.a.d()).t0(new BrightnessPresetsBean()).G(new a(remoteViews, baseALIoTDevice, context, i11, enumActionState)).L0();
        }
    }

    private void P(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setViewVisibility(zc0.d.text_error, 8);
        remoteViews.setViewVisibility(zc0.d.text_no_network, 0);
        remoteViews.setViewVisibility(zc0.d.button_primary, 8);
        remoteViews.setViewVisibility(zc0.d.no_network_layout, 0);
        Intent intentM = m(context, i11);
        intentM.putExtra("WIDGET_LAUNCH_PAGE", 1);
        remoteViews.setOnClickPendingIntent(zc0.d.widget_invalid_case_root_view, n(context, i11, intentM));
    }

    private void Q(Context context, RemoteViews remoteViews, int i11) {
        K(context, remoteViews, i11);
        J(context, remoteViews, i11);
    }

    private void R(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(zc0.d.text_error, context.getResources().getString(zc0.g.widgetui_error_device_does_not_exist));
        int i12 = zc0.d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_select_a_device));
        remoteViews.setOnClickPendingIntent(i12, PendingIntent.getActivity(context, i11, BulbWidgetConfigureActivity.c(context, i11), ed0.b.c(134217728)));
    }

    private void S(Context context, RemoteViews remoteViews, int i11) {
        remoteViews.setTextViewText(zc0.d.text_error, context.getResources().getString(zc0.g.widgetui_error_not_login));
        int i12 = zc0.d.button_primary;
        remoteViews.setTextViewText(i12, context.getResources().getString(zc0.g.widgetui_sign_in));
        Intent intentM = m(context, i11);
        intentM.putExtra("WIDGET_LAUNCH_PAGE", 0);
        remoteViews.setOnClickPendingIntent(i12, n(context, i11, intentM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(Context context, int i11, RemoteViews remoteViews, int i12, int i13, LightStateBean lightStateBean, String str, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceW0;
        remoteViews.setViewVisibility(i12, 0);
        if (i13 != -1) {
            remoteViews.setViewVisibility(i13, 0);
        }
        Bundle bundle = new Bundle();
        if (z11) {
            String strF = F(context, i11);
            bundle.putString("com.tplink.tapo.EXTRA_LIST_ITEM_DATA", JsonUtils.p(ad0.a.i((strF == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(strF)) == null) ? null : (IoTLightStripDevice) baseALIoTDeviceW0.getLocalIoTDevice())));
        } else {
            bundle.putString("com.tplink.tapo.EXTRA_LIST_ITEM_DATA", JsonUtils.p(lightStateBean));
        }
        bundle.putBoolean("com.tplink.tapo.EXTRA_IS_AUTOWHITE_DATA", z11);
        Intent intentO = o(context, i11);
        intentO.setAction(str);
        intentO.putExtras(bundle);
        remoteViews.setOnClickPendingIntent(i12, q(context, i11, intentO));
    }

    private void U(RemoteViews remoteViews, Context context, BaseALIoTDevice baseALIoTDevice, int i11) {
        remoteViews.setTextViewText(zc0.d.text_title, baseALIoTDevice.getDeviceName());
        if (ad0.b.c(baseALIoTDevice.getDeviceIdMD5())) {
            qb0.a.d(f10659b, "setupRemoteViewsForDeviceInfo COLOR");
            remoteViews.setImageViewResource(zc0.d.iv_preset_type_indicator, zc0.c.widgetui_bulb_right_top_icon);
        } else {
            qb0.a.d(f10659b, "setupRemoteViewsForDeviceInfo WHITE");
            remoteViews.setImageViewResource(zc0.d.iv_preset_type_indicator, zc0.c.widgetui_brightness_icon);
        }
        remoteViews.setImageViewBitmap(zc0.d.image_device, ad0.b.a(baseALIoTDevice.getDeviceIdMD5(), context));
        qb0.a.d(f10659b, "setupRemoteViewsForDeviceInfo " + baseALIoTDevice.getDeviceIcon());
    }

    private void V(RemoteViews remoteViews, Context context, int i11) {
        Intent intentO = o(context, i11);
        intentO.setAction("com.tplink.tapo.ACTION_CHANGE_PRESET");
        remoteViews.setOnClickPendingIntent(zc0.d.iv_preset_type_indicator, q(context, i11, intentO));
    }

    private void W(RemoteViews remoteViews, Context context, BaseALIoTDevice baseALIoTDevice, int i11, EnumActionState enumActionState) {
        this.f10660a = context.getSharedPreferences(f10659b + "preset_view_SP", 0);
        Q(context, remoteViews, i11);
        I(context, remoteViews, baseALIoTDevice);
        if (!this.f10660a.getBoolean("PRESET_OR_SWITCH" + i11, false)) {
            remoteViews.setViewVisibility(zc0.d.view_preset_container, 0);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_bulb, 4);
            O(context, remoteViews, i11, baseALIoTDevice, enumActionState);
        } else {
            remoteViews.setViewVisibility(zc0.d.view_preset_container, 4);
            remoteViews.setViewVisibility(zc0.d.bulb_widget_gap_no_preset_text, 4);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_bulb, 0);
            G(context, remoteViews, i11, enumActionState);
            AppWidgetManager.getInstance(context).updateAppWidget(i11, remoteViews);
        }
    }

    private void X(RemoteViews remoteViews, int i11) {
        if (this.f10660a.getBoolean("PRESET_OR_SWITCH" + i11, false)) {
            remoteViews.setViewVisibility(zc0.d.view_preset_container, 4);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_bulb, 0);
        } else {
            remoteViews.setViewVisibility(zc0.d.view_preset_container, 0);
            remoteViews.setViewVisibility(zc0.d.view_on_off_container_bulb, 4);
        }
        remoteViews.setViewVisibility(zc0.d.iv_preset_type_indicator, 0);
        remoteViews.setViewVisibility(zc0.d.progress_view, 4);
        remoteViews.setViewVisibility(zc0.d.image_action_state, 4);
    }

    public static void Y(Context context) {
        ed0.f.a(context, PresetAppWidgetProvider.class);
    }

    public static void Z(Context context, int i11) {
        ed0.f.b(context, PresetAppWidgetProvider.class, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(Context context, AppWidgetManager appWidgetManager, int i11, EnumActionState enumActionState) {
        if (!j80.b.b()) {
            qb0.a.d(f10659b, "AppStateUtils.hasLoggedIn()=false");
            RemoteViews remoteViewsP = p(context);
            S(context, remoteViewsP, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsP);
            return;
        }
        if (!ed0.b.j(context)) {
            qb0.a.d(f10659b, "no network!");
            RemoteViews remoteViewsP2 = p(context);
            P(context, remoteViewsP2, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsP2);
            return;
        }
        String strF = F(context, i11);
        if (ed0.b.i()) {
            RemoteViews remoteViewsP3 = p(context);
            L(context, remoteViewsP3, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsP3);
            return;
        }
        String str = f10659b;
        qb0.a.d(str, "deviceIdMD5==" + strF);
        if (strF == null || !ed0.b.h(strF)) {
            qb0.a.d(str, "Unable to find corresponding device for appWidgetId: " + i11);
            RemoteViews remoteViewsP4 = p(context);
            R(context, remoteViewsP4, i11);
            appWidgetManager.updateAppWidget(i11, remoteViewsP4);
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strF);
        if (baseALIoTDeviceW0 == null) {
            qb0.a.q(str, "iotDevice==null" + i11);
            return;
        }
        if (!m.i() && baseALIoTDeviceW0.isDeviceOffLine()) {
            qb0.a.d(str, "DeviceOffLine appWidgetId: " + i11);
            RemoteViews remoteViewsP5 = p(context);
            H(context, remoteViewsP5, i11, baseALIoTDeviceW0);
            appWidgetManager.updateAppWidget(i11, remoteViewsP5);
            return;
        }
        RemoteViews remoteViewsR = r(context);
        U(remoteViewsR, context, baseALIoTDeviceW0, i11);
        V(remoteViewsR, context, i11);
        M(context, remoteViewsR, i11);
        if (enumActionState.getValue().equals(EnumActionState.INITIAL.getValue())) {
            W(remoteViewsR, context, baseALIoTDeviceW0, i11, enumActionState);
        } else {
            G(context, remoteViewsR, i11, enumActionState);
            appWidgetManager.updateAppWidget(i11, remoteViewsR);
        }
    }

    private Intent m(Context context, int i11) {
        Intent intent = new Intent();
        intent.setClass(context, WidgetClickActivity.class);
        return intent;
    }

    private PendingIntent n(Context context, int i11, Intent intent) {
        return PendingIntent.getActivity(context, ed0.a.a(), intent, ed0.b.c(134217728));
    }

    private Intent o(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) PresetAppWidgetProvider.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("appWidgetId", i11);
        return intent;
    }

    private RemoteViews p(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_plug_bulb_devices_invalid : zc0.e.widget_plug_bulb_devices_invalid);
    }

    private PendingIntent q(Context context, int i11, Intent intent) {
        return PendingIntent.getBroadcast(context, i11, intent, ed0.b.c(134217728));
    }

    private RemoteViews r(Context context) {
        return new RemoteViews(context.getPackageName(), m.i() ? zc0.e.kasa_widget_bulb : zc0.e.tapo_widget_bulb);
    }

    private EnumActionState s(Intent intent) {
        String stringExtra = intent.getStringExtra("com.tplink.kasa.EXTRA_ACTION_STATE");
        if (TextUtils.isEmpty(stringExtra)) {
            return EnumActionState.INITIAL;
        }
        EnumActionState enumActionStateFromValue = EnumActionState.fromValue(stringExtra);
        return enumActionStateFromValue == null ? EnumActionState.INITIAL : enumActionStateFromValue;
    }

    private int t(Intent intent) {
        return intent.getIntExtra("appWidgetId", -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String u(int i11) {
        switch (i11) {
            case 0:
                return "com.tplink.tapo.ACTION_ITEM0_CLICK";
            case 1:
                return "com.tplink.tapo.ACTION_ITEM1_CLICK";
            case 2:
                return "com.tplink.tapo.ACTION_ITEM2_CLICK";
            case 3:
                return "com.tplink.tapo.ACTION_ITEM3_CLICK";
            case 4:
                return "com.tplink.tapo.ACTION_ITEM4_CLICK";
            case 5:
                return "com.tplink.tapo.ACTION_ITEM5_CLICK";
            case 6:
                return "com.tplink.tapo.ACTION_ITEM6_CLICK";
            case 7:
                return "com.tplink.tapo.ACTION_ITEM7_CLICK";
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v(int i11) {
        switch (i11) {
            case 0:
                return zc0.d.preset_item_0;
            case 1:
                return zc0.d.preset_item_1;
            case 2:
                return zc0.d.preset_item_2;
            case 3:
                return zc0.d.preset_item_3;
            case 4:
                return zc0.d.preset_item_4;
            case 5:
                return zc0.d.preset_item_5;
            case 6:
                return zc0.d.preset_item_6;
            case 7:
                return zc0.d.preset_item_7;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w(int i11) {
        switch (i11) {
            case 1:
                return zc0.d.preset_item_1_gap;
            case 2:
                return zc0.d.preset_item_2_gap;
            case 3:
                return zc0.d.preset_item_3_gap;
            case 4:
                return zc0.d.preset_item_4_gap;
            case 5:
                return zc0.d.preset_item_5_gap;
            case 6:
                return zc0.d.preset_item_6_gap;
            case 7:
                return zc0.d.preset_item_7_gap;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x(int i11) {
        switch (i11) {
            case 0:
                return zc0.d.preset_item_0_color;
            case 1:
                return zc0.d.preset_item_1_color;
            case 2:
                return zc0.d.preset_item_2_color;
            case 3:
                return zc0.d.preset_item_3_color;
            case 4:
                return zc0.d.preset_item_4_color;
            case 5:
                return zc0.d.preset_item_5_color;
            case 6:
                return zc0.d.preset_item_6_color;
            case 7:
                return zc0.d.preset_item_7_color;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y(int i11) {
        switch (i11) {
            case 0:
                return zc0.d.preset_item_0_text;
            case 1:
                return zc0.d.preset_item_1_text;
            case 2:
                return zc0.d.preset_item_2_text;
            case 3:
                return zc0.d.preset_item_3_text;
            case 4:
                return zc0.d.preset_item_4_text;
            case 5:
                return zc0.d.preset_item_5_text;
            case 6:
                return zc0.d.preset_item_6_text;
            case 7:
                return zc0.d.preset_item_7_text;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int z(int i11) {
        switch (i11) {
            case 0:
                return zc0.d.preset_item_0_predefine;
            case 1:
                return zc0.d.preset_item_1_predefine;
            case 2:
                return zc0.d.preset_item_2_predefine;
            case 3:
                return zc0.d.preset_item_3_predefine;
            case 4:
                return zc0.d.preset_item_4_predefine;
            case 5:
                return zc0.d.preset_item_5_predefine;
            case 6:
                return zc0.d.preset_item_6_predefine;
            case 7:
                return zc0.d.preset_item_7_predefine;
            default:
                return -1;
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        qb0.a.d(f10659b, "onDeleted - " + Arrays.toString(iArr));
        for (int i11 : iArr) {
            ed0.e.i(context, i11);
        }
        super.onDeleted(context, iArr);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        qb0.a.d(f10659b, "intent.getAction()=" + intent.getAction());
        if (intent.getAction() == null) {
        }
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "com.tplink.tapo.ACTION_ON_CLICK":
                C(context, intent, true);
                break;
            case "com.tplink.tapo.ACTION_ITEM0_CLICK":
            case "com.tplink.tapo.ACTION_ITEM5_CLICK":
            case "com.tplink.tapo.ACTION_ITEM1_CLICK":
            case "com.tplink.tapo.ACTION_ITEM6_CLICK":
            case "com.tplink.tapo.ACTION_ITEM2_CLICK":
            case "com.tplink.tapo.ACTION_ITEM7_CLICK":
            case "com.tplink.tapo.ACTION_ITEM3_CLICK":
            case "com.tplink.tapo.ACTION_ITEM4_CLICK":
                D(context, intent);
                break;
            case "com.tplink.tapo.ACTION_CHANGE_PRESET":
                A(context, intent);
                break;
            case "com.tplink.tapo.ACTION_ICON_CLICK":
                ed0.b.g(context);
                break;
            case "com.tplink.tapo.ACTION_OFF_CLICK":
                C(context, intent, false);
                break;
            case "com.tplink.tapo.ACTION_CHECK_NETWORK_CLICK":
                ed0.b.e(context, F(context, intent.getIntExtra("appWidgetId", -1)));
                break;
            case "com.tplink.tapo.ACTION_LOGIN_CLICK":
                ed0.b.f(context);
                break;
            case "com.tplink.kasa.ACTION_STATE_UPDATE":
                B(context, intent);
                break;
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i11 : iArr) {
            a0(context, appWidgetManager, i11, EnumActionState.INITIAL);
            qb0.a.d(f10659b, "onUpdate " + i11);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
    }
}
