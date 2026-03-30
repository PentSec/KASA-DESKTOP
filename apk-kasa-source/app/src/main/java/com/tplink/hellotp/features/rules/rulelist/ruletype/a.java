package com.tplink.hellotp.features.rules.rulelist.ruletype;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import u7.i;
import u7.j;
import um.c;

/* JADX INFO: compiled from: RuleTypeListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends c<RuleTypeItemViewModel> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f20508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f20509c;

    /* JADX INFO: compiled from: RuleTypeListAdapter.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f20510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f20511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f20512c;

        private b() {
        }
    }

    public a(List<RuleTypeItemViewModel> list, Context context) {
        super(list);
        this.f20508b = context;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.f20508b).inflate(j.item_rule_type, viewGroup, false);
            b bVar = new b();
            this.f20509c = bVar;
            bVar.f20510a = (TextView) view.findViewById(i.rule_type_name);
            this.f20509c.f20511b = (TextView) view.findViewById(i.rule_type_text);
            this.f20509c.f20512c = (ImageView) view.findViewById(i.rule_type_image);
            view.setTag(this.f20509c);
        } else {
            this.f20509c = (b) view.getTag();
        }
        RuleTypeItemViewModel item = getItem(i11);
        this.f20509c.f20510a.setText(item.d());
        this.f20509c.f20511b.setText(item.e());
        this.f20509c.f20512c.setImageResource(item.c());
        return view;
    }
}
