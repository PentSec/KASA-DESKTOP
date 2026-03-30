package com.tplink.hellotp.util.cache;

import androidx.exifinterface.media.ExifInterface;
import eo.CachedItem;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CacheIOHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J1\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H&R\u0018\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/util/cache/a;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "b", "Leo/b;", "e", "Lfo/a;", "a", "()Lfo/a;", "storage", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f22994a;

    /* JADX INFO: renamed from: com.tplink.hellotp.util.cache.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CacheIOHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/util/cache/a$a;", "", "", "b", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "c", "a", "KEY_LISTING_ITEMS", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f22994a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final String KEY_LISTING_ITEMS;

        static {
            String simpleName = a.class.getSimpleName();
            j.g(simpleName, "CacheIOHandler::class.java.simpleName");
            TAG = simpleName;
            KEY_LISTING_ITEMS = simpleName + "_KEY_LISTING_ITEMS";
        }

        private Companion() {
        }

        public final String a() {
            return KEY_LISTING_ITEMS;
        }
    }

    /* JADX INFO: compiled from: CacheIOHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        public static void a(a aVar, String key) {
            j.h(key, "key");
            aVar.a().a(key);
        }
    }

    fo.a<?> a();

    void b(String str);

    <T> void c(String key, T result);

    <T> T d(String key, Class<T> returnDataType);

    CachedItem e(String key);
}
