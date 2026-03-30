package d40;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = "EVENT")
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "EVENT_ID")
    private String f74387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "EVENT_NAME")
    private String f74388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColumnInfo(name = "USER_ID")
    private String f74389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "TIME")
    private long f74390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @ColumnInfo(name = "ENCRYPTED_PARAM")
    private String f74391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColumnInfo(name = "PLAINTEXT_PARAM")
    private String f74392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "LEN")
    private int f74393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColumnInfo(name = "ENCRYPT_VER")
    private int f74394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @ColumnInfo(name = "APP_VER")
    private String f74395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @ColumnInfo(name = "REGION")
    private String f74396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @ColumnInfo(name = "OS_VER")
    private String f74397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @ColumnInfo(name = "LANGUAGE")
    private String f74398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "ENCRYPT_VERSION_ID")
    private String f74399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "ACCOUNT_ID")
    private String f74400n;

    public void A(long j11) {
        this.f74390d = j11;
    }

    public void B(String str) {
        this.f74389c = str;
    }

    public String a() {
        return this.f74400n;
    }

    public String b() {
        return this.f74395i;
    }

    public int c() {
        return this.f74394h;
    }

    @NonNull
    public String d() {
        return this.f74399m;
    }

    public String e() {
        return this.f74391e;
    }

    public String f() {
        return this.f74387a;
    }

    public String g() {
        return this.f74388b;
    }

    public String h() {
        return this.f74398l;
    }

    public int i() {
        return this.f74393g;
    }

    public String j() {
        return this.f74397k;
    }

    public String k() {
        return this.f74392f;
    }

    public String l() {
        return this.f74396j;
    }

    public long m() {
        return this.f74390d;
    }

    public String n() {
        return this.f74389c;
    }

    public void o(String str) {
        this.f74400n = str;
    }

    public void p(String str) {
        this.f74395i = str;
    }

    public void q(int i11) {
        this.f74394h = i11;
    }

    public void r(@NonNull String str) {
        this.f74399m = str;
    }

    public void s(String str) {
        this.f74391e = str;
    }

    public void t(String str) {
        this.f74387a = str;
    }

    public String toString() {
        return "Event{eventId='" + this.f74387a + "', eventName='" + this.f74388b + "', accountId='" + this.f74400n + "', userId='" + this.f74389c + "', time=" + this.f74390d + ", encryptedParam='" + this.f74391e + "', plaintextParam='" + this.f74392f + "', len=" + this.f74393g + ", encryptVer=" + this.f74394h + ", appVer='" + this.f74395i + "', region='" + this.f74396j + "', osVer='" + this.f74397k + "', language='" + this.f74398l + "', encryptVersionId='" + this.f74399m + "'}";
    }

    public void u(String str) {
        this.f74388b = str;
    }

    public void v(String str) {
        this.f74398l = str;
    }

    public void w(int i11) {
        this.f74393g = i11;
    }

    public void x(String str) {
        this.f74397k = str;
    }

    public void y(String str) {
        this.f74392f = str;
    }

    public void z(String str) {
        this.f74396j = str;
    }
}
