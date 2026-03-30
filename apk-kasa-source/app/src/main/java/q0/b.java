package q0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: ApplicationVersionSignature.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<String, y.b> f86847a = new ConcurrentHashMap();

    @Nullable
    private static PackageInfo a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e11);
            return null;
        }
    }

    @NonNull
    private static String b(@Nullable PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @NonNull
    public static y.b c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, y.b> concurrentMap = f86847a;
        y.b bVar = concurrentMap.get(packageName);
        if (bVar != null) {
            return bVar;
        }
        y.b bVarD = d(context);
        y.b bVarPutIfAbsent = concurrentMap.putIfAbsent(packageName, bVarD);
        return bVarPutIfAbsent == null ? bVarD : bVarPutIfAbsent;
    }

    @NonNull
    private static y.b d(@NonNull Context context) {
        return new d(b(a(context)));
    }
}
