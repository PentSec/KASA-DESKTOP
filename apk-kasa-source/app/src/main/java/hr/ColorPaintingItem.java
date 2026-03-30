package hr;

import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: hr.a, reason: from toString */
/* JADX INFO: compiled from: ColorPaintingItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b(\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014R$\u0010\u001f\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0013\u0010'\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\r¨\u0006*"}, d2 = {"Lhr/a;", "Lir/a;", "", "toString", "", "hashCode", "", "other", "", "equals", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "c", "Ljava/util/List;", "()Ljava/util/List;", "colors", "d", "f", "parts", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "setCustomizedEffect", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;)V", "customizedEffect", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "g", "()Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "i", "(Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;)V", "presetLightingEffectData", "effectId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ColorPaintingItem extends ir.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Integer> colors;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Integer> parts;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private CustomizedEffect customizedEffect;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private LightingEffectData presetLightingEffectData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingItem(String title, List<Integer> colors, List<Integer> parts, CustomizedEffect customizedEffect) {
        super(false);
        j.h(title, "title");
        j.h(colors, "colors");
        j.h(parts, "parts");
        this.title = title;
        this.colors = colors;
        this.parts = parts;
        this.customizedEffect = customizedEffect;
    }

    public final List<Integer> c() {
        return this.colors;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CustomizedEffect getCustomizedEffect() {
        return this.customizedEffect;
    }

    public final String e() {
        CustomizedEffect customizedEffect = this.customizedEffect;
        if (customizedEffect != null) {
            return customizedEffect.getId();
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorPaintingItem)) {
            return false;
        }
        ColorPaintingItem colorPaintingItem = (ColorPaintingItem) other;
        return j.c(this.title, colorPaintingItem.title) && j.c(this.colors, colorPaintingItem.colors) && j.c(this.parts, colorPaintingItem.parts) && j.c(this.customizedEffect, colorPaintingItem.customizedEffect);
    }

    public final List<Integer> f() {
        return this.parts;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final LightingEffectData getPresetLightingEffectData() {
        return this.presetLightingEffectData;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.colors.hashCode()) * 31) + this.parts.hashCode()) * 31;
        CustomizedEffect customizedEffect = this.customizedEffect;
        return iHashCode + (customizedEffect == null ? 0 : customizedEffect.hashCode());
    }

    public final void i(LightingEffectData lightingEffectData) {
        this.presetLightingEffectData = lightingEffectData;
    }

    public String toString() {
        return "ColorPaintingItem(title=" + this.title + ", colors=" + this.colors + ", parts=" + this.parts + ", customizedEffect=" + this.customizedEffect + ')';
    }
}
