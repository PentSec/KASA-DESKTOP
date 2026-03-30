package o3;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableSet;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TextEmphasis.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f83850d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ImmutableSet<String> f83851e = ImmutableSet.of(CurrentSmartMode.AUTO_MODE, "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ImmutableSet<String> f83852f = ImmutableSet.of("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ImmutableSet<String> f83853g = ImmutableSet.of("filled", "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ImmutableSet<String> f83854h = ImmutableSet.of("after", "before", "outside");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f83856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83857c;

    private b(int markShape, int markFill, int position) {
        this.f83855a = markShape;
        this.f83856b = markFill;
        this.f83857c = position;
    }

    @Nullable
    public static b a(@Nullable String value) {
        if (value == null) {
            return null;
        }
        String strE = com.google.common.base.a.e(value.trim());
        if (strE.isEmpty()) {
            return null;
        }
        return b(ImmutableSet.copyOf(TextUtils.split(strE, f83850d)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static o3.b b(com.google.common.collect.ImmutableSet<java.lang.String> r9) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.b.b(com.google.common.collect.ImmutableSet):o3.b");
    }
}
