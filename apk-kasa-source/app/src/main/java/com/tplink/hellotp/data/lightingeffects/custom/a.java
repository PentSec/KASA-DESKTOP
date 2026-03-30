package com.tplink.hellotp.data.lightingeffects.custom;

import com.tplinkra.db.android.dao.LocalDBCustomizedEffectDAO;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CustomizedEffectDatabaseStorage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/custom/a;", "Lfo/a;", "Lcom/tplinkra/db/android/model/lightingeffects/LocalDBCustomizedLightingEffect;", "", "key", "item", "Lpf0/j;", "f", "e", "", "getAll", "a", "b", "Lcom/tplinkra/db/android/dao/LocalDBCustomizedEffectDAO;", "Lcom/tplinkra/db/android/dao/LocalDBCustomizedEffectDAO;", "customizedEffectDAO", "<init>", "(Lcom/tplinkra/db/android/dao/LocalDBCustomizedEffectDAO;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements fo.a<LocalDBCustomizedLightingEffect> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LocalDBCustomizedEffectDAO customizedEffectDAO;

    public a(LocalDBCustomizedEffectDAO customizedEffectDAO) {
        j.h(customizedEffectDAO, "customizedEffectDAO");
        this.customizedEffectDAO = customizedEffectDAO;
    }

    @Override // fo.a
    public void a(String key) {
        j.h(key, "key");
        this.customizedEffectDAO.remove(key);
    }

    public void b() {
        this.customizedEffectDAO.removeAll();
    }

    @Override // fo.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LocalDBCustomizedLightingEffect get(String key) {
        j.h(key, "key");
        return this.customizedEffectDAO.getEffect(key);
    }

    @Override // fo.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(String key, LocalDBCustomizedLightingEffect item) {
        j.h(key, "key");
        j.h(item, "item");
        if (this.customizedEffectDAO.exists(key)) {
            this.customizedEffectDAO.update(item);
        } else {
            this.customizedEffectDAO.create(item);
        }
    }

    @Override // fo.a
    public List<LocalDBCustomizedLightingEffect> getAll() {
        return this.customizedEffectDAO.list();
    }
}
