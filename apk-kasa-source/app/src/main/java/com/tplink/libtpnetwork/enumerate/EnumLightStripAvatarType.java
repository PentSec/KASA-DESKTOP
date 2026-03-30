package com.tplink.libtpnetwork.enumerate;

import eg0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: EnumLightStripAvatarType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumLightStripAvatarType;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "LIGHT_STRIP", "AQUARIUM", "BEHIND_MIRROR", "BEHIND_SOFA", "BEHIND_TV", "CEILING_COVE", "STAIR_RAIL", "UNDER_CABINET", "UNDER_COUNTER", "STAIR_TREAD", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumLightStripAvatarType {
    LIGHT_STRIP("light_strip"),
    AQUARIUM("aquarium"),
    BEHIND_MIRROR("behind_mirror"),
    BEHIND_SOFA("behind_sofa"),
    BEHIND_TV("behind_tv"),
    CEILING_COVE("ceiling_cove"),
    STAIR_RAIL("stair_rail"),
    UNDER_CABINET("under_cabinet"),
    UNDER_COUNTER("under_counter"),
    STAIR_TREAD("stair_tread");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, EnumLightStripAvatarType> mTypeMap;
    private final String value;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumLightStripAvatarType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumLightStripAvatarType$a;", "", "", "avatar", "Lcom/tplink/libtpnetwork/enumerate/EnumLightStripAvatarType;", "a", "", "mTypeMap", "Ljava/util/Map;", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumLightStripAvatarType a(String avatar) {
            return (EnumLightStripAvatarType) EnumLightStripAvatarType.mTypeMap.get(avatar);
        }

        private Companion() {
        }
    }

    static {
        EnumLightStripAvatarType[] enumLightStripAvatarTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(h0.c(enumLightStripAvatarTypeArrValues.length), 16));
        for (EnumLightStripAvatarType enumLightStripAvatarType : enumLightStripAvatarTypeArrValues) {
            linkedHashMap.put(enumLightStripAvatarType.value, enumLightStripAvatarType);
        }
        mTypeMap = linkedHashMap;
    }

    EnumLightStripAvatarType(String str) {
        this.value = str;
    }

    public static final EnumLightStripAvatarType fromString(String str) {
        return INSTANCE.a(str);
    }

    public final String getValue() {
        return this.value;
    }
}
