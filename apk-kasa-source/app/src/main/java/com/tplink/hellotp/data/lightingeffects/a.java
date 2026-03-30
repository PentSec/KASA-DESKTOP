package com.tplink.hellotp.data.lightingeffects;

import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightEffectTransUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/a;", "", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "b", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffectTemplate;", "predefinedEffectTemplate", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "c", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10787a = new a();

    private a() {
    }

    public static final CustomizedEffect a(com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect effect) {
        j.h(effect, "effect");
        Object objB = xc0.b.b(xc0.b.g(effect), CustomizedEffect.class);
        j.g(objB, "fromJson(GsonUtils.toJso…omizedEffect::class.java)");
        return (CustomizedEffect) objB;
    }

    public static final com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect b(CustomizedEffect effect) {
        j.h(effect, "effect");
        Object objB = xc0.b.b(xc0.b.g(effect), com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect.class);
        j.g(objB, "fromJson(GsonUtils.toJso…omizedEffect::class.java)");
        return (com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect) objB;
    }

    public static final PredefinedEffectTemplate c(com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate predefinedEffectTemplate) {
        j.h(predefinedEffectTemplate, "predefinedEffectTemplate");
        Object objB = xc0.b.b(xc0.b.g(predefinedEffectTemplate), PredefinedEffectTemplate.class);
        j.g(objB, "fromJson(GsonUtils.toJso…fectTemplate::class.java)");
        return (PredefinedEffectTemplate) objB;
    }

    public static final PredefinedEffect d(com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect effect) {
        j.h(effect, "effect");
        Object objB = xc0.b.b(xc0.b.g(effect), PredefinedEffect.class);
        j.g(objB, "fromJson(GsonUtils.toJso…efinedEffect::class.java)");
        return (PredefinedEffect) objB;
    }
}
