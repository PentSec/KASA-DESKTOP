package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithNote extends BaseInstallGuideView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f20723f;

    public InstallGuideItemWithNote(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        super.a(aVar);
        if (aVar instanceof d) {
            this.f20723f.setText(((d) aVar).g());
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20723f = (TextView) findViewById(u7.i.note_text);
    }

    public InstallGuideItemWithNote(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithNote(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
