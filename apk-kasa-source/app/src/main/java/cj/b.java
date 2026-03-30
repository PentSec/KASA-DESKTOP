package cj;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: OutdoorSmartPlugOneOutletFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f2037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2038c;

    public b(String str) {
        this.f2038c = str;
    }

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.outdoor_smart_plug_welcome_to_smart_plug_title)).c0(context.getString(p.outdoor_smart_plug_welcome_to_smart_plug_detail)).W("svg/featuretutorial/smartplug/outdoorsmartplug/oneoutlet/welcome_to_outdoor_smart_plug.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_template)).e());
        if (DeviceRegistry.SmartPlug.KP405.equals(this.f2038c)) {
            arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.hs220_ftt_double_tap_title)).c0(context.getString(p.outdoor_smart_plug_double_tap_detail)).F("lottie/featuretutorial/dimmer/double_tap_outdoor_smart_plug.json").M(true).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        }
        c.b bVar = new c.b();
        b.C0802b c0802bF0 = new b.C0802b().f0(context.getString(p.plug_hs107_ftt_scenes_and_actions_title));
        int i11 = p.ftt_scenes_and_actions_message;
        int i12 = p.smart_plug_outdoor_smart_plug;
        arrayList.add(bVar.i(c0802bF0.c0(context.getString(i11, context.getString(i12))).F("lottie/featuretutorial/common/scenes_and_actions.json").M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.plug_hs107_ftt_beyond_kasa_title)).c0(context.getString(p.smart_device_ftt_beyond_kasa_message, context.getString(i12))).W("svg/featuretutorial/common/beyond_kasa.svg").V(context.getString(p.button_get_started)).M(false).E()).g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f2037b = arrayList;
        arrayList.addAll(h(context));
        return h(context);
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f2037b;
    }
}
