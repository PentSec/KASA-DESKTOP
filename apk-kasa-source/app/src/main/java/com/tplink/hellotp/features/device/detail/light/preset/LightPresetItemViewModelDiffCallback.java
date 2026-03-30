package com.tplink.hellotp.features.device.detail.light.preset;

import androidx.recyclerview.widget.DiffUtil;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightPresetItemViewModelDiffCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\b\u001a\u00020\u00072\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetItemViewModelDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "", "", "oldColorList", "newColorList", "", "c", "oldItem", "newItem", "b", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetItemViewModelDiffCallback extends DiffUtil.ItemCallback<LightPresetSelectionItemViewModel> {
    private final boolean c(List<Integer> oldColorList, List<Integer> newColorList) {
        if (!j.c(oldColorList != null ? Integer.valueOf(oldColorList.size()) : null, newColorList != null ? Integer.valueOf(newColorList.size()) : null)) {
            return false;
        }
        int size = oldColorList != null ? oldColorList.size() : 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (!j.c(oldColorList != null ? oldColorList.get(i11) : null, newColorList != null ? newColorList.get(i11) : null)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(LightPresetSelectionItemViewModel oldItem, LightPresetSelectionItemViewModel newItem) {
        LightingEffectStateMeta lightingEffectState;
        LightingEffectStateMeta lightingEffectState2;
        LightingEffectStateMeta lightingEffectState3;
        LightingEffectStateMeta lightingEffectState4;
        LightingEffectStateMeta lightingEffectState5;
        LightingEffectStateMeta lightingEffectState6;
        LightingEffectStateMeta lightingEffectState7;
        LightingEffectStateMeta lightingEffectState8;
        j.h(oldItem, "oldItem");
        j.h(newItem, "newItem");
        LightState lightState = oldItem.getLightState();
        Integer brightness = lightState != null ? lightState.getBrightness() : null;
        LightState lightState2 = newItem.getLightState();
        if (j.c(brightness, lightState2 != null ? lightState2.getBrightness() : null)) {
            LightState lightState3 = oldItem.getLightState();
            String id2 = (lightState3 == null || (lightingEffectState8 = lightState3.getLightingEffectState()) == null) ? null : lightingEffectState8.getId();
            LightState lightState4 = newItem.getLightState();
            if (j.c(id2, (lightState4 == null || (lightingEffectState7 = lightState4.getLightingEffectState()) == null) ? null : lightingEffectState7.getId())) {
                LightState lightState5 = oldItem.getLightState();
                String imageUrl = (lightState5 == null || (lightingEffectState6 = lightState5.getLightingEffectState()) == null) ? null : lightingEffectState6.getImageUrl();
                LightState lightState6 = newItem.getLightState();
                if (j.c(imageUrl, (lightState6 == null || (lightingEffectState5 = lightState6.getLightingEffectState()) == null) ? null : lightingEffectState5.getImageUrl())) {
                    LightState lightState7 = oldItem.getLightState();
                    String name = (lightState7 == null || (lightingEffectState4 = lightState7.getLightingEffectState()) == null) ? null : lightingEffectState4.getName();
                    LightState lightState8 = newItem.getLightState();
                    if (j.c(name, (lightState8 == null || (lightingEffectState3 = lightState8.getLightingEffectState()) == null) ? null : lightingEffectState3.getName())) {
                        LightState lightState9 = oldItem.getLightState();
                        List<Integer> colorList = (lightState9 == null || (lightingEffectState2 = lightState9.getLightingEffectState()) == null) ? null : lightingEffectState2.getColorList();
                        LightState lightState10 = newItem.getLightState();
                        if (c(colorList, (lightState10 == null || (lightingEffectState = lightState10.getLightingEffectState()) == null) ? null : lightingEffectState.getColorList())) {
                            LightState editLightState = oldItem.getEditLightState();
                            Integer brightness2 = editLightState != null ? editLightState.getBrightness() : null;
                            LightState editLightState2 = newItem.getEditLightState();
                            if (j.c(brightness2, editLightState2 != null ? editLightState2.getBrightness() : null) && oldItem.getIsEditMode() == newItem.getIsEditMode() && oldItem.getIsSelected() == newItem.getIsSelected() && oldItem.getIsEditable() == newItem.getIsEditable() && oldItem.getIsSelectable() == newItem.getIsSelectable() && oldItem.getIsLoading() == newItem.getIsLoading() && oldItem.getButtonImageRes() == newItem.getButtonImageRes() && j.c(oldItem.getButtonColor(), newItem.getButtonColor()) && j.c(oldItem.getEditButtonColor(), newItem.getEditButtonColor()) && oldItem.getIndicatorImageRes() == newItem.getIndicatorImageRes() && j.c(oldItem.getId(), newItem.getId())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(LightPresetSelectionItemViewModel oldItem, LightPresetSelectionItemViewModel newItem) {
        j.h(oldItem, "oldItem");
        j.h(newItem, "newItem");
        return j.c(oldItem.getId(), newItem.getId());
    }
}
