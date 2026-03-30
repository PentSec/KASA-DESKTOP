package org.greenrobot.greendao;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.greenrobot.greendao.database.Database;

/* JADX INFO: loaded from: classes8.dex */
public class DbUtils {
    public static int copyAllBytes(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        int i11 = 0;
        while (true) {
            int i12 = inputStream.read(bArr);
            if (i12 == -1) {
                return i11;
            }
            outputStream.write(bArr, 0, i12);
            i11 += i12;
        }
    }

    public static int executeSqlScript(Context context, Database database, String str) throws IOException {
        return executeSqlScript(context, database, str, true);
    }

    public static int executeSqlStatements(Database database, String[] strArr) {
        int i11 = 0;
        for (String str : strArr) {
            String strTrim = str.trim();
            if (strTrim.length() > 0) {
                database.execSQL(strTrim);
                i11++;
            }
        }
        return i11;
    }

    public static int executeSqlStatementsInTx(Database database, String[] strArr) {
        database.beginTransaction();
        try {
            int iExecuteSqlStatements = executeSqlStatements(database, strArr);
            database.setTransactionSuccessful();
            return iExecuteSqlStatements;
        } finally {
            database.endTransaction();
        }
    }

    public static void logTableDump(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery = sQLiteDatabase.query(str, null, null, null, null, null, null);
        try {
            DaoLog.d(DatabaseUtils.dumpCursorToString(cursorQuery));
        } finally {
            cursorQuery.close();
        }
    }

    public static byte[] readAllBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copyAllBytes(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] readAsset(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getResources().getAssets().open(str);
        try {
            return readAllBytes(inputStreamOpen);
        } finally {
            inputStreamOpen.close();
        }
    }

    public static void vacuum(Database database) {
        database.execSQL("VACUUM");
    }

    public static int executeSqlScript(Context context, Database database, String str, boolean z11) throws IOException {
        String[] strArrSplit = new String(readAsset(context, str), "UTF-8").split(";(\\s)*[\n\r]");
        int iExecuteSqlStatementsInTx = z11 ? executeSqlStatementsInTx(database, strArrSplit) : executeSqlStatements(database, strArrSplit);
        DaoLog.i("Executed " + iExecuteSqlStatementsInTx + " statements from SQL script '" + str + "'");
        return iExecuteSqlStatementsInTx;
    }
}
