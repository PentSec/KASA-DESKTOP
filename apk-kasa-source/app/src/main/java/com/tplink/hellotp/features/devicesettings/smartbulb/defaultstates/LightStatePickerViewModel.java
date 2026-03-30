package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.a, reason: from toString */
/* JADX INFO: compiled from: LightStatePickerViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/a;", "Lun/b;", "Lcom/tplinkra/iot/devices/common/LightState;", "", "getId", "getName", "", "c", "selected", "Lpf0/j;", "b", "d", "j", "toString", "", "hashCode", "", "other", "equals", "a", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Z", "isSelected", "isSelectable", "<init>", "(Lcom/tplinkra/iot/devices/common/LightState;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class LightStatePickerViewModel implements un.b<LightState> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private LightState lightState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isSelected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectable = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: LightStatePickerViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/a$a;", "", "", "Lcom/tplinkra/iot/devices/common/LightState;", "lightStateList", "", FirebaseAnalytics.Param.INDEX, "b", "selectedIndex", "numOfPresets", "", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/a;", "a", "(Ljava/util/List;Ljava/lang/Integer;I)Ljava/util/List;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final LightState b(List<? extends LightState> lightStateList, int index) {
            if (lightStateList == null) {
                return null;
            }
            for (LightState lightState : lightStateList) {
                Integer index2 = lightState.getIndex();
                if (index2 != null && index2.intValue() == index) {
                    return lightState;
                }
            }
            return null;
        }

        public final List<LightStatePickerViewModel> a(List<? extends LightState> lightStateList, Integer selectedIndex, int numOfPresets) {
            LightStatePickerViewModel lightStatePickerViewModel;
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < numOfPresets; i11++) {
                LightState lightStateB = b(lightStateList, i11);
                if (lightStateB == null) {
                    lightStatePickerViewModel = new LightStatePickerViewModel(null);
                    lightStatePickerViewModel.isSelectable = false;
                } else {
                    LightStatePickerViewModel lightStatePickerViewModel2 = new LightStatePickerViewModel(lightStateB);
                    if (j.c(lightStateB.getIndex(), selectedIndex)) {
                        lightStatePickerViewModel2.isSelected = true;
                    }
                    lightStatePickerViewModel = lightStatePickerViewModel2;
                }
                arrayList.add(lightStatePickerViewModel);
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public LightStatePickerViewModel(LightState lightState) {
        this.lightState = lightState;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.isSelected = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsSelectable() {
        return this.isSelectable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LightStatePickerViewModel) && j.c(this.lightState, ((LightStatePickerViewModel) other).lightState);
    }

    @Override // un.b
    public String getId() {
        return "";
    }

    @Override // un.b
    public String getName() {
        return "";
    }

    public int hashCode() {
        LightState lightState = this.lightState;
        if (lightState == null) {
            return 0;
        }
        return lightState.hashCode();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public LightState getLightState() {
        return this.lightState;
    }

    public String toString() {
        return "LightStatePickerViewModel(lightState=" + this.lightState + ')';
    }
}
