package com.tplink.libtpnetwork.enumerate;

import com.tplinkra.iot.devices.sensor.AbstractSensor;
import com.tplinkra.iot.events.EventConstants;
import eg0.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.h0;
import kotlin.collections.s;
import kotlin.jvm.internal.f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BATHROOM' uses external variables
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
/* JADX INFO: compiled from: EnumSubGCommonAvatarType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumSubGCommonAvatarType;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "", "isCommon", "Z", "()Z", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "Companion", "a", "SENSOR", "SENSOR_T110", "BUTTON", "TRV", "SENSOR_T310", "SENSOR_T300", "SENSOR_T315", "BABY_ROOM", "BALCONY", "BATHROOM", "BEDROOM", "CAT_TREE", "COAT_ROOM", "DINING_ROOM", "DOG_HOUSE", "ENTRANCE", "FIREPLACE", "GARAGE", "GYM", EventConstants.Locations.NAME_HOME, "KITCHEN", "LIVING_ROOM", "OFFICE", "OUTDOOR", "SAFE", "SHOP", "STUDY", "SWIMMING_POOL", "WAREHOUSE", "WINDOW", "HALLWAY", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnumSubGCommonAvatarType {
    public static final EnumSubGCommonAvatarType BATHROOM;
    public static final EnumSubGCommonAvatarType BEDROOM;
    public static final EnumSubGCommonAvatarType CAT_TREE;
    public static final EnumSubGCommonAvatarType COAT_ROOM;
    public static final EnumSubGCommonAvatarType DINING_ROOM;
    public static final EnumSubGCommonAvatarType DOG_HOUSE;
    public static final EnumSubGCommonAvatarType ENTRANCE;
    public static final EnumSubGCommonAvatarType FIREPLACE;
    public static final EnumSubGCommonAvatarType GARAGE;
    public static final EnumSubGCommonAvatarType GYM;
    public static final EnumSubGCommonAvatarType HALLWAY;
    public static final EnumSubGCommonAvatarType HOME;
    public static final EnumSubGCommonAvatarType KITCHEN;
    public static final EnumSubGCommonAvatarType LIVING_ROOM;
    public static final EnumSubGCommonAvatarType OFFICE;
    public static final EnumSubGCommonAvatarType OUTDOOR;
    public static final EnumSubGCommonAvatarType SAFE;
    public static final EnumSubGCommonAvatarType SHOP;
    public static final EnumSubGCommonAvatarType STUDY;
    public static final EnumSubGCommonAvatarType SWIMMING_POOL;
    public static final EnumSubGCommonAvatarType WAREHOUSE;
    public static final EnumSubGCommonAvatarType WINDOW;
    private static final Map<String, EnumSubGCommonAvatarType> mTypeMap;
    private final boolean isCommon;
    private final String value;
    public static final EnumSubGCommonAvatarType SENSOR = new EnumSubGCommonAvatarType("SENSOR", 0, AbstractSensor.MODULE, false);
    public static final EnumSubGCommonAvatarType SENSOR_T110 = new EnumSubGCommonAvatarType("SENSOR_T110", 1, "sensor_t110", false);
    public static final EnumSubGCommonAvatarType BUTTON = new EnumSubGCommonAvatarType("BUTTON", 2, "button", false);
    public static final EnumSubGCommonAvatarType TRV = new EnumSubGCommonAvatarType("TRV", 3, "trv", false);
    public static final EnumSubGCommonAvatarType SENSOR_T310 = new EnumSubGCommonAvatarType("SENSOR_T310", 4, "sensor_t310", false);
    public static final EnumSubGCommonAvatarType SENSOR_T300 = new EnumSubGCommonAvatarType("SENSOR_T300", 5, "sensor_t300", false);
    public static final EnumSubGCommonAvatarType SENSOR_T315 = new EnumSubGCommonAvatarType("SENSOR_T315", 6, "sensor_t315", false);
    public static final EnumSubGCommonAvatarType BABY_ROOM = new EnumSubGCommonAvatarType("BABY_ROOM", 7, "baby_room", false, 2, null);
    public static final EnumSubGCommonAvatarType BALCONY = new EnumSubGCommonAvatarType("BALCONY", 8, "balcony", false, 2, null);
    private static final /* synthetic */ EnumSubGCommonAvatarType[] $VALUES = $values();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumSubGCommonAvatarType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0007J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumSubGCommonAvatarType$a;", "", "", "", "c", "avatar", "Lcom/tplink/libtpnetwork/enumerate/EnumSubGCommonAvatarType;", "a", "", "e", "i", "d", "b", "f", "g", "h", "", "mTypeMap", "Ljava/util/Map;", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final List<String> c() {
            EnumSubGCommonAvatarType[] enumSubGCommonAvatarTypeArrValues = EnumSubGCommonAvatarType.values();
            ArrayList arrayList = new ArrayList();
            for (EnumSubGCommonAvatarType enumSubGCommonAvatarType : enumSubGCommonAvatarTypeArrValues) {
                if (enumSubGCommonAvatarType.getIsCommon()) {
                    arrayList.add(enumSubGCommonAvatarType);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((EnumSubGCommonAvatarType) it.next()).getValue());
            }
            return CollectionsKt___CollectionsKt.q0(arrayList2);
        }

        public final EnumSubGCommonAvatarType a(String avatar) {
            return (EnumSubGCommonAvatarType) EnumSubGCommonAvatarType.mTypeMap.get(avatar);
        }

        public final List<String> b() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.BUTTON.getValue());
            return listC;
        }

        public final List<String> d() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.SENSOR_T110.getValue());
            return listC;
        }

        public final List<String> e() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.SENSOR.getValue());
            return listC;
        }

        public final List<String> f() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.TRV.getValue());
            return listC;
        }

        public final List<String> g() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.SENSOR_T310.getValue());
            return listC;
        }

        public final List<String> h() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.SENSOR_T315.getValue());
            return listC;
        }

        public final List<String> i() {
            List<String> listC = c();
            listC.add(0, EnumSubGCommonAvatarType.SENSOR_T300.getValue());
            return listC;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EnumSubGCommonAvatarType[] $values() {
        return new EnumSubGCommonAvatarType[]{SENSOR, SENSOR_T110, BUTTON, TRV, SENSOR_T310, SENSOR_T300, SENSOR_T315, BABY_ROOM, BALCONY, BATHROOM, BEDROOM, CAT_TREE, COAT_ROOM, DINING_ROOM, DOG_HOUSE, ENTRANCE, FIREPLACE, GARAGE, GYM, HOME, KITCHEN, LIVING_ROOM, OFFICE, OUTDOOR, SAFE, SHOP, STUDY, SWIMMING_POOL, WAREHOUSE, WINDOW, HALLWAY};
    }

    static {
        boolean z11 = false;
        int i11 = 2;
        f fVar = null;
        BATHROOM = new EnumSubGCommonAvatarType("BATHROOM", 9, "bathroom", z11, i11, fVar);
        boolean z12 = false;
        int i12 = 2;
        f fVar2 = null;
        BEDROOM = new EnumSubGCommonAvatarType("BEDROOM", 10, "bedroom", z12, i12, fVar2);
        CAT_TREE = new EnumSubGCommonAvatarType("CAT_TREE", 11, "cat_tree", z11, i11, fVar);
        COAT_ROOM = new EnumSubGCommonAvatarType("COAT_ROOM", 12, "coat_room", z12, i12, fVar2);
        DINING_ROOM = new EnumSubGCommonAvatarType("DINING_ROOM", 13, "dining_room", z11, i11, fVar);
        DOG_HOUSE = new EnumSubGCommonAvatarType("DOG_HOUSE", 14, "dog_house", z12, i12, fVar2);
        ENTRANCE = new EnumSubGCommonAvatarType("ENTRANCE", 15, "entrance", z11, i11, fVar);
        FIREPLACE = new EnumSubGCommonAvatarType("FIREPLACE", 16, "fireplace", z12, i12, fVar2);
        GARAGE = new EnumSubGCommonAvatarType("GARAGE", 17, "garage", z11, i11, fVar);
        GYM = new EnumSubGCommonAvatarType("GYM", 18, "gym", z12, i12, fVar2);
        HOME = new EnumSubGCommonAvatarType(EventConstants.Locations.NAME_HOME, 19, "home", z11, i11, fVar);
        KITCHEN = new EnumSubGCommonAvatarType("KITCHEN", 20, "kitchen", z12, i12, fVar2);
        LIVING_ROOM = new EnumSubGCommonAvatarType("LIVING_ROOM", 21, "living_room", z11, i11, fVar);
        OFFICE = new EnumSubGCommonAvatarType("OFFICE", 22, "office", z12, i12, fVar2);
        OUTDOOR = new EnumSubGCommonAvatarType("OUTDOOR", 23, "outdoor", z11, i11, fVar);
        SAFE = new EnumSubGCommonAvatarType("SAFE", 24, "safe", z12, i12, fVar2);
        SHOP = new EnumSubGCommonAvatarType("SHOP", 25, "shop", z11, i11, fVar);
        STUDY = new EnumSubGCommonAvatarType("STUDY", 26, "study", z12, i12, fVar2);
        SWIMMING_POOL = new EnumSubGCommonAvatarType("SWIMMING_POOL", 27, "swimming_pool", z11, i11, fVar);
        WAREHOUSE = new EnumSubGCommonAvatarType("WAREHOUSE", 28, "warehouse", z12, i12, fVar2);
        WINDOW = new EnumSubGCommonAvatarType("WINDOW", 29, "window", z11, i11, fVar);
        HALLWAY = new EnumSubGCommonAvatarType("HALLWAY", 30, "hallway", z12, i12, fVar2);
        EnumSubGCommonAvatarType[] enumSubGCommonAvatarTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(h0.c(enumSubGCommonAvatarTypeArrValues.length), 16));
        for (EnumSubGCommonAvatarType enumSubGCommonAvatarType : enumSubGCommonAvatarTypeArrValues) {
            linkedHashMap.put(enumSubGCommonAvatarType.value, enumSubGCommonAvatarType);
        }
        mTypeMap = linkedHashMap;
    }

    private EnumSubGCommonAvatarType(String str, int i11, String str2, boolean z11) {
        this.value = str2;
        this.isCommon = z11;
    }

    public static final EnumSubGCommonAvatarType fromString(String str) {
        return INSTANCE.a(str);
    }

    public static final List<String> getButtonAvatarValues() {
        return INSTANCE.b();
    }

    public static final List<String> getContactSensorAvatarValues() {
        return INSTANCE.d();
    }

    public static final List<String> getMotionSensorAvatarValues() {
        return INSTANCE.e();
    }

    public static final List<String> getTRVAvatarValues() {
        return INSTANCE.f();
    }

    public static final List<String> getTempHmdtSensorT310AvatarValues() {
        return INSTANCE.g();
    }

    public static final List<String> getTempHmdtSensorT315AvatarValues() {
        return INSTANCE.h();
    }

    public static final List<String> getWaterLeakSensorAvatarValues() {
        return INSTANCE.i();
    }

    public static EnumSubGCommonAvatarType valueOf(String str) {
        return (EnumSubGCommonAvatarType) Enum.valueOf(EnumSubGCommonAvatarType.class, str);
    }

    public static EnumSubGCommonAvatarType[] values() {
        return (EnumSubGCommonAvatarType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: isCommon, reason: from getter */
    public final boolean getIsCommon() {
        return this.isCommon;
    }

    /* synthetic */ EnumSubGCommonAvatarType(String str, int i11, String str2, boolean z11, int i12, f fVar) {
        this(str, i11, str2, (i12 & 2) != 0 ? true : z11);
    }
}
