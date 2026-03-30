package i2;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: VersionTable.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static String[] a(int feature, String instance) {
        return new String[]{Integer.toString(feature), instance};
    }

    public static void b(SQLiteDatabase writableDatabase, int feature, String instanceUid) throws DatabaseIOException {
        try {
            if (s0.N0(writableDatabase, "ExoPlayerVersions")) {
                writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", a(feature, instanceUid));
            }
        } catch (SQLException e11) {
            throw new DatabaseIOException(e11);
        }
    }
}
