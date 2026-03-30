package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.f, reason: from toString */
/* JADX INFO: compiled from: ActivityZoneOverviewItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\nB[\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b*\u0010+J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010%\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010!\u001a\u0004\b\n\u0010\"\"\u0004\b#\u0010$R*\u0010'\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b\u0018\u0010\"\"\u0004\b&\u0010$R$\u0010)\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0011\u0010\u001b\"\u0004\b(\u0010\u001d¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "a", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "d", "()Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "setPresetAttribute", "(Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;)V", "presetAttribute", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "refreshSignature", "c", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "setPresetIndex", "(Ljava/lang/Integer;)V", "presetIndex", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "Ljava/util/List;", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "detectAreaList", "i", "personAreaList", "h", "detectionType", "<init>", "(Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ActivityZoneOverviewItemViewModel {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private PresetAttribute presetAttribute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String refreshSignature;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private Integer presetIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private List<DetectArea> detectAreaList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private List<DetectArea> personAreaList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private Integer detectionType;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityZoneOverviewItemViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0007\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0002\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0002R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f$a;", "", "", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "presetAttributes", "", FirebaseAnalytics.Param.INDEX, "c", "size", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "b", "a", "DEFAULT_PRESET_SIZE", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final PresetAttribute c(List<? extends PresetAttribute> presetAttributes, int index) {
            int i11 = 0;
            for (Object obj : presetAttributes) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                PresetAttribute presetAttribute = (PresetAttribute) obj;
                Integer index2 = presetAttribute.getIndex();
                if (index2 != null && index2.intValue() == index) {
                    return presetAttribute;
                }
                i11 = i12;
            }
            return null;
        }

        public final List<ActivityZoneOverviewItemViewModel> a() {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 1; i11 < 5; i11++) {
                arrayList.add(new ActivityZoneOverviewItemViewModel(null, null, Integer.valueOf(i11), null, null, null, 59, null));
            }
            return arrayList;
        }

        public final List<ActivityZoneOverviewItemViewModel> b(int size, List<? extends PresetAttribute> presetAttributes) {
            j.h(presetAttributes, "presetAttributes");
            ArrayList arrayList = new ArrayList();
            int i11 = 1;
            if (1 <= size) {
                while (true) {
                    PresetAttribute presetAttributeC = c(presetAttributes, i11);
                    arrayList.add(presetAttributeC != null ? new ActivityZoneOverviewItemViewModel(presetAttributeC, null, null, null, null, null, 62, null) : new ActivityZoneOverviewItemViewModel(null, null, Integer.valueOf(i11), null, null, null, 59, null));
                    if (i11 == size) {
                        break;
                    }
                    i11++;
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public ActivityZoneOverviewItemViewModel() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final List<DetectArea> a() {
        return this.detectAreaList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getDetectionType() {
        return this.detectionType;
    }

    public final List<DetectArea> c() {
        return this.personAreaList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PresetAttribute getPresetAttribute() {
        return this.presetAttribute;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getPresetIndex() {
        return this.presetIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityZoneOverviewItemViewModel)) {
            return false;
        }
        ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel = (ActivityZoneOverviewItemViewModel) other;
        return j.c(this.presetAttribute, activityZoneOverviewItemViewModel.presetAttribute) && j.c(this.refreshSignature, activityZoneOverviewItemViewModel.refreshSignature) && j.c(this.presetIndex, activityZoneOverviewItemViewModel.presetIndex) && j.c(this.detectAreaList, activityZoneOverviewItemViewModel.detectAreaList) && j.c(this.personAreaList, activityZoneOverviewItemViewModel.personAreaList) && j.c(this.detectionType, activityZoneOverviewItemViewModel.detectionType);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getRefreshSignature() {
        return this.refreshSignature;
    }

    public final void g(List<DetectArea> list) {
        this.detectAreaList = list;
    }

    public final void h(Integer num) {
        this.detectionType = num;
    }

    public int hashCode() {
        PresetAttribute presetAttribute = this.presetAttribute;
        int iHashCode = (presetAttribute == null ? 0 : presetAttribute.hashCode()) * 31;
        String str = this.refreshSignature;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.presetIndex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<DetectArea> list = this.detectAreaList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<DetectArea> list2 = this.personAreaList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.detectionType;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void i(List<DetectArea> list) {
        this.personAreaList = list;
    }

    public final void j(String str) {
        this.refreshSignature = str;
    }

    public String toString() {
        return "ActivityZoneOverviewItemViewModel(presetAttribute=" + this.presetAttribute + ", refreshSignature=" + this.refreshSignature + ", presetIndex=" + this.presetIndex + ", detectAreaList=" + this.detectAreaList + ", personAreaList=" + this.personAreaList + ", detectionType=" + this.detectionType + ')';
    }

    public ActivityZoneOverviewItemViewModel(PresetAttribute presetAttribute, String str, Integer num, List<DetectArea> list, List<DetectArea> list2, Integer num2) {
        this.presetAttribute = presetAttribute;
        this.refreshSignature = str;
        this.presetIndex = num;
        this.detectAreaList = list;
        this.personAreaList = list2;
        this.detectionType = num2;
    }

    public /* synthetic */ ActivityZoneOverviewItemViewModel(PresetAttribute presetAttribute, String str, Integer num, List list, List list2, Integer num2, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : presetAttribute, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? 0 : num, (i11 & 8) != 0 ? null : list, (i11 & 16) == 0 ? list2 : null, (i11 & 32) != 0 ? -1 : num2);
    }
}
