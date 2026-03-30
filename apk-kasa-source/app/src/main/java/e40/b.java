package e40;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncryptInfoDao_Impl.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b implements e40.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f74924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EntityInsertionAdapter<d40.a> f74925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedSQLiteStatement f74926c;

    /* JADX INFO: compiled from: EncryptInfoDao_Impl.java */
    class a extends EntityInsertionAdapter<d40.a> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, d40.a aVar) {
            if (aVar.a() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, aVar.a());
            }
            if (aVar.d() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, aVar.d());
            }
            if (aVar.b() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, aVar.b());
            }
            supportSQLiteStatement.bindLong(4, aVar.c());
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ENCRYPT` (`ENCRYPT_VERSION_ID`,`TRANSFORMATION`,`KEY`,`KEY_SIZE`) VALUES (?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: e40.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncryptInfoDao_Impl.java */
    class C0462b extends SharedSQLiteStatement {
        C0462b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM ENCRYPT";
        }
    }

    public b(RoomDatabase roomDatabase) {
        this.f74924a = roomDatabase;
        this.f74925b = new a(roomDatabase);
        this.f74926c = new C0462b(roomDatabase);
    }

    @Override // e40.a
    public void a(d40.a... aVarArr) {
        this.f74924a.assertNotSuspendingTransaction();
        this.f74924a.beginTransaction();
        try {
            this.f74925b.insert(aVarArr);
            this.f74924a.setTransactionSuccessful();
        } finally {
            this.f74924a.endTransaction();
        }
    }

    @Override // e40.a
    public void deleteAll() {
        this.f74924a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f74926c.acquire();
        this.f74924a.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.f74924a.setTransactionSuccessful();
        } finally {
            this.f74924a.endTransaction();
            this.f74926c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // e40.a
    public List<d40.a> getAll() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ENCRYPT", 0);
        this.f74924a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f74924a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ENCRYPT_VERSION_ID");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "TRANSFORMATION");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "KEY");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "KEY_SIZE");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                d40.a aVar = new d40.a();
                aVar.e(cursorQuery.getString(columnIndexOrThrow));
                aVar.h(cursorQuery.getString(columnIndexOrThrow2));
                aVar.f(cursorQuery.getString(columnIndexOrThrow3));
                aVar.g(cursorQuery.getInt(columnIndexOrThrow4));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}
