package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: classes.dex */
@Entity
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class Preference {

    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "key")
    public String mKey;

    @Nullable
    @ColumnInfo(name = "long_value")
    public Long mValue;

    public Preference(@NonNull String key, boolean value) {
        this(key, value ? 1L : 0L);
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof Preference)) {
            return false;
        }
        Preference preference = (Preference) o11;
        if (!this.mKey.equals(preference.mKey)) {
            return false;
        }
        Long l11 = this.mValue;
        Long l12 = preference.mValue;
        return l11 != null ? l11.equals(l12) : l12 == null;
    }

    public int hashCode() {
        int iHashCode = this.mKey.hashCode() * 31;
        Long l11 = this.mValue;
        return iHashCode + (l11 != null ? l11.hashCode() : 0);
    }

    public Preference(@NonNull String key, long value) {
        this.mKey = key;
        this.mValue = Long.valueOf(value);
    }
}
