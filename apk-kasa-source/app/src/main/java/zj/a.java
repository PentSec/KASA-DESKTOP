package zj;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: AttachmentHelpTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f93880b;

    private List<ti.b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc200_wall_mount_strong_magnets_title)).c0(context.getString(p.kc200_wall_mount_strong_magnets_detail)).F("lottie/physicalinstallation/outdoorcamera/COP7.1.json").M(true).E()).g(Integer.valueOf(j.fragment_common_page_with_animation_template)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(context.getString(p.kc200_wall_mount_mind_the_wire_title)).c0(context.getString(p.kc200_wall_mount_mind_the_wire_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_7_2.svg").E()).g(Integer.valueOf(j.fragment_common_page_with_svg_template)).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f93880b = arrayList;
        arrayList.addAll(h(context));
        return this.f93880b;
    }

    @Override // qi.c
    public List b() {
        return this.f93880b;
    }
}
