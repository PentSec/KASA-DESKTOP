package com.tplink.hellotp.features.device.detail.light.preset_old.recent;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ViewFlipper;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorItemViewModel;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorView;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LightRecentSelectionView extends PresetSelectorView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LightRecentEmptyView f14391g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewFlipper f14392i;

    public LightRecentSelectionView(Context context) {
        super(context);
    }

    private void j(boolean z11) {
        if (z11) {
            this.f14392i.setDisplayedChild(0);
        } else {
            this.f14392i.setDisplayedChild(1);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorView
    public void h(List<PresetSelectorItemViewModel> list) {
        super.h(list);
        j(!list.isEmpty());
    }

    public void i(List<PresetSelectorItemViewModel> list, DeviceContext deviceContext) {
        h(list);
        this.f14391g.b(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorView, android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f14392i = (ViewFlipper) findViewById(i.content_view_switcher);
        this.f14391g = (LightRecentEmptyView) findViewById(i.empty_view);
    }

    public LightRecentSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LightRecentSelectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
