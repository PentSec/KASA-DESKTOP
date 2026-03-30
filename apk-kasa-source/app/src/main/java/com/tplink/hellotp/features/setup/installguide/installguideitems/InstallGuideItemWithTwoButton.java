package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithTwoButton extends BaseInstallGuideView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Button f20728f;

    public InstallGuideItemWithTwoButton(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        super.a(aVar);
        if (aVar instanceof i) {
            this.f20728f.setText(((i) aVar).g());
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20728f = (Button) findViewById(u7.i.sec_button);
    }

    public InstallGuideItemWithTwoButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithTwoButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
