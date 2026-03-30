package e40;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TempEventDao_Impl.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f74936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EntityInsertionAdapter<d40.c> f74937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedSQLiteStatement f74938c;

    /* JADX INFO: compiled from: TempEventDao_Impl.java */
    class a extends EntityInsertionAdapter<d40.c> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, d40.c cVar) {
            if (cVar.a() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, cVar.a());
            }
            supportSQLiteStatement.bindLong(2, cVar.b());
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `TEMP_EVENT` (`EVENT_ID`,`LEN`) VALUES (?,?)";
        }
    }

    /* JADX INFO: compiled from: TempEventDao_Impl.java */
    class b extends SharedSQLiteStatement {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM TEMP_EVENT";
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f74936a = roomDatabase;
        this.f74937b = new a(roomDatabase);
        this.f74938c = new b(roomDatabase);
    }

    @Override // e40.e
    public List<String> b(int i11) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select EVENT_ID from TEMP_EVENT limit ?, 300", 1);
        roomSQLiteQueryAcquire.bindLong(1, i11);
        this.f74936a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f74936a, roomSQLiteQueryAcquire, false, null);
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

    @Override // e40.e
    public int count() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT count(*) FROM TEMP_EVENT", 0);
        this.f74936a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f74936a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // e40.e
    public void deleteAll() {
        this.f74936a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f74938c.acquire();
        this.f74936a.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.f74936a.setTransactionSuccessful();
        } finally {
            this.f74936a.endTransaction();
            this.f74938c.release(supportSQLiteStatementAcquire);
        }
    }
}
