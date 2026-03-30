package com.tplink.hellotp.features.device.devicepicker;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import com.tplinkra.scenes.impl.IOTScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class ScenePickerFragment extends AbstractDevicePickerFragment<IOTScene> {
    public static ScenePickerFragment Ed(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ITEM_ID", str);
        ScenePickerFragment scenePickerFragment = new ScenePickerFragment();
        scenePickerFragment.setArguments(bundle);
        return scenePickerFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    AbstractDevicePickerAdapter Ad() {
        return new ScenePickerAdapter(getActivity(), this.f15244o, yd("EXTRA_ITEM_ID"));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    public void Dd() {
        super.Dd();
        Toolbar toolbar = this.f15240f;
        if (toolbar != null) {
            toolbar.setTitle(p.scene_picker_title);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<a> td(List<IOTScene> list) {
        this.f15244o = new ArrayList();
        Iterator<IOTScene> it = list.iterator();
        while (it.hasNext()) {
            this.f15244o.add(a.d(it.next(), getActivity()));
        }
        return this.f15244o;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<IOTScene> ud() {
        return this.f21517a.n().a().e();
    }
}
