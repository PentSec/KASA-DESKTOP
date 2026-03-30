package com.tplink.iot.view.ipcamera.cloudvideo;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: CloudVideoShareUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/iot/view/ipcamera/cloudvideo/b;", "", "a", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f51732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f51733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f51734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f51735e;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.cloudvideo.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CloudVideoShareUtils.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u001f\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/ipcamera/cloudvideo/b$a;", "", "", "a", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "", "MAX_LENGTH", "I", "b", "()I", "SHARE_CODE_STRING_LENGHT", "d", "SHARE_CODE_NUMBER_LENGHT", "c", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            Random random = new Random();
            int iB = b();
            String str = "";
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < iB; i13++) {
                if (i11 < d()) {
                    str = str + ((char) (random.nextInt(26) + 65));
                    i11++;
                } else if (i12 < c()) {
                    str = str + random.nextInt(10);
                    i12++;
                }
            }
            qb0.a.d(e(), "generateRandomCode: " + str);
            return str;
        }

        public final int b() {
            return b.f51733c;
        }

        public final int c() {
            return b.f51735e;
        }

        public final int d() {
            return b.f51734d;
        }

        public final String e() {
            return b.f51732b;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f51732b = companion.getClass().getSimpleName();
        f51733c = 4;
        f51734d = 3;
        f51735e = 1;
    }

    public static final String e() {
        return INSTANCE.a();
    }
}
