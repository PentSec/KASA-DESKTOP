package com.tplink.hellotp.util.cache;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.common.json.JsonUtils;
import eo.CachedItem;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.joda.time.LocalDateTime;

/* JADX INFO: compiled from: DefaultCacheIOHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016J%\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r\"\u0004\b\u0000\u0010\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J3\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\tR\u001a\u0010\u001d\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/util/cache/c;", "Lcom/tplink/hellotp/util/cache/a;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "", "f", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "j", "(Ljava/lang/Object;)V", "b", "", "h", "Leo/b;", "e", "storedFormat", "i", "Leo/a;", "Leo/a;", "g", "()Leo/a;", "storage", "<init>", "(Leo/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final eo.a storage;

    public c(eo.a storage) {
        j.h(storage, "storage");
        this.storage = storage;
    }

    @Override // com.tplink.hellotp.util.cache.a
    public void b(String key) {
        j.h(key, "key");
        a().a(key);
    }

    @Override // com.tplink.hellotp.util.cache.a
    public <T> void c(String key, T result) {
        j.h(key, "key");
        if (j.c(key, a.INSTANCE.a())) {
            j(result);
            return;
        }
        if (!h()) {
            String rawData = JsonUtils.p(result);
            eo.a aVarA = a();
            j.g(rawData, "rawData");
            aVarA.d(key, rawData);
            return;
        }
        String strP = JsonUtils.p(result);
        j.g(strP, "toJSON(result)");
        String serializedCachedItem = JsonUtils.p(new CachedItem(key, strP, new Date()));
        eo.a aVarA2 = a();
        j.g(serializedCachedItem, "serializedCachedItem");
        aVarA2.d(key, serializedCachedItem);
    }

    @Override // com.tplink.hellotp.util.cache.a
    public <T> T d(String key, Class<T> returnDataType) {
        j.h(key, "key");
        j.h(returnDataType, "returnDataType");
        if (!j.c(key, a.INSTANCE.a())) {
            return (T) i(a().get(key), returnDataType);
        }
        T t11 = (T) f();
        if (t11 == null) {
            return null;
        }
        return t11;
    }

    @Override // com.tplink.hellotp.util.cache.a
    public CachedItem e(String key) {
        String str;
        j.h(key, "key");
        if (j.c(key, a.INSTANCE.a()) || (str = a().get(key)) == null) {
            return null;
        }
        if (h()) {
            return (CachedItem) JsonUtils.c(str, CachedItem.class);
        }
        Date date = new LocalDateTime().plusMinutes(1).toDate();
        j.g(date, "dateNotExpired.toDate()");
        return new CachedItem(key, str, date);
    }

    public List<?> f() {
        return null;
    }

    @Override // com.tplink.hellotp.util.cache.a
    /* JADX INFO: renamed from: g, reason: from getter and merged with bridge method [inline-methods] */
    public eo.a a() {
        return this.storage;
    }

    public boolean h() {
        return true;
    }

    public <T> T i(String storedFormat, Class<T> returnDataType) {
        j.h(returnDataType, "returnDataType");
        if (storedFormat == null) {
            return null;
        }
        if (!h()) {
            return (T) JsonUtils.c(storedFormat, returnDataType);
        }
        CachedItem cachedItem = (CachedItem) JsonUtils.c(storedFormat, CachedItem.class);
        if (cachedItem == null) {
            return null;
        }
        j.g(cachedItem, "cachedItem");
        return (T) JsonUtils.c(cachedItem.getData(), returnDataType);
    }

    public <T> void j(T result) {
    }
}
