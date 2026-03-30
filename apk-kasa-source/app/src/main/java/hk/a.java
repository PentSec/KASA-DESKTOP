package hk;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: LightStripPlacementTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f77450b;

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(context.getString(p.kl430_sharp_turns_clover_title)).c0(context.getString(p.kl430_sharp_turns_clover_messsage)).W("svg/physicalinstallation/light/lightstrip/sharp_turns_clover.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kl430_sharp_turns_hill_title)).c0(context.getString(p.kl430_sharp_turns_hill_messsage)).W("svg/physicalinstallation/light/lightstrip/sharp_turns_hill.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kl430_sharp_corners_title)).c0(context.getString(p.kl430_sharp_corners_messsage)).W("svg/physicalinstallation/light/lightstrip/sharp_corner.svg").E()).g(Integer.valueOf(i11)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f77450b = arrayList;
        arrayList.addAll(h(context));
        return this.f77450b;
    }

    @Override // qi.c
    public List b() {
        return this.f77450b;
    }
}
