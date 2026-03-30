package d1;

import com.cronutils.model.field.constraint.FieldConstraints;
import com.cronutils.model.field.value.SpecialChar;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: StringValidations.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SpecialChar[] f74204c = {SpecialChar.L, SpecialChar.LW, SpecialChar.W};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f74205d = Pattern.compile("[#\\?/\\*0-9]");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Pattern f74206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Pattern f74207b;

    public b(FieldConstraints fieldConstraints) {
        this.f74207b = a(fieldConstraints.getSpecialChars());
        this.f74206a = b(fieldConstraints.getStringMappingKeySet());
    }

    Pattern a(Set<SpecialChar> set) {
        HashSet hashSet = new HashSet();
        for (SpecialChar specialChar : f74204c) {
            if (set.contains(specialChar)) {
                hashSet.add(specialChar.name());
            }
        }
        return c(hashSet);
    }

    Pattern b(Set<String> set) {
        return c(set);
    }

    Pattern c(Set<String> set) {
        StringBuilder sb2 = new StringBuilder("\\b(");
        Iterator<String> it = set.iterator();
        if (!it.hasNext()) {
            sb2.append(")\\b");
            return Pattern.compile(sb2.toString());
        }
        sb2.append(it.next());
        while (it.hasNext()) {
            sb2.append("|");
            sb2.append(it.next());
        }
        sb2.append(")\\b");
        return Pattern.compile(sb2.toString());
    }

    public String d(String str) {
        return this.f74207b.matcher(this.f74206a.matcher(f74205d.matcher(str.toUpperCase()).replaceAll("")).replaceAll("")).replaceAll("").replaceAll("\\s+", "").replaceAll(SSLClient.COMMA, "").replaceAll("-", "");
    }
}
