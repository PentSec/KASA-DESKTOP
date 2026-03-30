package com.tplink.libtpnetwork.enumerate;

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
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'TABLE_LAMP_3' uses external variables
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
/* JADX INFO: compiled from: EnumSwitchAvatarType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/¨\u00060"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumSwitchAvatarType;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "", "isCommon", "Z", "()Z", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "Companion", "a", "SWITCH_S220", "SWITCH_S210", "SWITCH_S500", "SWITCH_S500D", "SWITCH_KS240", "SWITCH_HS200", "SWITCH_HS220", "TABLE_LAMP_1", "TABLE_LAMP_2", "TABLE_LAMP_3", "TABLE_LAMP_4", "TABLE_LAMP_5", "HANG_LAMP_1", "HANG_LAMP_2", "HANG_LAMP_3", "FLOOR_LAMP_1", "FLOOR_LAMP_2", "FLOOR_LAMP_3", "FAN", "TABLE_LAMP", "CEILING_LAMP", "TAPE_LIGHTS", "WALL_LAMP", "SOUND", "RADIO", "HUMIDIFIER", "KETTLE", "COFFEE_MAKER", "JUICER", "EGG_BOILER", "BREAD_MAKER", "HOUSE", "CEILING_FAN", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnumSwitchAvatarType {
    public static final EnumSwitchAvatarType FAN;
    public static final EnumSwitchAvatarType FLOOR_LAMP_1;
    public static final EnumSwitchAvatarType FLOOR_LAMP_2;
    public static final EnumSwitchAvatarType FLOOR_LAMP_3;
    public static final EnumSwitchAvatarType HANG_LAMP_1;
    public static final EnumSwitchAvatarType HANG_LAMP_2;
    public static final EnumSwitchAvatarType HANG_LAMP_3;
    public static final EnumSwitchAvatarType TABLE_LAMP_3;
    public static final EnumSwitchAvatarType TABLE_LAMP_4;
    public static final EnumSwitchAvatarType TABLE_LAMP_5;
    private static final Map<String, EnumSwitchAvatarType> mTypeMap;
    private final boolean isCommon;
    private final String value;
    public static final EnumSwitchAvatarType SWITCH_S220 = new EnumSwitchAvatarType("SWITCH_S220", 0, "switch", false);
    public static final EnumSwitchAvatarType SWITCH_S210 = new EnumSwitchAvatarType("SWITCH_S210", 1, "switch_s210", false);
    public static final EnumSwitchAvatarType SWITCH_S500 = new EnumSwitchAvatarType("SWITCH_S500", 2, "switch_s500", false);
    public static final EnumSwitchAvatarType SWITCH_S500D = new EnumSwitchAvatarType("SWITCH_S500D", 3, "switch_s500d", false);
    public static final EnumSwitchAvatarType SWITCH_KS240 = new EnumSwitchAvatarType("SWITCH_KS240", 4, "switch_ks240", false);
    public static final EnumSwitchAvatarType SWITCH_HS200 = new EnumSwitchAvatarType("SWITCH_HS200", 5, "switch_hs200", false);
    public static final EnumSwitchAvatarType SWITCH_HS220 = new EnumSwitchAvatarType("SWITCH_HS220", 6, "switch_hs220", false);
    public static final EnumSwitchAvatarType TABLE_LAMP_1 = new EnumSwitchAvatarType("TABLE_LAMP_1", 7, "table_lamp_1", false, 2, null);
    public static final EnumSwitchAvatarType TABLE_LAMP_2 = new EnumSwitchAvatarType("TABLE_LAMP_2", 8, "table_lamp_2", false, 2, null);
    public static final EnumSwitchAvatarType TABLE_LAMP = new EnumSwitchAvatarType("TABLE_LAMP", 19, "table_lamp", false);
    public static final EnumSwitchAvatarType CEILING_LAMP = new EnumSwitchAvatarType("CEILING_LAMP", 20, "ceiling_lamp", false);
    public static final EnumSwitchAvatarType TAPE_LIGHTS = new EnumSwitchAvatarType("TAPE_LIGHTS", 21, "tape_lights", false);
    public static final EnumSwitchAvatarType WALL_LAMP = new EnumSwitchAvatarType("WALL_LAMP", 22, "wall_lamp", false);
    public static final EnumSwitchAvatarType SOUND = new EnumSwitchAvatarType("SOUND", 23, "sound", false);
    public static final EnumSwitchAvatarType RADIO = new EnumSwitchAvatarType("RADIO", 24, "radio", false);
    public static final EnumSwitchAvatarType HUMIDIFIER = new EnumSwitchAvatarType("HUMIDIFIER", 25, "humidifier", false);
    public static final EnumSwitchAvatarType KETTLE = new EnumSwitchAvatarType("KETTLE", 26, "kettle", false);
    public static final EnumSwitchAvatarType COFFEE_MAKER = new EnumSwitchAvatarType("COFFEE_MAKER", 27, "coffee_maker", false);
    public static final EnumSwitchAvatarType JUICER = new EnumSwitchAvatarType("JUICER", 28, "juicer", false);
    public static final EnumSwitchAvatarType EGG_BOILER = new EnumSwitchAvatarType("EGG_BOILER", 29, "egg_boiler", false);
    public static final EnumSwitchAvatarType BREAD_MAKER = new EnumSwitchAvatarType("BREAD_MAKER", 30, "bread_maker", false);
    public static final EnumSwitchAvatarType HOUSE = new EnumSwitchAvatarType("HOUSE", 31, "house", false);
    public static final EnumSwitchAvatarType CEILING_FAN = new EnumSwitchAvatarType("CEILING_FAN", 32, "ceiling_fan", false);
    private static final /* synthetic */ EnumSwitchAvatarType[] $VALUES = $values();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumSwitchAvatarType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0007J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\bJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumSwitchAvatarType$a;", "", "", "", "b", "avatar", "Lcom/tplink/libtpnetwork/enumerate/EnumSwitchAvatarType;", "a", "", "i", "h", "j", "k", "d", "e", "g", "f", "c", "", "mTypeMap", "Ljava/util/Map;", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final List<String> b() {
            EnumSwitchAvatarType[] enumSwitchAvatarTypeArrValues = EnumSwitchAvatarType.values();
            ArrayList arrayList = new ArrayList();
            for (EnumSwitchAvatarType enumSwitchAvatarType : enumSwitchAvatarTypeArrValues) {
                if (enumSwitchAvatarType.getIsCommon()) {
                    arrayList.add(enumSwitchAvatarType);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((EnumSwitchAvatarType) it.next()).getValue());
            }
            return CollectionsKt___CollectionsKt.q0(arrayList2);
        }

        public final EnumSwitchAvatarType a(String avatar) {
            return (EnumSwitchAvatarType) EnumSwitchAvatarType.mTypeMap.get(avatar);
        }

        public final List<String> c() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(EnumSwitchAvatarType.CEILING_FAN.getValue());
            return arrayList;
        }

        public final List<String> d() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_HS200.getValue());
            listB.remove(EnumSwitchAvatarType.FAN.getValue());
            return listB;
        }

        public final List<String> e() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_HS220.getValue());
            listB.remove(EnumSwitchAvatarType.FAN.getValue());
            return listB;
        }

        public final List<String> f() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_KS240.getValue());
            listB.remove(EnumSwitchAvatarType.FAN.getValue());
            return listB;
        }

        public final List<String> g() {
            List<String> listC = c();
            listC.add(0, EnumSwitchAvatarType.SWITCH_KS240.getValue());
            return listC;
        }

        public final List<String> h() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_S210.getValue());
            return listB;
        }

        public final List<String> i() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_S220.getValue());
            return listB;
        }

        public final List<String> j() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_S500.getValue());
            return listB;
        }

        public final List<String> k() {
            List<String> listB = b();
            listB.add(0, EnumSwitchAvatarType.SWITCH_S500D.getValue());
            listB.remove(EnumSwitchAvatarType.FAN.getValue());
            return listB;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EnumSwitchAvatarType[] $values() {
        return new EnumSwitchAvatarType[]{SWITCH_S220, SWITCH_S210, SWITCH_S500, SWITCH_S500D, SWITCH_KS240, SWITCH_HS200, SWITCH_HS220, TABLE_LAMP_1, TABLE_LAMP_2, TABLE_LAMP_3, TABLE_LAMP_4, TABLE_LAMP_5, HANG_LAMP_1, HANG_LAMP_2, HANG_LAMP_3, FLOOR_LAMP_1, FLOOR_LAMP_2, FLOOR_LAMP_3, FAN, TABLE_LAMP, CEILING_LAMP, TAPE_LIGHTS, WALL_LAMP, SOUND, RADIO, HUMIDIFIER, KETTLE, COFFEE_MAKER, JUICER, EGG_BOILER, BREAD_MAKER, HOUSE, CEILING_FAN};
    }

    static {
        boolean z11 = false;
        int i11 = 2;
        f fVar = null;
        TABLE_LAMP_3 = new EnumSwitchAvatarType("TABLE_LAMP_3", 9, "table_lamp_3", z11, i11, fVar);
        boolean z12 = false;
        int i12 = 2;
        f fVar2 = null;
        TABLE_LAMP_4 = new EnumSwitchAvatarType("TABLE_LAMP_4", 10, "table_lamp_4", z12, i12, fVar2);
        TABLE_LAMP_5 = new EnumSwitchAvatarType("TABLE_LAMP_5", 11, "table_lamp_5", z11, i11, fVar);
        HANG_LAMP_1 = new EnumSwitchAvatarType("HANG_LAMP_1", 12, "hang_lamp_1", z12, i12, fVar2);
        HANG_LAMP_2 = new EnumSwitchAvatarType("HANG_LAMP_2", 13, "hang_lamp_2", z11, i11, fVar);
        HANG_LAMP_3 = new EnumSwitchAvatarType("HANG_LAMP_3", 14, "hang_lamp_3", z12, i12, fVar2);
        FLOOR_LAMP_1 = new EnumSwitchAvatarType("FLOOR_LAMP_1", 15, "floor_lamp_1", z11, i11, fVar);
        FLOOR_LAMP_2 = new EnumSwitchAvatarType("FLOOR_LAMP_2", 16, "floor_lamp_2", z12, i12, fVar2);
        FLOOR_LAMP_3 = new EnumSwitchAvatarType("FLOOR_LAMP_3", 17, "floor_lamp_3", z11, i11, fVar);
        FAN = new EnumSwitchAvatarType("FAN", 18, "fan", z12, i12, fVar2);
        EnumSwitchAvatarType[] enumSwitchAvatarTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(h0.c(enumSwitchAvatarTypeArrValues.length), 16));
        for (EnumSwitchAvatarType enumSwitchAvatarType : enumSwitchAvatarTypeArrValues) {
            linkedHashMap.put(enumSwitchAvatarType.value, enumSwitchAvatarType);
        }
        mTypeMap = linkedHashMap;
    }

    private EnumSwitchAvatarType(String str, int i11, String str2, boolean z11) {
        this.value = str2;
        this.isCommon = z11;
    }

    public static final EnumSwitchAvatarType fromString(String str) {
        return INSTANCE.a(str);
    }

    public static final List<String> getHS200AvatarValues() {
        return INSTANCE.d();
    }

    public static final List<String> getHS220AvatarValues() {
        return INSTANCE.e();
    }

    public static final List<String> getKS240FanAvatarValues() {
        return INSTANCE.g();
    }

    public static final List<String> getS210AvatarValues() {
        return INSTANCE.h();
    }

    public static final List<String> getS220AvatarValues() {
        return INSTANCE.i();
    }

    public static final List<String> getS500AvatarValues() {
        return INSTANCE.j();
    }

    public static final List<String> getS500DAvatarValues() {
        return INSTANCE.k();
    }

    public static EnumSwitchAvatarType valueOf(String str) {
        return (EnumSwitchAvatarType) Enum.valueOf(EnumSwitchAvatarType.class, str);
    }

    public static EnumSwitchAvatarType[] values() {
        return (EnumSwitchAvatarType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: isCommon, reason: from getter */
    public final boolean getIsCommon() {
        return this.isCommon;
    }

    /* synthetic */ EnumSwitchAvatarType(String str, int i11, String str2, boolean z11, int i12, f fVar) {
        this(str, i11, str2, (i12 & 2) != 0 ? true : z11);
    }
}
