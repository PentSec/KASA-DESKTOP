package nd;

import com.tplink.common.h;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.common.PresetupValidationStep;
import com.tplink.hellotp.features.device.region.DeviceRegionResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.libbaseui.kasa.KasaDeviceOnboardingType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.networks.ExternalNetwork;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.n0;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: AddDeviceUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lnd/a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<PresetupValidationStep> f83294b = r.l(PresetupValidationStep.ACCOUNT_VALIDATION, PresetupValidationStep.WIFI_CONNECTIVITY_VALIDATION, PresetupValidationStep.INTERNET_CONNECTIVITY_VALIDATION, PresetupValidationStep.LEGAL_UPDATES_VALIDATION);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<AddDeviceViewType> f83295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<AddDeviceViewType> f83296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<AddDeviceViewType> f83297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<AddDeviceViewType> f83298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<AddDeviceViewType> f83299g;

    /* JADX INFO: renamed from: nd.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AddDeviceUtils.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001c¨\u0006#"}, d2 = {"Lnd/a$a;", "", "", "e", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "h", "d", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "g", "c", "Lcom/tplinkra/iot/networks/ExternalNetwork;", "i", "", "deviceType", "a", "", "Lcom/tplink/hellotp/features/device/deviceavailability/common/PresetupValidationStep;", "preSetupValidationFlow", "Ljava/util/List;", "b", "()Ljava/util/List;", "JP", "Ljava/lang/String;", "", "accountLinkingEligibleList", "Ljava/util/Set;", "internetConnectivityRequiredList", "legalConsentRequiredList", "pseCertificationRequiredList", "wifiConnectionNotRequiredList", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: nd.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AddDeviceUtils.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0621a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f83300a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f83301b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final /* synthetic */ int[] f83302c;

            static {
                int[] iArr = new int[DeviceType.values().length];
                try {
                    iArr[DeviceType.SMART_BULB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DeviceType.SMART_PLUG_MINI.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f83300a = iArr;
                int[] iArr2 = new int[AddDeviceViewType.values().length];
                try {
                    iArr2[AddDeviceViewType.AMAZON_ALEXA.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                f83301b = iArr2;
                int[] iArr3 = new int[KasaDeviceOnboardingType.values().length];
                try {
                    iArr3[KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP125.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr3[KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr3[KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                f83302c = iArr3;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final boolean e() {
            return t.r(h.c(), "ja", true);
        }

        public final AddDeviceViewType a(String deviceType) {
            j.h(deviceType, "deviceType");
            KasaDeviceOnboardingType kasaDeviceOnboardingTypeFromValue = KasaDeviceOnboardingType.fromValue(deviceType);
            if (kasaDeviceOnboardingTypeFromValue == null) {
                return null;
            }
            int i11 = C0621a.f83302c[kasaDeviceOnboardingTypeFromValue.ordinal()];
            if (i11 == 1) {
                return AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125;
            }
            if (i11 == 2) {
                return AddDeviceViewType.DEVICE_SMART_SWITCH;
            }
            if (i11 != 3) {
                return null;
            }
            return AddDeviceViewType.DEVICE_SMART_DIMMER_HS220;
        }

        public final List<PresetupValidationStep> b() {
            return a.f83294b;
        }

        public final boolean c(AddDeviceViewType addDeviceViewType) {
            j.h(addDeviceViewType, "addDeviceViewType");
            return a.f83299g.contains(addDeviceViewType);
        }

        public final boolean d(AddDeviceViewType addDeviceViewType) {
            j.h(addDeviceViewType, "addDeviceViewType");
            return a.f83297e.contains(addDeviceViewType);
        }

        public final boolean f(AddDeviceViewType addDeviceViewType) {
            j.h(addDeviceViewType, "addDeviceViewType");
            return a.f83295c.contains(addDeviceViewType) && e();
        }

        public final boolean g(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            int i11 = C0621a.f83300a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
            return (i11 == 1 || i11 == 2) && DeviceRegionResolver.isRegionMatch(deviceContext, "JP");
        }

        public final boolean h(AddDeviceViewType addDeviceViewType) {
            j.h(addDeviceViewType, "addDeviceViewType");
            return !a.f83296d.contains(addDeviceViewType);
        }

        public final ExternalNetwork i(AddDeviceViewType addDeviceViewType) {
            j.h(addDeviceViewType, "addDeviceViewType");
            return C0621a.f83301b[addDeviceViewType.ordinal()] == 1 ? ExternalNetwork.amazon : ExternalNetwork.tplink;
        }

        private Companion() {
        }
    }

    static {
        AddDeviceViewType addDeviceViewType = AddDeviceViewType.DEVICE_SMART_BULB;
        AddDeviceViewType addDeviceViewType2 = AddDeviceViewType.DEVICE_SMART_PLUG_MINI;
        AddDeviceViewType addDeviceViewType3 = AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125;
        f83295c = n0.e(addDeviceViewType, addDeviceViewType2, addDeviceViewType3);
        AddDeviceViewType addDeviceViewType4 = AddDeviceViewType.AMAZON_ALEXA;
        AddDeviceViewType addDeviceViewType5 = AddDeviceViewType.GOOGLE_ASSISTANT;
        f83296d = n0.e(AddDeviceViewType.DEVICE_SMART_ROUTER, addDeviceViewType4, addDeviceViewType5, AddDeviceViewType.DEVICE_IFTTT, AddDeviceViewType.SAMSUNG_SMARTTHINGS, AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE100, AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE110);
        AddDeviceViewType addDeviceViewType6 = AddDeviceViewType.DEVICE_CAMERA_HUB;
        AddDeviceViewType addDeviceViewType7 = AddDeviceViewType.DEVICE_CAMERA_HUB_LITE;
        AddDeviceViewType addDeviceViewType8 = AddDeviceViewType.DEVICE_IP_CAMERA;
        AddDeviceViewType addDeviceViewType9 = AddDeviceViewType.DEVICE_OUTDOOR_CAMERA;
        AddDeviceViewType addDeviceViewType10 = AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS;
        AddDeviceViewType addDeviceViewType11 = AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA;
        AddDeviceViewType addDeviceViewType12 = AddDeviceViewType.DEVICE_SPOT_CAMERA;
        f83297e = n0.e(addDeviceViewType6, addDeviceViewType7, addDeviceViewType8, addDeviceViewType9, addDeviceViewType10, addDeviceViewType11, addDeviceViewType12, AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES, AddDeviceViewType.DEVICE_SMART_DIMMER_HS220, AddDeviceViewType.DEVICE_SMART_DIMMER_KS230, AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M, AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET, AddDeviceViewType.DEVICE_SMART_POWER_STRIP, AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET, AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET, AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A, AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG, addDeviceViewType2, addDeviceViewType3, AddDeviceViewType.DEVICE_SMART_SWITCH, AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR, AddDeviceViewType.DEViCE_SMART_SWITCH_KS200, AddDeviceViewType.DEViCE_SMART_DIMMER_KS220, AddDeviceViewType.DEVICE_SMART_PLUG, AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES, addDeviceViewType, AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES, AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES, AddDeviceViewType.DEVICE_LIGHT_STRIP, AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES, AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES, addDeviceViewType4, addDeviceViewType5);
        f83298f = n0.e(addDeviceViewType6, addDeviceViewType7, addDeviceViewType8, addDeviceViewType9, addDeviceViewType10, addDeviceViewType11, addDeviceViewType12);
        f83299g = n0.e(addDeviceViewType4, addDeviceViewType5);
    }
}
