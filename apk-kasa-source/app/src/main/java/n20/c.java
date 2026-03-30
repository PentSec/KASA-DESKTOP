package n20;

import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import java.util.Objects;

/* JADX INFO: compiled from: AlarmSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f83098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f83099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AlarmSoundType f83100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private b f83101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f83102i;

    public c a() {
        c cVar = new c();
        cVar.f83094a = this.f83094a;
        cVar.f83095b = this.f83095b;
        cVar.f83096c = this.f83096c;
        cVar.f83097d = this.f83097d;
        cVar.f83100g = this.f83100g;
        cVar.f83102i = this.f83102i;
        b bVar = this.f83101h;
        if (bVar != null) {
            cVar.f83101h = bVar.a();
        }
        cVar.f83099f = this.f83099f;
        cVar.f83098e = this.f83098e;
        return cVar;
    }

    public String b() {
        return this.f83098e;
    }

    public String c() {
        return this.f83102i;
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public String d() {
        return this.f83099f;
    }

    @Nullable
    public b e() {
        return this.f83101h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f83094a == cVar.f83094a && this.f83095b == cVar.f83095b && this.f83096c == cVar.f83096c && this.f83097d == cVar.f83097d && Objects.equals(this.f83098e, cVar.f83098e) && Objects.equals(this.f83099f, cVar.f83099f) && this.f83100g == cVar.f83100g && Objects.equals(this.f83101h, cVar.f83101h);
    }

    public AlarmSoundType f() {
        return this.f83100g;
    }

    public boolean g() {
        return this.f83094a;
    }

    public boolean h() {
        return this.f83096c;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f83094a), Boolean.valueOf(this.f83095b), Boolean.valueOf(this.f83096c), Boolean.valueOf(this.f83097d), this.f83098e, this.f83099f, this.f83100g, this.f83101h);
    }

    public boolean i() {
        return this.f83097d;
    }

    public boolean j() {
        return this.f83095b;
    }

    public void k(String str) {
        this.f83098e = str;
    }

    public void l(String str) {
        this.f83102i = str;
    }

    public void m(String str) {
        this.f83099f = str;
    }

    public void n(boolean z11) {
        this.f83094a = z11;
    }

    public void o(boolean z11) {
        this.f83096c = z11;
    }

    public void p(@Nullable b bVar) {
        this.f83101h = bVar;
    }

    public void q(boolean z11) {
        this.f83097d = z11;
    }

    public void r(boolean z11) {
        this.f83095b = z11;
    }

    public void s(AlarmSoundType alarmSoundType) {
        this.f83100g = alarmSoundType;
    }
}
