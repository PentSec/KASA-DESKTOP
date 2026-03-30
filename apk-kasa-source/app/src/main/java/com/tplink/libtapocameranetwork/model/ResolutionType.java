package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "HD_5M", "HD_4M", "HD_2_5K", "HD_3M", "HD_1080P", "HD_960P", "HD_720P", "VGA_360P", "AUTO", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum ResolutionType {
    HD_5M { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_5M
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    HD_4M { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_4M
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    HD_2_5K { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_2_5K
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    HD_3M { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_3M
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    HD_1080P { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_1080P
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    HD_960P { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_960P
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    HD_720P { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.HD_720P
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    VGA_360P { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.VGA_360P
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    },
    AUTO { // from class: com.tplink.libtapocameranetwork.model.ResolutionType.AUTO
        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ResolutionType$Companion;", "", "()V", "fromString", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "value", "", "fromStringList", "", "valueList", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ResolutionType fromString(String value) {
            j.h(value, "value");
            for (ResolutionType resolutionType : ResolutionType.values()) {
                if (j.c(resolutionType.getValue(), value)) {
                    return resolutionType;
                }
            }
            return null;
        }

        public final List<ResolutionType> fromStringList(List<String> valueList) {
            j.h(valueList, "valueList");
            List<String> list = valueList;
            ArrayList arrayList = new ArrayList(s.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ResolutionType.INSTANCE.fromString((String) it.next()));
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    /* synthetic */ ResolutionType(String str, f fVar) {
        this(str);
    }

    public static final ResolutionType fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public static final List<ResolutionType> fromStringList(List<String> list) {
        return INSTANCE.fromStringList(list);
    }

    public final String getValue() {
        return this.value;
    }

    ResolutionType(String str) {
        this.value = str;
    }
}
