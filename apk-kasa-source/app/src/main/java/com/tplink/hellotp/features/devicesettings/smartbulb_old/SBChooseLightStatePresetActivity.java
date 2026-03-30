package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.tplink.common.l;
import com.tplink.hellotp.model.LightPreferredState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.LBChooseLightStateActivity;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SBChooseLightStatePresetActivity extends LBChooseLightStateActivity {
    private static final String Y = "SBChooseLightStatePresetActivity";
    private SmartBulb P;
    private int Q;
    private SmartBulb.ColorCapacity W;
    private LightPreferredState X;

    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            SBChooseLightStatePresetActivity.this.P.setLightPreferredStateAtIndex(SBChooseLightStatePresetActivity.this.X);
            DeviceContext deviceContextC = ((LBChooseLightStateActivity) SBChooseLightStatePresetActivity.this).f71715f.c();
            if (deviceContextC != null && deviceContextC.getDeviceState() != null) {
                try {
                    LightDeviceState lightDeviceState = (LightDeviceState) deviceContextC.getDeviceState();
                    LightState lightStateC = ae.b.c(SBChooseLightStatePresetActivity.this.X);
                    if (lightDeviceState.getPreferredState() != null && lightStateC.getIndex() != null) {
                        lightDeviceState.getPreferredState().set(lightStateC.getIndex().intValue(), lightStateC);
                    }
                } catch (ClassCastException | IndexOutOfBoundsException e11) {
                    r.b(SBChooseLightStatePresetActivity.Y, Log.getStackTraceString(e11));
                }
            }
            SBChooseLightStatePresetActivity.this.fh("LBChooseLightStatePresetActivity.TAG_PROGRESS_FRAGMENT");
            SBChooseLightStatePresetActivity.this.finish();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(SBChooseLightStatePresetActivity.Y, "Set preferred state failed: " + iOTResponse.getMsg());
            SBChooseLightStatePresetActivity.this.fh("LBChooseLightStatePresetActivity.TAG_PROGRESS_FRAGMENT");
            SBChooseLightStatePresetActivity.this.wh(p.lb_set_preset_fail);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(SBChooseLightStatePresetActivity.Y, "Set preferred state failed: " + iOTResponse.getMsg());
            SBChooseLightStatePresetActivity.this.fh("LBChooseLightStatePresetActivity.TAG_PROGRESS_FRAGMENT");
            SBChooseLightStatePresetActivity.this.wh(p.lb_set_preset_fail);
        }
    }

    private void vh() {
        if (!this.P.isOnline()) {
            r.a(Y, "!mDevice.isOnline()");
            wh(p.error_device_offline);
            return;
        }
        nh(getString(p.toast_waiting), "LBChooseLightStatePresetActivity.TAG_PROGRESS_FRAGMENT");
        com.tplink.hellotp.model.LightState lightStatePh = ph();
        this.X = new LightPreferredState(this.Q, lightStatePh.getHue(), lightStatePh.getSaturation(), lightStatePh.getBrightness(), lightStatePh.getColorTemp());
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(zd0.a.r()), this.P.getDeviceContext());
        SetPreferredStateRequest setPreferredStateRequest = new SetPreferredStateRequest();
        LightState lightState = new LightState();
        setPreferredStateRequest.setLightState(lightState);
        lightState.setIndex(Integer.valueOf(this.X.getIndex()));
        lightState.setHue(Integer.valueOf(this.X.getHue()));
        lightState.setSaturation(Integer.valueOf(this.X.getSaturation()));
        lightState.setBrightness(Integer.valueOf(this.X.getBrightness()));
        if (this.W == SmartBulb.ColorCapacity.DIMMABLE) {
            this.X.colorTemp = cn.f.f2111v.intValue();
        }
        lightState.setColorTemperature(Integer.valueOf(this.X.getColorTemp()));
        new com.tplinkra.light.lball.SmartBulb(MessageBrokerFactory.getDefaultMessageBroker()).invoke(new IOTRequest(iOTContextB, setPreferredStateRequest), new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh(int i11) {
        l.b(this, getString(i11));
    }

    public static void xh(Activity activity, String str, LightPreferredState lightPreferredState, SmartBulb.ColorCapacity colorCapacity, int i11) {
        Intent intent = new Intent(activity, (Class<?>) SBChooseLightStatePresetActivity.class);
        intent.putExtra("LBChooseLightStateActivity.EXTRA_SAVE_BTN_TITLE", activity.getString(p.button_save).toUpperCase());
        intent.putExtra("LBChooseLightStateActivity.EXTRA_TITLE", activity.getString(p.text_edit) + SSLClient.WHITE_SPACE + lightPreferredState.getIndexName(activity));
        intent.putExtra("LBChooseLightStateActivity.EXTRA_CAPACITY", colorCapacity);
        intent.putExtra("LBChooseLightStateActivity.EXTRA_LIGHTSTATE", new com.tplink.hellotp.model.LightState("normal", 1, lightPreferredState.getHue(), lightPreferredState.getSaturation(), lightPreferredState.getBrightness(), lightPreferredState.getColorTemp()));
        intent.putExtra("LBChooseLightStatePresetActivity.EXTRA_PRESET_INDEX", i11);
        intent.putExtra("LBChooseLightStatePresetActivity.EXTRA_DEVICE_ID", str);
        activity.startActivityForResult(intent, 1);
    }

    @Override // com.tplink.smarthome.LBChooseLightStateActivity, com.tplink.smarthome.BaseActivity
    public void handleClick(View view) {
        if (view.getId() == u7.i.lb_choose_light_state_color_save_btn) {
            vh();
        } else {
            super.handleClick(view);
        }
    }

    @Override // com.tplink.smarthome.LBChooseLightStateActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.P = (SmartBulb) this.f71715f.b();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.Q = extras.getInt("LBChooseLightStatePresetActivity.EXTRA_PRESET_INDEX");
            this.W = (SmartBulb.ColorCapacity) extras.getSerializable("LBChooseLightStateActivity.EXTRA_CAPACITY");
        }
    }
}
