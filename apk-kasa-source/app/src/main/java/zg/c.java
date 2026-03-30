package zg;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ManualControlsParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f93831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f93832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f93833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f93834d;

    private boolean e(Integer num, Integer num2) {
        if (num == null && num2 == null) {
            return true;
        }
        return (num == null || num2 == null || num.intValue() != num2.intValue()) ? false : true;
    }

    public Integer a() {
        return this.f93834d;
    }

    public Integer b() {
        return this.f93833c;
    }

    public Integer c() {
        return this.f93832b;
    }

    public Integer d() {
        return this.f93831a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (e(this.f93831a, cVar.f93831a) && e(this.f93832b, cVar.f93832b) && e(this.f93833c, cVar.f93833c)) {
            return e(this.f93834d, cVar.f93834d);
        }
        return false;
    }

    public void f(Integer num) {
        this.f93834d = num;
    }

    public void g(Integer num) {
        this.f93833c = num;
    }

    public void h(Integer num) {
        this.f93832b = num;
    }

    public void i(Integer num) {
        this.f93831a = num;
    }
}
