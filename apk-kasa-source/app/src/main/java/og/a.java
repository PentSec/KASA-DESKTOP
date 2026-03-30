package og;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.p;

/* JADX INFO: compiled from: AlertSoundSettingsUIResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static int a(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_sound_all_sirens_description : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.hub_alert_sound_all_sirens_description : p.camera_kc200_setting_sound_all_sirens_description;
    }

    public static int b(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_disable_siren : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.text_disable : p.camera_kc200_setting_disable_siren;
    }

    public static int c(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_siren_footer_text_new : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.hub_alert_sound_duration_message : p.camera_kc200_setting_siren_footer_text_new;
    }

    public static int d(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_siren_duration : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.hub_alert_sound_duration_title : p.camera_kc200_setting_siren_duration;
    }

    public static int e(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_enable_siren : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.text_enable : p.camera_kc200_setting_enable_siren;
    }

    public static int f(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_siren_detail_new : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.hub_alert_sound_settings_msg : "KC300".equalsIgnoreCase(deviceContext.getModel()) ? p.camera_kc300_setting_siren_detail : p.camera_kc200_setting_siren_detail_new;
    }

    public static int g(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_siren_title : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.hub_alert_sound_settings_title : p.camera_kc200_setting_siren_title;
    }

    public static int h(DeviceContext deviceContext) {
        return deviceContext == null ? p.camera_kc200_setting_siren_volume : DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) ? p.hub_alert_sound_volume_title : p.camera_kc200_setting_siren_volume;
    }
}
