package d2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import e2.a;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import u1.i;
import y1.a;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public class m0 implements d2.d, e2.a, d2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final s1.b f74242f = s1.b.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f74243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a f74244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f2.a f74245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f74246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w1.a<String> f74247e;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t11);
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f74248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f74249b;

        private c(String str, String str2) {
            this.f74248a = str;
            this.f74249b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    m0(f2.a aVar, f2.a aVar2, e eVar, t0 t0Var, w1.a<String> aVar3) {
        this.f74243a = t0Var;
        this.f74244b = aVar;
        this.f74245c = aVar2;
        this.f74246d = eVar;
        this.f74247e = aVar3;
    }

    private static byte[] A0(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void B0(a.C0803a c0803a, Map<String, List<LogEventDropped>> map) {
        for (Map.Entry<String, List<LogEventDropped>> entry : map.entrySet()) {
            c0803a.a(y1.c.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] C0(long j11) {
        return (byte[]) G0(P().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j11)}, null, null, "sequence_num"), new b() { // from class: d2.a0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.r0((Cursor) obj);
            }
        });
    }

    private <T> T D0(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.f74245c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e11) {
                if (this.f74245c.a() >= ((long) this.f74246d.b()) + jA) {
                    return bVar.apply(e11);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static s1.b E0(@Nullable String str) {
        return str == null ? f74242f : s1.b.b(str);
    }

    private static String F0(Iterable<k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<k> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().c());
            if (it.hasNext()) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    @VisibleForTesting
    static <T> T G0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private LogEventDropped.Reason K(int i11) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i11 == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i11 == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i11 == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i11 == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i11 == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i11 == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i11 == reason7.getNumber()) {
            return reason7;
        }
        z1.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i11));
        return reason;
    }

    private void L(final SQLiteDatabase sQLiteDatabase) {
        D0(new d() { // from class: d2.g0
            @Override // d2.m0.d
            public final Object a() {
                return m0.b0(sQLiteDatabase);
            }
        }, new b() { // from class: d2.h0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.c0((Throwable) obj);
            }
        });
    }

    private long M(SQLiteDatabase sQLiteDatabase, u1.o oVar) {
        Long lU = U(sQLiteDatabase, oVar);
        if (lU != null) {
            return lU.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(g2.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private y1.b Q() {
        return y1.b.b().b(y1.d.c().b(N()).c(e.f74226a.f()).a()).a();
    }

    private long R() {
        return P().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private y1.e T() {
        final long jA = this.f74244b.a();
        return (y1.e) V(new b() { // from class: d2.c0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.g0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    @Nullable
    private Long U(SQLiteDatabase sQLiteDatabase, u1.o oVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(g2.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) G0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: d2.s
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.h0((Cursor) obj);
            }
        });
    }

    private boolean W() {
        return R() * getPageSize() >= this.f74246d.f();
    }

    private List<k> X(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.f74248a, cVar.f74249b);
                }
                listIterator.set(k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Z(Cursor cursor) {
        while (cursor.moveToNext()) {
            d(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a0(long j11, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j11)};
        G0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: d2.r
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74263a.Z((Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c0(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase d0(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to open db.", th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long e0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y1.e f0(long j11, Cursor cursor) {
        cursor.moveToNext();
        return y1.e.c().c(cursor.getLong(0)).b(j11).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y1.e g0(final long j11, SQLiteDatabase sQLiteDatabase) {
        return (y1.e) G0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: d2.d0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.f0(j11, (Cursor) obj);
            }
        });
    }

    private long getPageSize() {
        return P().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long h0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean i0(u1.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lU = U(sQLiteDatabase, oVar);
        return lU == null ? Boolean.FALSE : (Boolean) G0(P().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lU.toString()}), new b() { // from class: d2.z
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List j0(SQLiteDatabase sQLiteDatabase) {
        return (List) G0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: d2.k0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.k0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List k0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(u1.o.a().b(cursor.getString(1)).d(g2.a.b(cursor.getInt(2))).c(A0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List l0(u1.o oVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listY0 = y0(sQLiteDatabase, oVar);
        return X(listY0, z0(sQLiteDatabase, listY0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ y1.a m0(Map map, a.C0803a c0803a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonK = K(cursor.getInt(1));
            long j11 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.c().c(reasonK).b(j11).a());
        }
        B0(c0803a, map);
        c0803a.e(T());
        c0803a.d(Q());
        c0803a.c(this.f74247e.get());
        return c0803a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ y1.a n0(String str, final Map map, final a.C0803a c0803a, SQLiteDatabase sQLiteDatabase) {
        return (y1.a) G0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: d2.b0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74221a.m0(map, c0803a, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o0(List list, u1.o oVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j11 = cursor.getLong(0);
            boolean z11 = cursor.getInt(7) != 0;
            i.a aVarK = u1.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z11) {
                aVarK.h(new u1.h(E0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new u1.h(E0(cursor.getString(4)), C0(j11)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j11, oVar, aVarK.d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j11 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j11));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j11), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long q0(u1.i iVar, u1.o oVar, SQLiteDatabase sQLiteDatabase) {
        if (W()) {
            d(1L, LogEventDropped.Reason.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jM = M(sQLiteDatabase, oVar);
        int iE = this.f74246d.e();
        byte[] bArrA = iVar.e().a();
        boolean z11 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z11));
        contentValues.put("payload", z11 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z11) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i11 = 1; i11 <= iCeil; i11++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i11 - 1) * iE, Math.min(i11 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i11));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] r0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            byte[] bArr2 = (byte[]) arrayList.get(i11);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s0(Cursor cursor) {
        while (cursor.moveToNext()) {
            d(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object t0(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        G0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: d2.y
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74286a.s0((Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean u0(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v0(String str, LogEventDropped.Reason reason, long j11, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) G0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: d2.x
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.u0((Cursor) obj);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j11));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object w0(long j11, u1.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j11));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(g2.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(g2.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object x0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f74244b.a()).execute();
        return null;
    }

    private List<k> y0(SQLiteDatabase sQLiteDatabase, final u1.o oVar) {
        final ArrayList arrayList = new ArrayList();
        Long lU = U(sQLiteDatabase, oVar);
        if (lU == null) {
            return arrayList;
        }
        G0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lU.toString()}, null, null, null, String.valueOf(this.f74246d.d())), new b() { // from class: d2.v
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74282a.o0(arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> z0(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).c());
            if (i11 < list.size() - 1) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(')');
        G0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", AppMeasurementSdk.ConditionalUserProperty.NAME, "value"}, sb2.toString(), null, null, null, null), new b() { // from class: d2.t
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.p0(map, (Cursor) obj);
            }
        });
        return map;
    }

    @Override // d2.d
    public void B(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            P().compileStatement("DELETE FROM events WHERE _id in " + F0(iterable)).execute();
        }
    }

    @Override // d2.d
    public Iterable<u1.o> F() {
        return (Iterable) V(new b() { // from class: d2.l
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.j0((SQLiteDatabase) obj);
            }
        });
    }

    @VisibleForTesting
    long N() {
        return R() * getPageSize();
    }

    @Override // d2.d
    public void O(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + F0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            V(new b() { // from class: d2.q
                @Override // d2.m0.b
                public final Object apply(Object obj) {
                    return this.f74260a.t0(str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @VisibleForTesting
    SQLiteDatabase P() {
        final t0 t0Var = this.f74243a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) D0(new d() { // from class: d2.w
            @Override // d2.m0.d
            public final Object a() {
                return t0Var.getWritableDatabase();
            }
        }, new b() { // from class: d2.e0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.d0((Throwable) obj);
            }
        });
    }

    @Override // d2.d
    public void S(final u1.o oVar, final long j11) {
        V(new b() { // from class: d2.n
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.w0(j11, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @VisibleForTesting
    <T> T V(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseP);
            sQLiteDatabaseP.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseP.endTransaction();
        }
    }

    @Override // d2.d
    @Nullable
    public k Y(final u1.o oVar, final u1.i iVar) {
        z1.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) V(new b() { // from class: d2.i0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74231a.q0(iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, oVar, iVar);
    }

    @Override // e2.a
    public <T> T a(a.InterfaceC0460a<T> interfaceC0460a) {
        SQLiteDatabase sQLiteDatabaseP = P();
        L(sQLiteDatabaseP);
        try {
            T tExecute = interfaceC0460a.execute();
            sQLiteDatabaseP.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseP.endTransaction();
        }
    }

    @Override // d2.c
    public void b() {
        V(new b() { // from class: d2.o
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74257a.x0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // d2.c
    public y1.a c() {
        final a.C0803a c0803aE = y1.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (y1.a) V(new b() { // from class: d2.u
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74275a.n0(str, map, c0803aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // d2.d
    public int cleanUp() {
        final long jA = this.f74244b.a() - this.f74246d.c();
        return ((Integer) V(new b() { // from class: d2.j0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74235a.a0(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f74243a.close();
    }

    @Override // d2.c
    public void d(final long j11, final LogEventDropped.Reason reason, final String str) {
        V(new b() { // from class: d2.m
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.v0(str, reason, j11, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // d2.d
    public boolean f(final u1.o oVar) {
        return ((Boolean) V(new b() { // from class: d2.l0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74237a.i0(oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // d2.d
    public Iterable<k> h(final u1.o oVar) {
        return (Iterable) V(new b() { // from class: d2.p
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return this.f74258a.l0(oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // d2.d
    public long v(u1.o oVar) {
        return ((Long) G0(P().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(g2.a.a(oVar.d()))}), new b() { // from class: d2.f0
            @Override // d2.m0.b
            public final Object apply(Object obj) {
                return m0.e0((Cursor) obj);
            }
        })).longValue();
    }
}
