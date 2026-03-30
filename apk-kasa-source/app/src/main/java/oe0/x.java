package oe0;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: BLESharedPreference.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"CommitPrefEdits"})
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f84155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.Editor f84156b;

    /* JADX INFO: compiled from: BLESharedPreference.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final x f84157a = new x();
    }

    x() {
    }

    public static x a() {
        return a.f84157a;
    }

    public int b(String str, int i11) {
        return this.f84155a.getInt(str, i11);
    }

    void c(Application application) {
        SharedPreferences sharedPreferences = application.getSharedPreferences("sp_file", 0);
        this.f84155a = sharedPreferences;
        this.f84156b = sharedPreferences.edit();
    }

    public void d(String str, int i11) {
        this.f84156b.putInt(str, i11);
        this.f84156b.commit();
    }
}
