package d40;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: compiled from: EncryptInfo.java */
/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = "ENCRYPT")
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "ENCRYPT_VERSION_ID")
    private String f74383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "TRANSFORMATION")
    private String f74384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "KEY")
    private String f74385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "KEY_SIZE")
    private int f74386d;

    @NonNull
    public String a() {
        return this.f74383a;
    }

    @NonNull
    public String b() {
        return this.f74385c;
    }

    public int c() {
        return this.f74386d;
    }

    @NonNull
    public String d() {
        return this.f74384b;
    }

    public void e(@NonNull String str) {
        this.f74383a = str;
    }

    public void f(@NonNull String str) {
        this.f74385c = str;
    }

    public void g(int i11) {
        this.f74386d = i11;
    }

    public void h(@NonNull String str) {
        this.f74384b = str;
    }
}
