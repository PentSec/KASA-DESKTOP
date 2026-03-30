package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithTwoButtonSubText extends InstallGuideItemWithTwoButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f20729g;

    public InstallGuideItemWithTwoButtonSubText(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideItemWithTwoButton, com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        super.a(aVar);
        if (aVar instanceof j) {
            this.f20729g.setText(((j) aVar).h());
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideItemWithTwoButton, com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20729g = (TextView) findViewById(u7.i.sub_text);
    }

    public InstallGuideItemWithTwoButtonSubText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithTwoButtonSubText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
