package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.events.EventConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GmsLogger f8334b = new GmsLogger("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static f f8335c = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f8336a = new ConcurrentHashMap<>();

    private f() {
    }

    @KeepForSdk
    public static f a() {
        return f8335c;
    }

    @KeepForSdk
    public String b(@NonNull String str) {
        Preconditions.checkNotEmpty(str, "Please provide a valid libraryName");
        if (this.f8336a.containsKey(str)) {
            return this.f8336a.get(str);
        }
        Properties properties = new Properties();
        String property = null;
        try {
            InputStream resourceAsStream = f.class.getResourceAsStream(String.format("/%s.properties", str));
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                property = properties.getProperty(LocalDBAbstractLightingEffect.VERSION, null);
                GmsLogger gmsLogger = f8334b;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                sb2.append(str);
                sb2.append(" version is ");
                sb2.append(property);
                gmsLogger.v("LibraryVersion", sb2.toString());
            } else {
                GmsLogger gmsLogger2 = f8334b;
                String strValueOf = String.valueOf(str);
                gmsLogger2.e("LibraryVersion", strValueOf.length() != 0 ? "Failed to get app version for libraryName: ".concat(strValueOf) : new String("Failed to get app version for libraryName: "));
            }
        } catch (IOException e11) {
            GmsLogger gmsLogger3 = f8334b;
            String strValueOf2 = String.valueOf(str);
            gmsLogger3.e("LibraryVersion", strValueOf2.length() != 0 ? "Failed to get app version for libraryName: ".concat(strValueOf2) : new String("Failed to get app version for libraryName: "), e11);
        }
        if (property == null) {
            f8334b.d("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            property = EventConstants.Device.NAME_UNKNOWN;
        }
        this.f8336a.put(str, property);
        return property;
    }
}
