package com.google.android.exoplayer2.upstream.cache;

import android.database.Cursor;
import android.database.SQLException;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: CacheFileMetadataIndex.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6476b = {AppMeasurementSdk.ConditionalUserProperty.NAME, Name.LENGTH, "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6477a;

    public d(i2.a databaseProvider) {
    }

    private Cursor b() {
        com.google.android.exoplayer2.util.a.e(this.f6477a);
        throw null;
    }

    private static String c(String hexUid) {
        String strValueOf = String.valueOf(hexUid);
        return strValueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(strValueOf) : new String("ExoPlayerCacheFileMetadata");
    }

    @WorkerThread
    public Map<String, c> a() throws DatabaseIOException {
        try {
            Cursor cursorB = b();
            try {
                HashMap map = new HashMap(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    map.put((String) com.google.android.exoplayer2.util.a.e(cursorB.getString(0)), new c(cursorB.getLong(1), cursorB.getLong(2)));
                }
                cursorB.close();
                return map;
            } finally {
            }
        } catch (SQLException e11) {
            throw new DatabaseIOException(e11);
        }
    }

    @WorkerThread
    public void d(long uid) throws DatabaseIOException {
        try {
            this.f6477a = c(Long.toHexString(uid));
            throw null;
        } catch (SQLException e11) {
            throw new DatabaseIOException(e11);
        }
    }

    @WorkerThread
    public void e(String name) throws DatabaseIOException {
        com.google.android.exoplayer2.util.a.e(this.f6477a);
        throw null;
    }

    @WorkerThread
    public void f(Set<String> names) throws DatabaseIOException {
        com.google.android.exoplayer2.util.a.e(this.f6477a);
        throw null;
    }

    @WorkerThread
    public void g(String name, long length, long lastTouchTimestamp) throws DatabaseIOException {
        com.google.android.exoplayer2.util.a.e(this.f6477a);
        throw null;
    }
}
