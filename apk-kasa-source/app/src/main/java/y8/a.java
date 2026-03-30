package y8;

import com.tplink.hellotp.data.lightingeffects.versionconfig.LightingEffectsVersionUpdateEnum;
import com.tplink.hellotp.data.lightingeffects.versionconfig.model.FirmwareVersion;
import com.tplink.hellotp.data.lightingeffects.versionconfig.model.LightingEffectConfigDevice;
import com.tplink.hellotp.data.lightingeffects.versionconfig.model.LightingEffectsVersionConfig;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import nb.c;

/* JADX INFO: compiled from: LightingEffectsVersionConfigUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ly8/a;", "", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f93176b;

    /* JADX INFO: renamed from: y8.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: LightingEffectsVersionConfigUtils.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Ly8/a$a;", "", "", "cloudLightingEffectVersion", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectsVersionConfig;", "lightingEffectsVersionConfig", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "c", "appLightingEffectVersion", "b", "appEffectVersion", "cloudEffectVersion", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/LightingEffectsVersionUpdateEnum;", "d", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectsVersionConfig;ILjava/lang/Integer;)Lcom/tplink/hellotp/data/lightingeffects/versionconfig/LightingEffectsVersionUpdateEnum;", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final boolean b(int cloudLightingEffectVersion, int appLightingEffectVersion) {
            return appLightingEffectVersion < cloudLightingEffectVersion;
        }

        private final boolean c(int cloudLightingEffectVersion, LightingEffectsVersionConfig lightingEffectsVersionConfig, DeviceContext deviceContext) {
            String version;
            if (lightingEffectsVersionConfig == null) {
                return false;
            }
            String model = deviceContext.getModel();
            String hardwareVersion = deviceContext.getHardwareVersion();
            List<LightingEffectConfigDevice> devices = lightingEffectsVersionConfig.getDevices();
            if (devices == null || devices.isEmpty()) {
                r.a(a(), "No restrictions");
                return false;
            }
            for (LightingEffectConfigDevice lightingEffectConfigDevice : devices) {
                if (j.c(lightingEffectConfigDevice.getModel(), model) && (j.c(lightingEffectConfigDevice.getHardwareVersion(), hardwareVersion) || j.c(lightingEffectConfigDevice.getHardwareVersion(), "*"))) {
                    List<FirmwareVersion> firmwareVersion = lightingEffectConfigDevice.getFirmwareVersion();
                    if (firmwareVersion == null || firmwareVersion.isEmpty()) {
                        break;
                    }
                    Iterator<FirmwareVersion> it = firmwareVersion.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            version = null;
                            break;
                        }
                        FirmwareVersion next = it.next();
                        if (next.getEffectVersion() != null && cloudLightingEffectVersion >= next.getEffectVersion().intValue()) {
                            version = next.getVersion();
                            break;
                        }
                    }
                    if (c.c(deviceContext, version)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final String a() {
            return a.f93176b;
        }

        public final LightingEffectsVersionUpdateEnum d(DeviceContext deviceContext, LightingEffectsVersionConfig lightingEffectsVersionConfig, int appEffectVersion, Integer cloudEffectVersion) {
            j.h(deviceContext, "deviceContext");
            if (cloudEffectVersion == null) {
                return LightingEffectsVersionUpdateEnum.UP_TO_DATE;
            }
            cloudEffectVersion.intValue();
            boolean zB = b(cloudEffectVersion.intValue(), appEffectVersion);
            boolean zC = c(cloudEffectVersion.intValue(), lightingEffectsVersionConfig, deviceContext);
            return (zC && zB) ? LightingEffectsVersionUpdateEnum.UPDATE_APP_AND_FIRMWARE : zB ? LightingEffectsVersionUpdateEnum.UPDATE_APP : zC ? LightingEffectsVersionUpdateEnum.UPDATE_FIRMWARE : LightingEffectsVersionUpdateEnum.UP_TO_DATE;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = a.class.getSimpleName();
        j.g(simpleName, "LightingEffectsVersionCo…ls::class.java.simpleName");
        f93176b = simpleName;
    }
}
