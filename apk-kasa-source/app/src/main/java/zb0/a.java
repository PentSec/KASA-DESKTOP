package zb0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TPSharePreferences.java */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"CommitPrefEdits"})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f93760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.Editor f93761b;

    public a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f93760a = sharedPreferences;
        this.f93761b = sharedPreferences.edit();
    }

    public boolean a(String str) {
        return this.f93760a.contains(str);
    }

    public Map<String, ?> b() {
        return this.f93760a.getAll();
    }

    public boolean c(String str, boolean z11) {
        return this.f93760a.getBoolean(str, z11);
    }

    public int d(String str, int i11) {
        return this.f93760a.getInt(str, i11);
    }

    public long e(String str, long j11) {
        return this.f93760a.getLong(str, j11);
    }

    public String f(String str, String str2) {
        return this.f93760a.getString(str, str2);
    }

    public Set<String> g(String str) {
        try {
            HashSet hashSet = (HashSet) this.f93760a.getStringSet(str, null);
            if (hashSet != null) {
                return new HashSet(hashSet);
            }
        } catch (ClassCastException e11) {
            qb0.a.e(e11.toString());
        }
        return null;
    }

    public void h(String str, boolean z11) {
        this.f93761b.putBoolean(str, z11);
        this.f93761b.commit();
    }

    public void i(String str, int i11) {
        this.f93761b.putInt(str, i11);
        this.f93761b.commit();
    }

    public void j(String str, long j11) {
        this.f93761b.putLong(str, j11);
        this.f93761b.commit();
    }

    public void k(String str, String str2) {
        this.f93761b.putString(str, str2);
        this.f93761b.commit();
    }

    public void l(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f93761b.putString(entry.getKey(), entry.getValue());
        }
        this.f93761b.commit();
    }

    public void m(String str, Set<String> set) {
        if (set == null || set.size() == 0) {
            return;
        }
        this.f93761b.putStringSet(str, set);
        this.f93761b.commit();
    }

    public void n(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f93761b.remove(it.next());
        }
        this.f93761b.commit();
    }
}
