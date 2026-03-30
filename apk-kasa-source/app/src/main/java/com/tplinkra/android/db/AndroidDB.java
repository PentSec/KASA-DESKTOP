package com.tplinkra.android.db;

import android.content.Context;
import com.j256.ormlite.android.apptools.OpenHelperManager;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidDB {
    private static volatile AndroidDatabaseManager INSTANCE;
    private static final Object LOCK = new Object();

    public static AndroidDatabaseManager getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = (AndroidDatabaseManager) OpenHelperManager.getHelper(context, AndroidDatabaseManager.class);
                INSTANCE.getWritableDatabase();
            }
        }
        return INSTANCE;
    }
}
