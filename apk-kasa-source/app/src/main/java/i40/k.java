package i40;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: TPSharePrefence.java */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"CommitPrefEdits"})
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f77810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.Editor f77811b;

    public k(Context context, String str) {
        this.f77810a = null;
        this.f77811b = null;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f77810a = sharedPreferences;
        this.f77811b = sharedPreferences.edit();
    }

    public long a(String str, long j11) {
        return this.f77810a.getLong(str, j11);
    }

    public String b(String str, String str2) {
        return this.f77810a.getString(str, str2);
    }

    public void c(String str, long j11) {
        this.f77811b.putLong(str, j11);
        this.f77811b.commit();
    }

    public void d(String str, String str2) {
        this.f77811b.putString(str, str2);
        this.f77811b.commit();
    }
}
