package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class HeartBeatInfoStorage {
    private static final SimpleDateFormat FORMATTER = new SimpleDateFormat("dd/MM/yyyy z");
    private static final String GLOBAL = "fire-global";
    private static final int HEART_BEAT_COUNT_LIMIT = 200;
    private static final String HEART_BEAT_COUNT_TAG = "fire-count";
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static final String STORAGE_PREFERENCES_NAME = "FirebaseAppHeartBeatStorage";
    private static HeartBeatInfoStorage instance;
    private final SharedPreferences heartBeatSharedPreferences;
    private final SharedPreferences sharedPreferences;

    private HeartBeatInfoStorage(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFERENCES_NAME, 0);
        this.heartBeatSharedPreferences = context.getSharedPreferences(STORAGE_PREFERENCES_NAME, 0);
    }

    private synchronized void cleanUpStoredHeartBeats() {
        long j11 = this.sharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ?>> it = this.heartBeatSharedPreferences.getAll().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong(it.next().getKey())));
        }
        Collections.sort(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.heartBeatSharedPreferences.edit().remove(String.valueOf((Long) it2.next())).apply();
            j11--;
            this.sharedPreferences.edit().putLong(HEART_BEAT_COUNT_TAG, j11).apply();
            if (j11 <= 100) {
                return;
            }
        }
    }

    static synchronized HeartBeatInfoStorage getInstance(Context context) {
        if (instance == null) {
            instance = new HeartBeatInfoStorage(context);
        }
        return instance;
    }

    static boolean isSameDateUtc(long j11, long j12) {
        Date date = new Date(j11);
        Date date2 = new Date(j12);
        SimpleDateFormat simpleDateFormat = FORMATTER;
        return !simpleDateFormat.format(date).equals(simpleDateFormat.format(date2));
    }

    synchronized void clearStoredHeartBeats() {
        this.heartBeatSharedPreferences.edit().clear().apply();
        this.sharedPreferences.edit().remove(HEART_BEAT_COUNT_TAG).apply();
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    @VisibleForTesting
    int getHeartBeatCount() {
        return (int) this.sharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
    }

    synchronized long getLastGlobalHeartBeat() {
        return this.sharedPreferences.getLong(GLOBAL, -1L);
    }

    synchronized List<SdkHeartBeatResult> getStoredHeartBeats(boolean z11) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : this.heartBeatSharedPreferences.getAll().entrySet()) {
            arrayList.add(SdkHeartBeatResult.create((String) entry.getValue(), Long.parseLong(entry.getKey())));
        }
        Collections.sort(arrayList);
        if (z11) {
            clearStoredHeartBeats();
        }
        return arrayList;
    }

    synchronized boolean shouldSendGlobalHeartBeat(long j11) {
        return shouldSendSdkHeartBeat(GLOBAL, j11);
    }

    synchronized boolean shouldSendSdkHeartBeat(String str, long j11) {
        if (!this.sharedPreferences.contains(str)) {
            this.sharedPreferences.edit().putLong(str, j11).apply();
            return true;
        }
        if (!isSameDateUtc(this.sharedPreferences.getLong(str, -1L), j11)) {
            return false;
        }
        this.sharedPreferences.edit().putLong(str, j11).apply();
        return true;
    }

    synchronized void storeHeartBeatInformation(String str, long j11) {
        long j12 = this.sharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
        this.heartBeatSharedPreferences.edit().putString(String.valueOf(j11), str).apply();
        long j13 = j12 + 1;
        this.sharedPreferences.edit().putLong(HEART_BEAT_COUNT_TAG, j13).apply();
        if (j13 > 200) {
            cleanUpStoredHeartBeats();
        }
    }

    synchronized void updateGlobalHeartBeat(long j11) {
        this.sharedPreferences.edit().putLong(GLOBAL, j11).apply();
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    @VisibleForTesting
    HeartBeatInfoStorage(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        this.sharedPreferences = sharedPreferences;
        this.heartBeatSharedPreferences = sharedPreferences2;
    }
}
