package uz;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.Postcard;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: TPIntent.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f90996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Postcard f90997b;

    public a(@NonNull Context context, @NonNull String str) {
        this.f90996a = context;
        this.f90997b = q.a.d().a(str);
    }

    public void a(int i11) {
        this.f90997b.addFlags(i11);
    }

    public void b(int i11, int i12) {
        this.f90997b.withTransition(i11, i12);
    }

    public void c(String str, long j11) {
        this.f90997b.withLong(str, j11);
    }

    public void d(String str, Serializable serializable) {
        this.f90997b.withSerializable(str, serializable);
    }

    public void e(String str, String str2) {
        this.f90997b.withString(str, str2);
    }

    public void f(String str, boolean z11) {
        this.f90997b.withBoolean(str, z11);
    }

    public void g(Bundle bundle) {
        Bundle extras = this.f90997b.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putAll(bundle);
        this.f90997b.with(extras);
    }

    public void h(String str, ArrayList<String> arrayList) {
        this.f90997b.withStringArrayList(str, arrayList);
    }

    public void i(int i11) {
        this.f90997b.withFlags(i11);
    }

    public void j() {
        this.f90997b.navigation(this.f90996a);
    }

    public Object k() {
        return this.f90997b.navigation();
    }
}
