package d40;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: compiled from: TempEvent.java */
/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = "TEMP_EVENT")
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "EVENT_ID")
    private String f74401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    @ColumnInfo(name = "LEN")
    private int f74402b;

    @NonNull
    public String a() {
        return this.f74401a;
    }

    public int b() {
        return this.f74402b;
    }

    public String toString() {
        return "TempEvent{eventId='" + this.f74401a + "'}";
    }
}
