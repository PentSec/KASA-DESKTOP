package c30;

import androidx.annotation.NonNull;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libutility.enumerate.EnumDeviceType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTDeviceRepositoryUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007J\u0012\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007J\u0012\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u000f\u001a\u00020\r2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007J\u0012\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0003J\u0012\u0010\u0012\u001a\u00020\u00102\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0003J\u0012\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0003J\u0012\u0010\u0015\u001a\u00020\u00132\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0003¨\u0006\u0018"}, d2 = {"Lc30/b;", "", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "h", "", "deviceIdMD5", "i", "j", "k", "Lcom/tplink/libtapoiotapi/repository/parent/AbstractThingRepository;", "c", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "a", "b", "Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "f", "g", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "d", "e", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1621a = new b();

    /* JADX INFO: compiled from: IoTDeviceRepositoryUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1622a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumDeviceType.TAPO_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumDeviceType.TAPO_SENSOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumDeviceType.TAPO_ENERGY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumDeviceType.TAPO_CAMERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumDeviceType.ROBOVAC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumDeviceType.KASA_CAMERA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumDeviceType.KASA_BULB.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumDeviceType.KASA_PLUG.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumDeviceType.KASA_HUB.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumDeviceType.KASA_RANGE_EXTENDER.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumDeviceType.KASA_RE_PLUG.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumDeviceType.KASA_SMART_ROUTER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumDeviceType.UNKNOWN.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f1622a = iArr;
        }
    }

    private b() {
    }

    public static final AbstractSubThingRepository a(@NonNull ThingContext thingContext) {
        j.h(thingContext, "thingContext");
        ThingBaseRepository thingBaseRepositoryH = h(thingContext);
        AbstractSubThingRepository abstractSubThingRepository = thingBaseRepositoryH instanceof AbstractSubThingRepository ? (AbstractSubThingRepository) thingBaseRepositoryH : null;
        return abstractSubThingRepository == null ? d(thingContext) : abstractSubThingRepository;
    }

    public static final AbstractSubThingRepository b(@NonNull String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        ThingBaseRepository thingBaseRepositoryI = i(deviceIdMD5);
        AbstractSubThingRepository abstractSubThingRepository = thingBaseRepositoryI instanceof AbstractSubThingRepository ? (AbstractSubThingRepository) thingBaseRepositoryI : null;
        return abstractSubThingRepository == null ? e(deviceIdMD5) : abstractSubThingRepository;
    }

    public static final AbstractThingRepository c(@NonNull String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        ThingBaseRepository thingBaseRepositoryI = i(deviceIdMD5);
        AbstractThingRepository abstractThingRepository = thingBaseRepositoryI instanceof AbstractThingRepository ? (AbstractThingRepository) thingBaseRepositoryI : null;
        return abstractThingRepository == null ? g(deviceIdMD5) : abstractThingRepository;
    }

    private static final SensorRepository d(@NonNull ThingContext thingContext) {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = d.c(thingContext, SensorRepository.class);
        j.g(bVarC, "create(thingContext, SensorRepository::class.java)");
        return (SensorRepository) bVarC;
    }

    private static final SensorRepository e(@NonNull String deviceIdMD5) {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = d.h(deviceIdMD5, SensorRepository.class);
        j.g(bVarH, "createThing(deviceIdMD5,…orRepository::class.java)");
        return (SensorRepository) bVarH;
    }

    private static final PlugRepository f(@NonNull ThingContext thingContext) {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = d.c(thingContext, PlugRepository.class);
        j.g(bVarC, "create(thingContext, PlugRepository::class.java)");
        return (PlugRepository) bVarC;
    }

    private static final PlugRepository g(@NonNull String deviceIdMD5) {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = d.h(deviceIdMD5, PlugRepository.class);
        j.g(bVarH, "createThing(deviceIdMD5,…ugRepository::class.java)");
        return (PlugRepository) bVarH;
    }

    public static final ThingBaseRepository h(@NonNull ThingContext thingContext) {
        AbstractThingRepository abstractThingRepository;
        j.h(thingContext, "thingContext");
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        EnumDeviceType enumDeviceType = ioTDevice != null ? ioTDevice.getEnumDeviceType() : null;
        if (enumDeviceType == null) {
            enumDeviceType = EnumDeviceType.UNKNOWN;
        }
        switch (a.f1622a[enumDeviceType.ordinal()]) {
            case 1:
            case 2:
                abstractThingRepository = !(ioTDevice != null && ioTDevice.isTapoPowerStrip()) ? !(ioTDevice != null && ioTDevice.isTapoDimmerPlug()) ? (AbstractThingRepository) d.c(thingContext, PlugRepository.class) : (AbstractThingRepository) d.c(thingContext, DimmerPlugRepository.class) : (AbstractThingRepository) d.c(thingContext, PowerStripRepository.class);
                break;
            case 3:
                abstractThingRepository = !(ioTDevice != null && ioTDevice.isTapoLightStrip()) ? !(ioTDevice != null && ioTDevice.isTapoPowerStrip()) ? (AbstractThingRepository) d.c(thingContext, BulbRepository.class) : (AbstractThingRepository) d.c(thingContext, PowerStripRepository.class) : (AbstractThingRepository) d.c(thingContext, LightStripRepository.class);
                break;
            case 4:
            case 5:
                return (ThingBaseRepository) d.c(thingContext, HubRepository.class);
            case 6:
            case 7:
                if (ioTDevice != null && ioTDevice.isTapoSwitchStrip()) {
                    return (ThingBaseRepository) d.c(thingContext, SwitchStripRepository.class);
                }
                return ioTDevice != null && ioTDevice.isWiFiSwitchDevice() ? (ThingBaseRepository) d.c(thingContext, WiFiSwitchRepository.class) : (ThingBaseRepository) d.c(thingContext, SwitchRepository.class);
            case 8:
                return (ThingBaseRepository) d.c(thingContext, SensorRepository.class);
            case 9:
            case 10:
                return (ThingBaseRepository) d.c(thingContext, TRVRepository.class);
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return abstractThingRepository;
    }

    public static final ThingBaseRepository i(@NonNull String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        ThingContext thingContextM1 = TPIoTClientManager.M1(deviceIdMD5);
        j.g(thingContextM1, "getThingContext(deviceIdMD5)");
        return h(thingContextM1);
    }

    public static final ThingBaseRepository j(@NonNull ThingContext thingContext) {
        j.h(thingContext, "thingContext");
        ThingBaseRepository thingBaseRepositoryH = h(thingContext);
        return thingBaseRepositoryH == null ? f(thingContext) : thingBaseRepositoryH;
    }

    public static final ThingBaseRepository k(@NonNull String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        ThingBaseRepository thingBaseRepositoryI = i(deviceIdMD5);
        return thingBaseRepositoryI == null ? g(deviceIdMD5) : thingBaseRepositoryI;
    }
}
