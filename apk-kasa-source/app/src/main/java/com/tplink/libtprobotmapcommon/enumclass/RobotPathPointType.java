package com.tplink.libtprobotmapcommon.enumclass;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: RobotPathPointType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "", "", "", "values", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "Companion", "a", "TYPE_CLEAN", "TYPE_GOTO_CHARGE", "TYPE_BREAK", "TYPE_NAVIGATION", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum RobotPathPointType {
    TYPE_CLEAN(r.l(0, 2, 5)),
    TYPE_GOTO_CHARGE(q.d(1)),
    TYPE_BREAK(q.d(3)),
    TYPE_NAVIGATION(q.d(4));


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Integer> values;

    /* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotPathPointType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType$a;", "", "", "value", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "a", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[LOOP:0: B:3:0x0007->B:19:0x003f, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[EDGE_INSN: B:25:0x0043->B:21:0x0043 BREAK  A[LOOP:0: B:3:0x0007->B:19:0x003f], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType a(int r9) {
            /*
                r8 = this;
                com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType[] r0 = com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType.values()
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L7:
                if (r3 >= r1) goto L42
                r4 = r0[r3]
                java.util.List r5 = r4.getValues()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                boolean r6 = r5 instanceof java.util.Collection
                if (r6 == 0) goto L20
                r6 = r5
                java.util.Collection r6 = (java.util.Collection) r6
                boolean r6 = r6.isEmpty()
                if (r6 == 0) goto L20
            L1e:
                r7 = r2
                goto L3c
            L20:
                java.util.Iterator r5 = r5.iterator()
            L24:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L1e
                java.lang.Object r6 = r5.next()
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                r7 = 1
                if (r6 != r9) goto L39
                r6 = r7
                goto L3a
            L39:
                r6 = r2
            L3a:
                if (r6 == 0) goto L24
            L3c:
                if (r7 == 0) goto L3f
                goto L43
            L3f:
                int r3 = r3 + 1
                goto L7
            L42:
                r4 = 0
            L43:
                if (r4 != 0) goto L47
                com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType r4 = com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType.TYPE_CLEAN
            L47:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType.Companion.a(int):com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType");
        }

        private Companion() {
        }
    }

    RobotPathPointType(List list) {
        this.values = list;
    }

    public final List<Integer> getValues() {
        return this.values;
    }
}
