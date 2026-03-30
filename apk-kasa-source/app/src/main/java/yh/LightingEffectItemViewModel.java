package yh;

import androidx.annotation.DrawableRes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.h;
import un.b;

/* JADX INFO: renamed from: yh.a, reason: from toString */
/* JADX INFO: compiled from: LightingEffectItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013BI\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\b\b\u0003\u0010#\u001a\u00020\u000f\u0012\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u0013\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0006\u0010\u0011\u001a\u00020\u0006J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\"\u0010#\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lyh/a;", "Lun/b;", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "", "getId", "getName", "", "c", "selected", "Lpf0/j;", "b", "d", "", "other", "equals", "", "hashCode", "k", "toString", "a", "Ljava/lang/String;", AppMeasurementSdk.ConditionalUserProperty.NAME, "h", "()Ljava/lang/String;", LocalDBScene.IMAGEURL, "id", "Z", "e", "selectable", "f", "I", "i", "()I", "l", "(I)V", "indicatorImageRes", "g", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "j", "()Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", MigrationParams.Trait.LIGHTING_EFFECT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILcom/tplinkra/lightingeffects/model/AbstractLightingEffect;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class LightingEffectItemViewModel implements b<AbstractLightingEffect> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean selected;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean selectable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private int indicatorImageRes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final AbstractLightingEffect lightingEffect;

    public LightingEffectItemViewModel(String str, String str2, String id2, boolean z11, boolean z12, @DrawableRes int i11, AbstractLightingEffect lightingEffect) {
        j.h(id2, "id");
        j.h(lightingEffect, "lightingEffect");
        this.name = str;
        this.imageUrl = str2;
        this.id = id2;
        this.selected = z11;
        this.selectable = z12;
        this.indicatorImageRes = i11;
        this.lightingEffect = lightingEffect;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.selected = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getSelected() {
        return this.selected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsSelectable() {
        return this.selectable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(LightingEffectItemViewModel.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.hellotp.features.lightingeffects.overview.common.item.LightingEffectItemViewModel");
        return j.c(this.id, ((LightingEffectItemViewModel) other).id);
    }

    @Override // un.b
    public String getId() {
        return this.id;
    }

    @Override // un.b
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getIndicatorImageRes() {
        return this.indicatorImageRes;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final AbstractLightingEffect getLightingEffect() {
        return this.lightingEffect;
    }

    public final boolean k() {
        return j.c(this.id, "CREATE_NEW_VIEW_MODEL_ID");
    }

    public final void l(int i11) {
        this.indicatorImageRes = i11;
    }

    public String toString() {
        return "LightingEffectItemViewModel(name=" + this.name + ", imageUrl=" + this.imageUrl + ", id=" + this.id + ", selected=" + this.selected + ", selectable=" + this.selectable + ", indicatorImageRes=" + this.indicatorImageRes + ", lightingEffect=" + this.lightingEffect + ')';
    }

    public /* synthetic */ LightingEffectItemViewModel(String str, String str2, String str3, boolean z11, boolean z12, int i11, AbstractLightingEffect abstractLightingEffect, int i12, f fVar) {
        this(str, str2, str3, (i12 & 8) != 0 ? false : z11, (i12 & 16) != 0 ? true : z12, (i12 & 32) != 0 ? h.ic_circle_edit : i11, abstractLightingEffect);
    }
}
