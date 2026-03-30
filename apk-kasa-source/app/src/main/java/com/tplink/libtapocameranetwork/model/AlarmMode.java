package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmMode;", "", "raw", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "SOUND", "LIGHT", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AlarmMode {
    SOUND { // from class: com.tplink.libtapocameranetwork.model.AlarmMode.SOUND
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    },
    LIGHT { // from class: com.tplink.libtapocameranetwork.model.AlarmMode.LIGHT
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String raw;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmMode$Companion;", "", "()V", "fromString", "Lcom/tplink/libtapocameranetwork/model/AlarmMode;", "raw", "", "fromStringList", "", "rawList", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final AlarmMode fromString(String raw) {
            j.h(raw, "raw");
            for (AlarmMode alarmMode : AlarmMode.values()) {
                if (j.c(alarmMode.getRaw(), raw)) {
                    return alarmMode;
                }
            }
            return null;
        }

        public final List<AlarmMode> fromStringList(List<String> rawList) {
            ArrayList arrayList;
            if (rawList != null) {
                List<String> list = rawList;
                arrayList = new ArrayList(s.s(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(AlarmMode.INSTANCE.fromString((String) it.next()));
                }
            } else {
                arrayList = null;
            }
            return arrayList == null ? r.i() : arrayList;
        }

        private Companion() {
        }
    }

    /* synthetic */ AlarmMode(String str, f fVar) {
        this(str);
    }

    public static final AlarmMode fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public static final List<AlarmMode> fromStringList(List<String> list) {
        return INSTANCE.fromStringList(list);
    }

    public final String getRaw() {
        return this.raw;
    }

    AlarmMode(String str) {
        this.raw = str;
    }
}
