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
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'KASA_BABY_ROOM' uses external variables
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
/* JADX INFO: compiled from: EnumKasaTRVAvatarType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumKasaTRVAvatarType;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "", "isCommon", "Z", "()Z", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "Companion", "a", "KASA_TRV", "KASA_BABY_ROOM", "KASA_BALCONY", "KASA_BATHROOM", "KASA_BEDROOM", "KASA_CAT_TREE", "KASA_COAT_ROOM", "KASA_DINING_ROOM", "KASA_DOG_HOUSE", "KASA_ENTRANCE", "KASA_FIREPLACE", "KASA_GARAGE", "KASA_GYM", "KASA_HOME", "KASA_KITCHEN", "KASA_LIVING_ROOM", "KASA_OFFICE", "KASA_OUTDOOR", "KASA_SAFE", "KASA_SHOP", "KASA_STUDY", "KASA_SWIMMING_POOL", "KASA_WAREHOUSE", "KASA_WINDOW", "KASA_HALLWAY", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnumKasaTRVAvatarType {
    public static final EnumKasaTRVAvatarType KASA_BABY_ROOM;
    public static final EnumKasaTRVAvatarType KASA_BALCONY;
    public static final EnumKasaTRVAvatarType KASA_BATHROOM;
    public static final EnumKasaTRVAvatarType KASA_BEDROOM;
    public static final EnumKasaTRVAvatarType KASA_CAT_TREE;
    public static final EnumKasaTRVAvatarType KASA_COAT_ROOM;
    public static final EnumKasaTRVAvatarType KASA_DINING_ROOM;
    public static final EnumKasaTRVAvatarType KASA_DOG_HOUSE;
    public static final EnumKasaTRVAvatarType KASA_ENTRANCE;
    public static final EnumKasaTRVAvatarType KASA_FIREPLACE;
    public static final EnumKasaTRVAvatarType KASA_GARAGE;
    public static final EnumKasaTRVAvatarType KASA_GYM;
    public static final EnumKasaTRVAvatarType KASA_HALLWAY;
    public static final EnumKasaTRVAvatarType KASA_HOME;
    public static final EnumKasaTRVAvatarType KASA_KITCHEN;
    public static final EnumKasaTRVAvatarType KASA_LIVING_ROOM;
    public static final EnumKasaTRVAvatarType KASA_OFFICE;
    public static final EnumKasaTRVAvatarType KASA_OUTDOOR;
    public static final EnumKasaTRVAvatarType KASA_SAFE;
    public static final EnumKasaTRVAvatarType KASA_SHOP;
    public static final EnumKasaTRVAvatarType KASA_STUDY;
    public static final EnumKasaTRVAvatarType KASA_SWIMMING_POOL;
    public static final EnumKasaTRVAvatarType KASA_WAREHOUSE;
    public static final EnumKasaTRVAvatarType KASA_WINDOW;
    private static final Map<String, EnumKasaTRVAvatarType> mTypeMap;
    private final boolean isCommon;
    private final String value;
    public static final EnumKasaTRVAvatarType KASA_TRV = new EnumKasaTRVAvatarType("KASA_TRV", 0, "kasa_trv", false);
    private static final /* synthetic */ EnumKasaTRVAvatarType[] $VALUES = $values();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumKasaTRVAvatarType.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0007J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumKasaTRVAvatarType$a;", "", "", "", "b", "avatar", "Lcom/tplink/libtpnetwork/enumerate/EnumKasaTRVAvatarType;", "a", "", "c", "", "mTypeMap", "Ljava/util/Map;", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final List<String> b() {
            EnumKasaTRVAvatarType[] enumKasaTRVAvatarTypeArrValues = EnumKasaTRVAvatarType.values();
            ArrayList arrayList = new ArrayList();
            for (EnumKasaTRVAvatarType enumKasaTRVAvatarType : enumKasaTRVAvatarTypeArrValues) {
                if (enumKasaTRVAvatarType.getIsCommon()) {
                    arrayList.add(enumKasaTRVAvatarType);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((EnumKasaTRVAvatarType) it.next()).getValue());
            }
            return CollectionsKt___CollectionsKt.q0(arrayList2);
        }

        public final EnumKasaTRVAvatarType a(String avatar) {
            return (EnumKasaTRVAvatarType) EnumKasaTRVAvatarType.mTypeMap.get(avatar);
        }

        public final List<String> c() {
            List<String> listB = b();
            listB.add(0, EnumKasaTRVAvatarType.KASA_TRV.getValue());
            return listB;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ EnumKasaTRVAvatarType[] $values() {
        return new EnumKasaTRVAvatarType[]{KASA_TRV, KASA_BABY_ROOM, KASA_BALCONY, KASA_BATHROOM, KASA_BEDROOM, KASA_CAT_TREE, KASA_COAT_ROOM, KASA_DINING_ROOM, KASA_DOG_HOUSE, KASA_ENTRANCE, KASA_FIREPLACE, KASA_GARAGE, KASA_GYM, KASA_HOME, KASA_KITCHEN, KASA_LIVING_ROOM, KASA_OFFICE, KASA_OUTDOOR, KASA_SAFE, KASA_SHOP, KASA_STUDY, KASA_SWIMMING_POOL, KASA_WAREHOUSE, KASA_WINDOW, KASA_HALLWAY};
    }

    static {
        boolean z11 = false;
        int i11 = 2;
        f fVar = null;
        KASA_BABY_ROOM = new EnumKasaTRVAvatarType("KASA_BABY_ROOM", 1, "kasa_baby_room", z11, i11, fVar);
        boolean z12 = false;
        int i12 = 2;
        f fVar2 = null;
        KASA_BALCONY = new EnumKasaTRVAvatarType("KASA_BALCONY", 2, "kasa_balcony", z12, i12, fVar2);
        KASA_BATHROOM = new EnumKasaTRVAvatarType("KASA_BATHROOM", 3, "kasa_bathroom", z11, i11, fVar);
        KASA_BEDROOM = new EnumKasaTRVAvatarType("KASA_BEDROOM", 4, "kasa_bedroom", z12, i12, fVar2);
        KASA_CAT_TREE = new EnumKasaTRVAvatarType("KASA_CAT_TREE", 5, "kasa_cat_tree", z11, i11, fVar);
        KASA_COAT_ROOM = new EnumKasaTRVAvatarType("KASA_COAT_ROOM", 6, "kasa_coat_room", z12, i12, fVar2);
        KASA_DINING_ROOM = new EnumKasaTRVAvatarType("KASA_DINING_ROOM", 7, "kasa_dining_room", z11, i11, fVar);
        KASA_DOG_HOUSE = new EnumKasaTRVAvatarType("KASA_DOG_HOUSE", 8, "kasa_dog_house", z12, i12, fVar2);
        KASA_ENTRANCE = new EnumKasaTRVAvatarType("KASA_ENTRANCE", 9, "kasa_entrance", z11, i11, fVar);
        KASA_FIREPLACE = new EnumKasaTRVAvatarType("KASA_FIREPLACE", 10, "kasa_fireplace", z12, i12, fVar2);
        KASA_GARAGE = new EnumKasaTRVAvatarType("KASA_GARAGE", 11, "kasa_garage", z11, i11, fVar);
        KASA_GYM = new EnumKasaTRVAvatarType("KASA_GYM", 12, "kasa_gym", z12, i12, fVar2);
        KASA_HOME = new EnumKasaTRVAvatarType("KASA_HOME", 13, "kasa_home", z11, i11, fVar);
        KASA_KITCHEN = new EnumKasaTRVAvatarType("KASA_KITCHEN", 14, "kasa_kitchen", z12, i12, fVar2);
        KASA_LIVING_ROOM = new EnumKasaTRVAvatarType("KASA_LIVING_ROOM", 15, "kasa_living_room", z11, i11, fVar);
        KASA_OFFICE = new EnumKasaTRVAvatarType("KASA_OFFICE", 16, "kasa_office", z12, i12, fVar2);
        KASA_OUTDOOR = new EnumKasaTRVAvatarType("KASA_OUTDOOR", 17, "kasa_outdoor", z11, i11, fVar);
        KASA_SAFE = new EnumKasaTRVAvatarType("KASA_SAFE", 18, "kasa_safe", z12, i12, fVar2);
        KASA_SHOP = new EnumKasaTRVAvatarType("KASA_SHOP", 19, "kasa_shop", z11, i11, fVar);
        KASA_STUDY = new EnumKasaTRVAvatarType("KASA_STUDY", 20, "kasa_study", z12, i12, fVar2);
        KASA_SWIMMING_POOL = new EnumKasaTRVAvatarType("KASA_SWIMMING_POOL", 21, "kasa_swimming_pool", z11, i11, fVar);
        KASA_WAREHOUSE = new EnumKasaTRVAvatarType("KASA_WAREHOUSE", 22, "kasa_warehouse", z12, i12, fVar2);
        KASA_WINDOW = new EnumKasaTRVAvatarType("KASA_WINDOW", 23, "kasa_window", z11, i11, fVar);
        KASA_HALLWAY = new EnumKasaTRVAvatarType("KASA_HALLWAY", 24, "kasa_hallway", z12, i12, fVar2);
        EnumKasaTRVAvatarType[] enumKasaTRVAvatarTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(h0.c(enumKasaTRVAvatarTypeArrValues.length), 16));
        for (EnumKasaTRVAvatarType enumKasaTRVAvatarType : enumKasaTRVAvatarTypeArrValues) {
            linkedHashMap.put(enumKasaTRVAvatarType.value, enumKasaTRVAvatarType);
        }
        mTypeMap = linkedHashMap;
    }

    private EnumKasaTRVAvatarType(String str, int i11, String str2, boolean z11) {
        this.value = str2;
        this.isCommon = z11;
    }

    public static final EnumKasaTRVAvatarType fromString(String str) {
        return INSTANCE.a(str);
    }

    public static final List<String> getKasaTRVAvatarValues() {
        return INSTANCE.c();
    }

    public static EnumKasaTRVAvatarType valueOf(String str) {
        return (EnumKasaTRVAvatarType) Enum.valueOf(EnumKasaTRVAvatarType.class, str);
    }

    public static EnumKasaTRVAvatarType[] values() {
        return (EnumKasaTRVAvatarType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: isCommon, reason: from getter */
    public final boolean getIsCommon() {
        return this.isCommon;
    }

    /* synthetic */ EnumKasaTRVAvatarType(String str, int i11, String str2, boolean z11, int i12, f fVar) {
        this(str, i11, str2, (i12 & 2) != 0 ? true : z11);
    }
}
