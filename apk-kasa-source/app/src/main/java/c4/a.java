package c4;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<BaseModel, String> f1623d = new EnumMap(BaseModel.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private static final Map<BaseModel, String> f1624e = new EnumMap(BaseModel.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f1625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final BaseModel f1626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1627c;

    @KeepForSdk
    public String a() {
        return this.f1627c;
    }

    @KeepForSdk
    public String b() {
        String str = this.f1625a;
        return str != null ? str : f1624e.get(this.f1626b);
    }

    @KeepForSdk
    public String c() {
        String str = this.f1625a;
        if (str != null) {
            return str;
        }
        String strValueOf = String.valueOf(f1624e.get(this.f1626b));
        return strValueOf.length() != 0 ? "COM.GOOGLE.BASE_".concat(strValueOf) : new String("COM.GOOGLE.BASE_");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equal(this.f1625a, aVar.f1625a) && Objects.equal(this.f1626b, aVar.f1626b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f1625a, this.f1626b);
    }
}
