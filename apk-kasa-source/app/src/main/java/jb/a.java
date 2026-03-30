package jb;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: PersonDetectionFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f79926b;

    private List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802b = new b.C0802b();
        int i12 = p.person_detection_ftt_person_detection_title;
        arrayList.add(bVarG.i(c0802b.f0(context.getString(i12)).c0(context.getString(p.person_detection_ftt_person_detection_detail_1)).W("svg/featuretutorial/camera/persondetection/person_detection_tutorial_one.svg").E()).e());
        arrayList.add(new c.b().g(Integer.valueOf(i11)).i(new b.C0802b().f0(context.getString(i12)).c0(context.getString(p.person_detection_ftt_person_detection_detail_2)).W("svg/featuretutorial/camera/persondetection/person_detection_tutorial_two.svg").E()).e());
        return arrayList;
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f79926b = arrayList;
        arrayList.addAll(h(context));
        return this.f79926b;
    }

    @Override // qi.c
    public List<ti.b> b() {
        return this.f79926b;
    }

    @Override // ih.a, ih.b
    public boolean c(int i11) {
        return false;
    }
}
