package hr;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: hr.e, reason: from toString */
/* JADX INFO: compiled from: PredefinedEffectsItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u0000 \f2\u00020\u0001:\u00014B#\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b2\u00103J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010*\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00100\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010,\u001a\u0004\b\u0011\u0010-\"\u0004\b.\u0010/R\u0013\u00101\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\r¨\u00065"}, d2 = {"Lhr/e;", "Lir/a;", "", "toString", "", "hashCode", "", "other", "", "equals", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "c", "I", "d", "()I", "imgId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "e", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "l", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;)V", "predefinedEffect", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "g", "()Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "m", "(Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;)V", "presetLightingEffectData", "f", "Z", "i", "()Z", "j", "(Z)V", "isDaylight", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "()Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "k", "(Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;)V", "daylightState", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "<init>", "(Ljava/lang/String;ILcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class PredefinedEffectsItem extends ir.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int imgId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private PredefinedEffect predefinedEffect;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LightingEffectData presetLightingEffectData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isDaylight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LightStateBean daylightState;

    public /* synthetic */ PredefinedEffectsItem(String str, int i11, PredefinedEffect predefinedEffect, int i12, f fVar) {
        this(str, i11, (i12 & 4) != 0 ? null : predefinedEffect);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LightStateBean getDaylightState() {
        return this.daylightState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getImgId() {
        return this.imgId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PredefinedEffect getPredefinedEffect() {
        return this.predefinedEffect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PredefinedEffectsItem)) {
            return false;
        }
        PredefinedEffectsItem predefinedEffectsItem = (PredefinedEffectsItem) other;
        return j.c(this.title, predefinedEffectsItem.title) && this.imgId == predefinedEffectsItem.imgId && j.c(this.predefinedEffect, predefinedEffectsItem.predefinedEffect);
    }

    public final String f() {
        PredefinedEffect predefinedEffect = this.predefinedEffect;
        if (predefinedEffect != null) {
            return predefinedEffect.getId();
        }
        return null;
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
        int iHashCode = ((this.title.hashCode() * 31) + Integer.hashCode(this.imgId)) * 31;
        PredefinedEffect predefinedEffect = this.predefinedEffect;
        return iHashCode + (predefinedEffect == null ? 0 : predefinedEffect.hashCode());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsDaylight() {
        return this.isDaylight;
    }

    public final void j(boolean z11) {
        this.isDaylight = z11;
    }

    public final void k(LightStateBean lightStateBean) {
        this.daylightState = lightStateBean;
    }

    public final void l(PredefinedEffect predefinedEffect) {
        this.predefinedEffect = predefinedEffect;
    }

    public final void m(LightingEffectData lightingEffectData) {
        this.presetLightingEffectData = lightingEffectData;
    }

    public String toString() {
        return "PredefinedEffectsItem(title=" + this.title + ", imgId=" + this.imgId + ", predefinedEffect=" + this.predefinedEffect + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredefinedEffectsItem(String title, int i11, PredefinedEffect predefinedEffect) {
        super(false);
        j.h(title, "title");
        this.title = title;
        this.imgId = i11;
        this.predefinedEffect = predefinedEffect;
    }
}
