package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithThreeButton extends InstallGuideItemWithTwoButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Button f20727g;

    public InstallGuideItemWithThreeButton(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideItemWithTwoButton, com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        super.a(aVar);
        if (aVar instanceof i) {
            this.f20727g.setText(((h) aVar).h());
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideItemWithTwoButton, com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20727g = (Button) findViewById(u7.i.third_button);
    }

    public InstallGuideItemWithThreeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithThreeButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
