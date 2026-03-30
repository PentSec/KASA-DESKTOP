package com.tplink.libtapocameranetwork.model;

import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplinkra.common.listing.OrFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.tplink.libtapocameranetwork.model.BitwiseWeekDay, still in use, count: 1, list:
  (r0v0 com.tplink.libtapocameranetwork.model.BitwiseWeekDay) from 0x005c: INVOKE (r0v1 int) = 
  (r0v0 com.tplink.libtapocameranetwork.model.BitwiseWeekDay)
  (r6v3 com.tplink.libtapocameranetwork.model.BitwiseWeekDay)
 VIRTUAL call: com.tplink.libtapocameranetwork.model.BitwiseWeekDay.or(com.tplink.libtapocameranetwork.model.BitwiseWeekDay):int A[MD:(com.tplink.libtapocameranetwork.model.BitwiseWeekDay):int (m)] (LINE:93)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0004J\u0011\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\u0004J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\u0004J\u0011\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0004J\u0011\u0010\t\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BitwiseWeekDay;", "", "raw", "", "(Ljava/lang/String;II)V", "and", "day", "isIn", "", OrFilter.FILTER_TYPE, "SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BitwiseWeekDay {
    SUN(1),
    MON(2),
    TUE(4),
    WED(8),
    THU(16),
    FRI(32),
    SAT(64);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final int everyday;
    private static final int weekend;
    private static final int workday;
    private final int raw;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u000e\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0082\u0004R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BitwiseWeekDay$Companion;", "", "()V", SmartControlScheduleInfo.MODE_EVERYDAY, "", "getEveryday$annotations", "getEveryday", "()I", "weekend", "getWeekend$annotations", "getWeekend", "workday", "getWorkday$annotations", "getWorkday", OrFilter.FILTER_TYPE, "day", "Lcom/tplink/libtapocameranetwork/model/BitwiseWeekDay;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int or(int i11, BitwiseWeekDay bitwiseWeekDay) {
            return i11 | bitwiseWeekDay.raw;
        }

        public final int getEveryday() {
            return BitwiseWeekDay.everyday;
        }

        public final int getWeekend() {
            return BitwiseWeekDay.weekend;
        }

        public final int getWorkday() {
            return BitwiseWeekDay.workday;
        }

        private Companion() {
        }

        public static /* synthetic */ void getEveryday$annotations() {
        }

        public static /* synthetic */ void getWeekend$annotations() {
        }

        public static /* synthetic */ void getWorkday$annotations() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        int iOr = new BitwiseWeekDay(1).or(new BitwiseWeekDay(64));
        weekend = iOr;
        int iOr2 = companion.or(companion.or(companion.or(new BitwiseWeekDay(2).or(new BitwiseWeekDay(4)), bitwiseWeekDay), bitwiseWeekDay), bitwiseWeekDay);
        workday = iOr2;
        everyday = iOr | iOr2;
    }

    private BitwiseWeekDay(int i11) {
        this.raw = i11;
    }

    public static final int getEveryday() {
        return INSTANCE.getEveryday();
    }

    public static final int getWeekend() {
        return INSTANCE.getWeekend();
    }

    public static final int getWorkday() {
        return INSTANCE.getWorkday();
    }

    public static BitwiseWeekDay valueOf(String str) {
        return (BitwiseWeekDay) Enum.valueOf(BitwiseWeekDay.class, str);
    }

    public static BitwiseWeekDay[] values() {
        return (BitwiseWeekDay[]) $VALUES.clone();
    }

    public final int and(BitwiseWeekDay day) {
        j.h(day, "day");
        return day.raw & this.raw;
    }

    public final boolean isIn(int raw) {
        return and(raw) != 0;
    }

    public final int or(BitwiseWeekDay day) {
        j.h(day, "day");
        return day.raw | this.raw;
    }

    public final int and(int raw) {
        return raw & this.raw;
    }

    public final int or(int raw) {
        return raw | this.raw;
    }
}
