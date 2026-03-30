package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithNoteTitle extends BaseInstallGuideView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f20725g;

    public InstallGuideItemWithNoteTitle(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        super.a(aVar);
        if (aVar instanceof c) {
            c cVar = (c) aVar;
            this.f20724f.setText(cVar.h());
            this.f20725g.setText(cVar.g());
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20724f = (TextView) findViewById(u7.i.note_title);
        this.f20725g = (TextView) findViewById(u7.i.note_text);
    }

    public InstallGuideItemWithNoteTitle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithNoteTitle(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
