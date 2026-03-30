package e40;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EventDao_Impl.java */
/* JADX INFO: loaded from: classes6.dex */
public final class d implements e40.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f74929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EntityInsertionAdapter<d40.b> f74930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EntityDeletionOrUpdateAdapter<d40.b> f74931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SharedSQLiteStatement f74932d;

    /* JADX INFO: compiled from: EventDao_Impl.java */
    class a extends EntityInsertionAdapter<d40.b> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, d40.b bVar) {
            if (bVar.f() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, bVar.f());
            }
            if (bVar.g() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, bVar.g());
            }
            if (bVar.n() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, bVar.n());
            }
            supportSQLiteStatement.bindLong(4, bVar.m());
            if (bVar.e() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, bVar.e());
            }
            if (bVar.k() == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, bVar.k());
            }
            supportSQLiteStatement.bindLong(7, bVar.i());
            supportSQLiteStatement.bindLong(8, bVar.c());
            if (bVar.b() == null) {
                supportSQLiteStatement.bindNull(9);
            } else {
                supportSQLiteStatement.bindString(9, bVar.b());
            }
            if (bVar.l() == null) {
                supportSQLiteStatement.bindNull(10);
            } else {
                supportSQLiteStatement.bindString(10, bVar.l());
            }
            if (bVar.j() == null) {
                supportSQLiteStatement.bindNull(11);
            } else {
                supportSQLiteStatement.bindString(11, bVar.j());
            }
            if (bVar.h() == null) {
                supportSQLiteStatement.bindNull(12);
            } else {
                supportSQLiteStatement.bindString(12, bVar.h());
            }
            if (bVar.d() == null) {
                supportSQLiteStatement.bindNull(13);
            } else {
                supportSQLiteStatement.bindString(13, bVar.d());
            }
            if (bVar.a() == null) {
                supportSQLiteStatement.bindNull(14);
            } else {
                supportSQLiteStatement.bindString(14, bVar.a());
            }
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `EVENT` (`EVENT_ID`,`EVENT_NAME`,`USER_ID`,`TIME`,`ENCRYPTED_PARAM`,`PLAINTEXT_PARAM`,`LEN`,`ENCRYPT_VER`,`APP_VER`,`REGION`,`OS_VER`,`LANGUAGE`,`ENCRYPT_VERSION_ID`,`ACCOUNT_ID`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: compiled from: EventDao_Impl.java */
    class b extends EntityDeletionOrUpdateAdapter<d40.b> {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, d40.b bVar) {
            if (bVar.f() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, bVar.f());
            }
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM `EVENT` WHERE `EVENT_ID` = ?";
        }
    }

    /* JADX INFO: compiled from: EventDao_Impl.java */
    class c extends SharedSQLiteStatement {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM EVENT";
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.f74929a = roomDatabase;
        this.f74930b = new a(roomDatabase);
        this.f74931c = new b(roomDatabase);
        this.f74932d = new c(roomDatabase);
    }

    @Override // e40.c
    public List<String> a() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT ACCOUNT_ID FROM EVENT", 0);
        this.f74929a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f74929a, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // e40.c
    public void b(d40.b... bVarArr) {
        this.f74929a.assertNotSuspendingTransaction();
        this.f74929a.beginTransaction();
        try {
            this.f74930b.insert(bVarArr);
            this.f74929a.setTransactionSuccessful();
        } finally {
            this.f74929a.endTransaction();
        }
    }

    @Override // e40.c
    public void c(List<d40.b> list) {
        this.f74929a.assertNotSuspendingTransaction();
        this.f74929a.beginTransaction();
        try {
            this.f74931c.handleMultiple(list);
            this.f74929a.setTransactionSuccessful();
        } finally {
            this.f74929a.endTransaction();
        }
    }

    @Override // e40.c
    public int count() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT count(*) FROM EVENT", 0);
        this.f74929a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f74929a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // e40.c
    public List<d40.b> d(List<String> list) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT ");
        sbNewStringBuilder.append("*");
        sbNewStringBuilder.append(" FROM EVENT WHERE EVENT_ID IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 0);
        int i11 = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i11);
            } else {
                roomSQLiteQueryAcquire.bindString(i11, str);
            }
            i11++;
        }
        this.f74929a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f74929a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "EVENT_ID");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "EVENT_NAME");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "USER_ID");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "TIME");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ENCRYPTED_PARAM");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "PLAINTEXT_PARAM");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "LEN");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ENCRYPT_VER");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "APP_VER");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "REGION");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "OS_VER");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "LANGUAGE");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ENCRYPT_VERSION_ID");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ACCOUNT_ID");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                d40.b bVar = new d40.b();
                ArrayList arrayList2 = arrayList;
                bVar.t(cursorQuery.getString(columnIndexOrThrow));
                bVar.u(cursorQuery.getString(columnIndexOrThrow2));
                bVar.B(cursorQuery.getString(columnIndexOrThrow3));
                int i12 = columnIndexOrThrow2;
                int i13 = columnIndexOrThrow3;
                bVar.A(cursorQuery.getLong(columnIndexOrThrow4));
                bVar.s(cursorQuery.getString(columnIndexOrThrow5));
                bVar.y(cursorQuery.getString(columnIndexOrThrow6));
                bVar.w(cursorQuery.getInt(columnIndexOrThrow7));
                bVar.q(cursorQuery.getInt(columnIndexOrThrow8));
                bVar.p(cursorQuery.getString(columnIndexOrThrow9));
                bVar.z(cursorQuery.getString(columnIndexOrThrow10));
                bVar.x(cursorQuery.getString(columnIndexOrThrow11));
                bVar.v(cursorQuery.getString(columnIndexOrThrow12));
                bVar.r(cursorQuery.getString(columnIndexOrThrow13));
                int i14 = columnIndexOrThrow14;
                bVar.o(cursorQuery.getString(i14));
                arrayList2.add(bVar);
                columnIndexOrThrow14 = i14;
                columnIndexOrThrow2 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // e40.c
    public void deleteAll() {
        this.f74929a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f74932d.acquire();
        this.f74929a.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.f74929a.setTransactionSuccessful();
        } finally {
            this.f74929a.endTransaction();
            this.f74932d.release(supportSQLiteStatementAcquire);
        }
    }
}
