package com.tplink.iot.widget.home;

import ae.d;
import ae.f;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.tplink.hellotp.features.device.detail.light.preset.a;
import com.tplink.iot.viewmodel.home.n;
import com.tplink.iot.widget.colorbulb.ColorPointHomeView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.b;
import com.tplink.libbaseui.base.widget.lightstrip.LightingEffectPointView;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.DoNotDisturbSwitchState;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import java.util.List;
import u7.h;

/* JADX INFO: loaded from: classes6.dex */
public class HomeItemInfoView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f63341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f63342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f63343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f63344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f63345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f63346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f63347g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f63348i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f63349k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorPointHomeView f63350o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LightingEffectPointView f63351p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f63352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f63353r;

    public HomeItemInfoView(@NonNull Context context) {
        this(context, null);
    }

    private void b(LightState lightState, BaseALIoTDevice baseALIoTDevice) {
        if (lightState == null || baseALIoTDevice == null) {
            return;
        }
        if (d.e(lightState)) {
            this.f63348i.setVisibility(0);
            this.f63348i.setImageResource(R.mipmap.icon_lighting_effect_scene);
        } else {
            this.f63350o.setVisibility(0);
            this.f63350o.setInnerCircleColor(b.c(baseALIoTDevice.getColorTemp(), baseALIoTDevice.getHue(), baseALIoTDevice.getSaturation()));
        }
    }

    private void c() {
        this.f63346f.setVisibility(0);
        this.f63345e.setVisibility(8);
        this.f63342b.setVisibility(8);
        this.f63347g.setVisibility(8);
        this.f63350o.setVisibility(8);
        this.f63349k.setVisibility(8);
        this.f63348i.setVisibility(8);
        this.f63352q.setVisibility(8);
        this.f63351p.setVisibility(8);
    }

    public void a() {
        this.f63346f.setVisibility(8);
        this.f63342b.setVisibility(8);
        this.f63345e.setVisibility(8);
        this.f63343c.setTextColor(this.f63341a.getResources().getColor(R.color.common_iot_dark_black));
        this.f63344d.setTextColor(this.f63341a.getResources().getColor(R.color.common_iot_light_black));
    }

    public boolean d(BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = false;
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            a();
        } else {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) baseALIoTDevice.getLocalIoTDevice();
            String strC = tr.a.c(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTempUnit());
            List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates() != null ? ioTSubDevice.getTrvStates() : new ArrayList<>();
            if (trvStates.contains(EnumTRVState.SHUTDOWN)) {
                a();
            } else if (trvStates.contains(EnumTRVState.DEVICE_ERROR)) {
                setTwoLineInfo(-1, "", -1, -1, this.f63341a.getString(R.string.trv_device_error));
            } else if (trvStates.contains(EnumTRVState.LOW_BATTERY)) {
                setTwoLineInfo(-1, strC, -1, 2131234048, this.f63341a.getString(R.string.switch_low_battery));
            } else if (trvStates.contains(EnumTRVState.WINDOW_OPEN)) {
                setTwoLineInfo(-1, strC, -1, h.ic_trv_paused, this.f63341a.getString(R.string.trv_paused));
            } else if (tr.a.s(ioTSubDevice)) {
                setTwoLineInfo(-1, strC, 2131234040, -1, this.f63341a.getString(R.string.trv_heating_to_v2, tr.a.e(ioTSubDevice.getTargetTemp(), ioTSubDevice.getTempUnit())));
                z11 = true;
            } else if (tr.a.r(ioTSubDevice)) {
                setTwoLineInfo(-1, strC, -1, 2131234057, this.f63341a.getString(R.string.trv_frost_protection));
            } else {
                setTwoLineInfo(-1, strC, -1, -1, null);
            }
            if (z11) {
                this.f63343c.setTextColor(this.f63341a.getResources().getColor(R.color.white));
                this.f63344d.setTextColor(this.f63341a.getResources().getColor(R.color.loading_progress_background));
            } else {
                this.f63343c.setTextColor(this.f63341a.getResources().getColor(R.color.common_iot_dark_black));
                this.f63344d.setTextColor(this.f63341a.getResources().getColor(R.color.common_iot_light_black));
            }
        }
        return z11;
    }

    public TextView getCenterLineTextView() {
        return this.f63345e;
    }

    public TextView getLine1TextView() {
        return this.f63343c;
    }

    public TextView getLine2TextView() {
        return this.f63344d;
    }

    public void setCenterLineInfo(int i11, @Nullable String str, int i12) {
        this.f63346f.setVisibility(8);
        this.f63345e.setVisibility(0);
        this.f63342b.setVisibility(8);
        Drawable drawable = i11 != -1 ? ResourcesCompat.getDrawable(this.f63341a.getResources(), i11, null) : null;
        Drawable drawable2 = i12 != -1 ? ResourcesCompat.getDrawable(this.f63341a.getResources(), i12, null) : null;
        if (TextUtils.a(str)) {
            this.f63344d.setText("");
        } else {
            this.f63344d.setText(str);
        }
        this.f63344d.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, drawable2, (Drawable) null);
    }

    public void setKasaCameraOrHub(BaseALIoTDevice baseALIoTDevice) {
        DeviceContextImpl deviceContext;
        if (!(baseALIoTDevice instanceof ALKasaDevice) || (deviceContext = ((ALKasaDevice) baseALIoTDevice).getDeviceContext()) == null) {
            return;
        }
        if (!baseALIoTDevice.isKasaCamera()) {
            if (baseALIoTDevice.isKasaHub()) {
                c();
                this.f63349k.setVisibility(0);
                this.f63349k.setTextColor(this.f63341a.getResources().getColor(R.color.common_iot_light_black));
                this.f63349k.setText(n.a(this.f63341a, deviceContext));
                return;
            }
            return;
        }
        if (!n.c(deviceContext)) {
            setTwoLineInfo(2131233691, null, -1, -1, this.f63341a.getString(R.string.video_control_privacy_mode));
            return;
        }
        DeviceState deviceState = deviceContext.getDeviceState();
        if (deviceState instanceof CameraDeviceState) {
            CameraDeviceState cameraDeviceState = (CameraDeviceState) deviceState;
            if (cameraDeviceState.getDoNotDisturbSwitchState() != null && cameraDeviceState.getDoNotDisturbSwitchState() == DoNotDisturbSwitchState.ON) {
                c();
                this.f63349k.setVisibility(0);
                this.f63349k.setTextColor(this.f63341a.getResources().getColor(R.color.common_iot_light_black));
                this.f63349k.setText(this.f63341a.getString(R.string.dnd_device_status_info));
                return;
            }
        }
        String strB = n.b(this.f63341a, deviceContext);
        if (strB != null) {
            setTwoLineInfo(-1, this.f63341a.getString(R.string.home_card_detected), -1, -1, strB);
        }
    }

    public void setKasaDeviceOpen(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALKasaDevice) {
            c();
            ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
            if (!com.tplink.libkasanetwork.bean.a.b(aLKasaDevice)) {
                this.f63349k.setVisibility(8);
                return;
            }
            this.f63349k.setVisibility(0);
            this.f63349k.setText(String.format("%d%%", Integer.valueOf(aLKasaDevice.getBrightness())));
            this.f63349k.setTextColor(this.f63341a.getResources().getColor(R.color.common_white));
        }
    }

    public void setOneLineGroupStatus(GroupBean groupBean) {
        c();
        this.f63350o.setVisibility(8);
    }

    public void setOneLineInfoBulb(BaseALIoTDevice baseALIoTDevice) {
        c();
        this.f63349k.setText(String.format("%d%%", Integer.valueOf(baseALIoTDevice.getBrightness())));
        this.f63349k.setTextColor(this.f63341a.getResources().getColor(R.color.common_white));
        if (!baseALIoTDevice.isTapoLightStrip() || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTLightStripDevice)) {
            if (baseALIoTDevice.isKasaLightStrip()) {
                this.f63349k.setVisibility(0);
                b(f.s(t7.a.d(baseALIoTDevice.getDeviceId())), baseALIoTDevice);
                return;
            }
            if ((!baseALIoTDevice.isTapoBulb() || !so.a.f(baseALIoTDevice.getDeviceIdMD5())) && !baseALIoTDevice.isKasaSupportColorBulb()) {
                this.f63349k.setVisibility(0);
                return;
            }
            if (baseALIoTDevice.isDynamicLightEffectEnable()) {
                this.f63347g.setVisibility(0);
                this.f63347g.setImageResource(R.mipmap.home_item_breath);
                return;
            } else {
                this.f63349k.setVisibility(0);
                this.f63350o.setVisibility(0);
                this.f63350o.setInnerCircleColor(b.c(baseALIoTDevice.getColorTemp(), baseALIoTDevice.getHue(), baseALIoTDevice.getSaturation()));
                return;
            }
        }
        IoTLightStripDevice ioTLightStripDevice = (IoTLightStripDevice) baseALIoTDevice.getLocalIoTDevice();
        this.f63351p.setVisibility(0);
        this.f63351p.setEffectImageId(R.mipmap.icon_lighting_effect_white);
        if (ioTLightStripDevice.isLightingEffectEnabled()) {
            this.f63351p.h(1);
            this.f63349k.setVisibility(0);
            this.f63349k.setText(String.format("%d%%", Integer.valueOf(ioTLightStripDevice.getLightingEffectBrightness())));
        } else if (ioTLightStripDevice.isMusicRhythmEnable() != null && ioTLightStripDevice.isMusicRhythmEnable().booleanValue() && !ioTLightStripDevice.isV1MusicRhythmEnableComponent()) {
            this.f63352q.setVisibility(0);
            this.f63351p.setVisibility(8);
            this.f63352q.setImageResource(ioTLightStripDevice.isDeviceOn() ? R.mipmap.music_rhythm_card_on : R.mipmap.music_rhythm_card_off);
        } else {
            this.f63351p.setColor(jr.b.m(ioTLightStripDevice));
            this.f63351p.h(0);
            this.f63349k.setVisibility(0);
            this.f63352q.setVisibility(4);
        }
    }

    public void setOneLineInfoBulbWhenOff(BaseALIoTDevice baseALIoTDevice) {
        c();
        if (baseALIoTDevice.isTapoLightStrip() && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTLightStripDevice)) {
            IoTLightStripDevice ioTLightStripDevice = (IoTLightStripDevice) baseALIoTDevice.getLocalIoTDevice();
            if (ioTLightStripDevice.isMusicRhythmEnable() == null || !ioTLightStripDevice.isMusicRhythmEnable().booleanValue() || ioTLightStripDevice.isV1MusicRhythmEnableComponent()) {
                return;
            }
            this.f63352q.setVisibility(0);
            this.f63351p.setVisibility(8);
            this.f63352q.setImageResource(ioTLightStripDevice.isDeviceOn() ? R.mipmap.music_rhythm_card_on : R.mipmap.music_rhythm_card_off);
        }
    }

    public void setOneLineInfoPlugOrSwitch(@NonNull BaseALIoTDevice baseALIoTDevice) {
        c();
        boolean z11 = baseALIoTDevice instanceof ALIoTDevice;
        boolean z12 = z11 && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.BRIGHTNESS);
        boolean z13 = z11 && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.FAN_CONTROL);
        if (z12) {
            this.f63349k.setText(String.format("%d%%", Integer.valueOf(baseALIoTDevice.getBrightness())));
            this.f63349k.setTextColor(this.f63341a.getResources().getColor(R.color.common_white));
            this.f63349k.setVisibility(0);
        } else if (z13) {
            this.f63349k.setText(this.f63341a.getString(R.string.speed_level, Integer.valueOf(baseALIoTDevice.getFanSpeedLevel())));
            this.f63349k.setTextColor(this.f63341a.getResources().getColor(R.color.common_white));
            this.f63349k.setVisibility(0);
        }
    }

    public void setTwoLineInfo(@DrawableRes int i11, @Nullable CharSequence charSequence, @DrawableRes int i12, @DrawableRes int i13, @Nullable CharSequence charSequence2) {
        this.f63346f.setVisibility(8);
        this.f63345e.setVisibility(8);
        this.f63342b.setVisibility(0);
        this.f63343c.setVisibility(0);
        this.f63344d.setVisibility(0);
        Drawable drawable = i11 != -1 ? ResourcesCompat.getDrawable(this.f63341a.getResources(), i11, null) : null;
        Drawable drawable2 = i12 != -1 ? ResourcesCompat.getDrawable(this.f63341a.getResources(), i12, null) : null;
        if (TextUtils.a(charSequence)) {
            this.f63343c.setText("");
        } else {
            this.f63343c.setText(charSequence);
        }
        this.f63343c.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, drawable2, (Drawable) null);
        Drawable drawable3 = i13 != -1 ? ResourcesCompat.getDrawable(this.f63341a.getResources(), i13, null) : null;
        if (TextUtils.a(charSequence2)) {
            this.f63344d.setText("");
        } else {
            this.f63344d.setText(charSequence2);
        }
        this.f63344d.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable3, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setTwoLineInfoTextColor(@ColorRes int i11, @ColorRes int i12) {
        this.f63343c.setTextColor(ContextCompat.getColor(this.f63341a, i11));
        this.f63344d.setTextColor(ContextCompat.getColor(this.f63341a, i12));
    }

    public HomeItemInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeItemInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.item_home_card_device_status, (ViewGroup) this, true);
        this.f63341a = context;
        this.f63342b = findViewById(R.id.two_line_layout);
        this.f63343c = (TextView) findViewById(R.id.line1_text);
        this.f63344d = (TextView) findViewById(R.id.line2_text);
        this.f63345e = (TextView) findViewById(R.id.tv_center_line);
        this.f63346f = findViewById(R.id.one_line_layout);
        this.f63347g = (ImageView) findViewById(R.id.iv_light_effect);
        this.f63349k = (TextView) findViewById(R.id.tv_content);
        this.f63350o = (ColorPointHomeView) findViewById(R.id.color_point_view);
        this.f63351p = (LightingEffectPointView) findViewById(R.id.lighting_effect_point_view);
        this.f63352q = (ImageView) findViewById(R.id.music_rhythm_point_view);
        this.f63348i = (ImageView) findViewById(R.id.effect_view);
        this.f63353r = new a();
    }
}
