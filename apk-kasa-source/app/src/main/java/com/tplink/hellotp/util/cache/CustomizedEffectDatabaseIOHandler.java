package com.tplink.hellotp.util.cache;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.cache.a;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import eo.CachedItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ko.Success;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import pf0.h;
import w8.e;
import yf0.l;

/* JADX INFO: compiled from: CustomizedEffectDatabaseIOHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070!¢\u0006\u0004\b.\u0010/J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002H\u0002J\u001a\u0010\u0011\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J1\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0013*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u000e\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010-\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/tplink/hellotp/util/cache/CustomizedEffectDatabaseIOHandler;", "Lcom/tplink/hellotp/util/cache/a;", "", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "remoteCustomizedEffects", "Lpf0/j;", "i", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBCustomizedLightingEffect;", "localEffect", "", "g", "effects", "", "", "f", "localDBCustomizedLightingEffect", "remoteDBCustomizedLightingEffect", "j", "", ExifInterface.GPS_DIRECTION_TRUE, "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "result", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "l", "(Ljava/lang/Object;)V", "Leo/b;", "e", "h", "Lfo/a;", "b", "Lfo/a;", "a", "()Lfo/a;", "storage", "Lw8/e;", "Lw8/e;", "getLightingEffectFilter", "()Lw8/e;", "k", "(Lw8/e;)V", "lightingEffectFilter", "<init>", "(Lfo/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CustomizedEffectDatabaseIOHandler implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final fo.a<LocalDBCustomizedLightingEffect> storage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e lightingEffectFilter;

    public CustomizedEffectDatabaseIOHandler(fo.a<LocalDBCustomizedLightingEffect> storage) {
        j.h(storage, "storage");
        this.storage = storage;
    }

    private final Map<String, LocalDBCustomizedLightingEffect> f(List<? extends LocalDBCustomizedLightingEffect> effects) {
        if (effects == null) {
            return new LinkedHashMap();
        }
        List<? extends LocalDBCustomizedLightingEffect> list = effects;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect : list) {
            arrayList.add(h.a(localDBCustomizedLightingEffect.getId(), localDBCustomizedLightingEffect));
        }
        return i0.n(arrayList);
    }

    private final boolean g(LocalDBCustomizedLightingEffect localEffect) {
        e eVar = this.lightingEffectFilter;
        return eVar != null && eVar.b(com.tplink.hellotp.data.lightingeffects.custom.b.j(localEffect));
    }

    private final void i(List<? extends CustomizedEffect> list) {
        Map<String, LocalDBCustomizedLightingEffect> mapF = f(a().getAll());
        ArrayList arrayList = new ArrayList();
        for (CustomizedEffect customizedEffect : list) {
            boolean zContainsKey = mapF.containsKey(customizedEffect.getId());
            LocalDBCustomizedLightingEffect localDBCustomizedLightingEffectQ = com.tplink.hellotp.data.lightingeffects.custom.b.q(customizedEffect);
            if (!zContainsKey) {
                fo.a<LocalDBCustomizedLightingEffect> aVarA = a();
                String id2 = localDBCustomizedLightingEffectQ.getId();
                j.g(id2, "localDBCustomizedEffect.id");
                aVarA.d(id2, localDBCustomizedLightingEffectQ);
            } else if (j(mapF.get(customizedEffect.getId()), localDBCustomizedLightingEffectQ)) {
                fo.a<LocalDBCustomizedLightingEffect> aVarA2 = a();
                String id3 = localDBCustomizedLightingEffectQ.getId();
                j.g(id3, "localDBCustomizedEffect.id");
                aVarA2.d(id3, localDBCustomizedLightingEffectQ);
            }
            String id4 = customizedEffect.getId();
            j.g(id4, "effect.id");
            arrayList.add(id4);
        }
        for (LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect : mapF.values()) {
            String localEffectId = localDBCustomizedLightingEffect.getId();
            if (!arrayList.contains(localEffectId) && !g(localDBCustomizedLightingEffect)) {
                fo.a<LocalDBCustomizedLightingEffect> aVarA3 = a();
                j.g(localEffectId, "localEffectId");
                aVarA3.a(localEffectId);
            }
        }
    }

    private final boolean j(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect, LocalDBCustomizedLightingEffect remoteDBCustomizedLightingEffect) {
        if ((localDBCustomizedLightingEffect != null ? localDBCustomizedLightingEffect.getUpdatedOn() : null) == null || remoteDBCustomizedLightingEffect.getUpdatedOn() == null) {
            return true;
        }
        Long updatedOn = remoteDBCustomizedLightingEffect.getUpdatedOn();
        j.g(updatedOn, "remoteDBCustomizedLightingEffect.updatedOn");
        long jLongValue = updatedOn.longValue();
        Long updatedOn2 = localDBCustomizedLightingEffect.getUpdatedOn();
        j.g(updatedOn2, "localDBCustomizedLightingEffect.updatedOn");
        return jLongValue > updatedOn2.longValue();
    }

    @Override // com.tplink.hellotp.util.cache.a
    public fo.a<LocalDBCustomizedLightingEffect> a() {
        return this.storage;
    }

    @Override // com.tplink.hellotp.util.cache.a
    public void b(String str) {
        a.b.a(this, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.util.cache.a
    public <T> void c(final String key, T result) {
        j.h(key, "key");
        if (j.c(key, a.INSTANCE.a())) {
            l(result);
            return;
        }
        if (result instanceof CustomizedEffect) {
            a().d(key, com.tplink.hellotp.data.lightingeffects.custom.b.q((CustomizedEffect) result));
            return;
        }
        boolean z11 = result instanceof ko.b;
        if (z11) {
            ko.b bVar = z11 ? (ko.b) result : null;
            if (bVar != null) {
                bVar.a(new l<CustomizedEffect, pf0.j>() { // from class: com.tplink.hellotp.util.cache.CustomizedEffectDatabaseIOHandler$writeToCache$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(CustomizedEffect customizedEffect) {
                        invoke2(customizedEffect);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(CustomizedEffect it) {
                        j.h(it, "it");
                        this.this$0.a().d(key, com.tplink.hellotp.data.lightingeffects.custom.b.q(it));
                    }
                });
            }
        }
    }

    @Override // com.tplink.hellotp.util.cache.a
    public <T> T d(String key, Class<T> returnDataType) {
        j.h(key, "key");
        j.h(returnDataType, "returnDataType");
        if (j.c(key, a.INSTANCE.a())) {
            T t11 = (T) h();
            if (t11 == null) {
                return null;
            }
            return t11;
        }
        LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect = a().get(key);
        CustomizedEffect customizedEffectJ = localDBCustomizedLightingEffect != null ? com.tplink.hellotp.data.lightingeffects.custom.b.j(localDBCustomizedLightingEffect) : null;
        if (j.c(returnDataType, CustomizedEffect.class)) {
            if (customizedEffectJ instanceof Object) {
                return (T) customizedEffectJ;
            }
            return null;
        }
        if (!j.c(returnDataType, ko.b.class) || customizedEffectJ == null) {
            return null;
        }
        return (T) new Success(customizedEffectJ);
    }

    @Override // com.tplink.hellotp.util.cache.a
    public CachedItem e(String key) {
        j.h(key, "key");
        return null;
    }

    public List<?> h() {
        List<LocalDBCustomizedLightingEffect> all = a().getAll();
        ArrayList arrayList = new ArrayList();
        if (all != null) {
            Iterator<T> it = all.iterator();
            while (it.hasNext()) {
                arrayList.add(com.tplink.hellotp.data.lightingeffects.custom.b.j((LocalDBCustomizedLightingEffect) it.next()));
            }
        }
        return arrayList;
    }

    public final void k(e eVar) {
        this.lightingEffectFilter = eVar;
    }

    public <T> void l(T result) {
        j.f(result, "null cannot be cast to non-null type kotlin.collections.List<com.tplinkra.lightingeffects.model.CustomizedEffect>");
        i((List) result);
    }
}
