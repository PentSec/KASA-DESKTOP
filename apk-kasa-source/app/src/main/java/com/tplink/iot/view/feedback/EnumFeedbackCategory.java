package com.tplink.iot.view.feedback;

import com.tplink.libutility.enumerate.EnumDeviceType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'KASA_PLUG' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: EnumFeedbackCategory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "deviceType", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "()Lcom/tplink/libutility/enumerate/EnumDeviceType;", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILcom/tplink/libutility/enumerate/EnumDeviceType;Ljava/lang/String;)V", "Companion", "a", "CAMERA", "DOORBELL", "KASA_CAMERA", "PLUG", "KASA_PLUG", "BULB", "KASA_BULB", "LIGHT_STRIP", "KASA_LIGHT_STRIP", "HUB", "KASA_HUB", "SENSOR", "SWITCH", "KASA_SWITCH", "THERMOSTAT", "ROBOVAC", "OTHER", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnumFeedbackCategory {
    private static final /* synthetic */ EnumFeedbackCategory[] $VALUES;
    public static final EnumFeedbackCategory BULB;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final EnumFeedbackCategory HUB;
    public static final EnumFeedbackCategory KASA_BULB;
    public static final EnumFeedbackCategory KASA_HUB;
    public static final EnumFeedbackCategory KASA_LIGHT_STRIP;
    public static final EnumFeedbackCategory KASA_PLUG;
    public static final EnumFeedbackCategory KASA_SWITCH;
    public static final EnumFeedbackCategory LIGHT_STRIP;
    public static final EnumFeedbackCategory OTHER;
    public static final EnumFeedbackCategory ROBOVAC;
    public static final EnumFeedbackCategory SENSOR;
    public static final EnumFeedbackCategory SWITCH;
    public static final EnumFeedbackCategory THERMOSTAT;
    private final EnumDeviceType deviceType;
    private final String value;
    public static final EnumFeedbackCategory CAMERA = new EnumFeedbackCategory("CAMERA", 0, EnumDeviceType.TAPO_CAMERA, null, 2, null);
    public static final EnumFeedbackCategory DOORBELL = new EnumFeedbackCategory("DOORBELL", 1, EnumDeviceType.TAPO_DOORBELL, "FEEDBACK.DOORBELL");
    public static final EnumFeedbackCategory KASA_CAMERA = new EnumFeedbackCategory("KASA_CAMERA", 2, EnumDeviceType.KASA_CAMERA, null, 2, null);
    public static final EnumFeedbackCategory PLUG = new EnumFeedbackCategory("PLUG", 3, EnumDeviceType.TAPO_PLUG, null, 2, null);

    /* JADX INFO: renamed from: com.tplink.iot.view.feedback.EnumFeedbackCategory$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumFeedbackCategory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/feedback/EnumFeedbackCategory$a;", "", "", "category", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "a", "deviceType", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumFeedbackCategory a(String category) {
            for (EnumFeedbackCategory enumFeedbackCategory : EnumFeedbackCategory.values()) {
                if (j.c(enumFeedbackCategory.getValue(), category)) {
                    return enumFeedbackCategory;
                }
            }
            return EnumFeedbackCategory.OTHER;
        }

        public final EnumFeedbackCategory b(String deviceType) {
            EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(deviceType);
            j.g(enumDeviceTypeFromType, "fromType(deviceType)");
            for (EnumFeedbackCategory enumFeedbackCategory : EnumFeedbackCategory.values()) {
                if (enumFeedbackCategory.getDeviceType() == enumDeviceTypeFromType) {
                    return enumFeedbackCategory;
                }
            }
            return EnumFeedbackCategory.OTHER;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EnumFeedbackCategory[] $values() {
        return new EnumFeedbackCategory[]{CAMERA, DOORBELL, KASA_CAMERA, PLUG, KASA_PLUG, BULB, KASA_BULB, LIGHT_STRIP, KASA_LIGHT_STRIP, HUB, KASA_HUB, SENSOR, SWITCH, KASA_SWITCH, THERMOSTAT, ROBOVAC, OTHER};
    }

    static {
        EnumDeviceType enumDeviceType = EnumDeviceType.KASA_PLUG;
        int i11 = 2;
        f fVar = null;
        KASA_PLUG = new EnumFeedbackCategory("KASA_PLUG", 4, enumDeviceType, null, i11, fVar);
        EnumDeviceType enumDeviceType2 = EnumDeviceType.TAPO_BULB;
        String str = null;
        int i12 = 2;
        f fVar2 = null;
        BULB = new EnumFeedbackCategory("BULB", 5, enumDeviceType2, str, i12, fVar2);
        EnumDeviceType enumDeviceType3 = EnumDeviceType.KASA_BULB;
        KASA_BULB = new EnumFeedbackCategory("KASA_BULB", 6, enumDeviceType3, null, 2, null);
        LIGHT_STRIP = new EnumFeedbackCategory("LIGHT_STRIP", 7, enumDeviceType2, "FEEDBACK.LIGHT_STRIP");
        KASA_LIGHT_STRIP = new EnumFeedbackCategory("KASA_LIGHT_STRIP", 8, enumDeviceType3, "FEEDBACK.KASA_LIGHT_STRIP");
        HUB = new EnumFeedbackCategory("HUB", 9, EnumDeviceType.TAPO_HUB, str, i12, fVar2);
        KASA_HUB = new EnumFeedbackCategory("KASA_HUB", 10, EnumDeviceType.KASA_HUB, null, i11, fVar);
        SENSOR = new EnumFeedbackCategory("SENSOR", 11, EnumDeviceType.TAPO_SENSOR, "FEEDBACK.SENSOR");
        SWITCH = new EnumFeedbackCategory("SWITCH", 12, EnumDeviceType.TAPO_SWITCH, str, i12, fVar2);
        KASA_SWITCH = new EnumFeedbackCategory("KASA_SWITCH", 13, enumDeviceType, "FEEDBACK.KASA_SWITCH");
        THERMOSTAT = new EnumFeedbackCategory("THERMOSTAT", 14, EnumDeviceType.TAPO_ENERGY, "FEEDBACK.THERMOSTAT");
        ROBOVAC = new EnumFeedbackCategory("ROBOVAC", 15, EnumDeviceType.ROBOVAC, null, 2, null);
        OTHER = new EnumFeedbackCategory("OTHER", 16, EnumDeviceType.UNKNOWN, null, 2, null);
        $VALUES = $values();
        INSTANCE = new Companion(null);
    }

    private EnumFeedbackCategory(String str, int i11, EnumDeviceType enumDeviceType, String str2) {
        this.deviceType = enumDeviceType;
        this.value = str2;
    }

    public static final EnumFeedbackCategory fromCategory(String str) {
        return INSTANCE.a(str);
    }

    public static final EnumFeedbackCategory fromDeviceType(String str) {
        return INSTANCE.b(str);
    }

    public static EnumFeedbackCategory valueOf(String str) {
        return (EnumFeedbackCategory) Enum.valueOf(EnumFeedbackCategory.class, str);
    }

    public static EnumFeedbackCategory[] values() {
        return (EnumFeedbackCategory[]) $VALUES.clone();
    }

    public final EnumDeviceType getDeviceType() {
        return this.deviceType;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ EnumFeedbackCategory(String str, int i11, EnumDeviceType enumDeviceType, String str2, int i12, f fVar) {
        if ((i12 & 2) != 0) {
            str2 = enumDeviceType.getDeviceType();
            j.g(str2, "deviceType.deviceType");
        }
        this(str, i11, enumDeviceType, str2);
    }
}
