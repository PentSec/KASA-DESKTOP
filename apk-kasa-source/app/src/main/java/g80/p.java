package g80;

import com.tplinkra.db.android.model.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: SpecsUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¨\u0006\u0003"}, d2 = {"", Device.DEVICE_MODEL, "a", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class p {
    public static final String a(String str) {
        kotlin.text.i iVarFind$default;
        List<String> listA;
        if (str == null || str.length() == 0) {
            return null;
        }
        Regex regex = new Regex(".*\\((.*)\\)$");
        if (!regex.matches(str) || (iVarFind$default = Regex.find$default(regex, str, 0, 2, null)) == null || (listA = iVarFind$default.a()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.O(listA, 1);
    }
}
