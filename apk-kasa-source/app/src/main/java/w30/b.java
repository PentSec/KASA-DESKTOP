package w30;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: IntegerWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f91951a;

    public b(Integer num) {
        this.f91951a = num;
    }

    public void a(int i11) {
        this.f91951a = Integer.valueOf(this.f91951a.intValue() + i11);
    }

    public Integer b() {
        return this.f91951a;
    }

    public void c(Integer num) {
        this.f91951a = num;
    }

    @NonNull
    public String toString() {
        return this.f91951a.toString();
    }
}
