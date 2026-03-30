package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideItemWithSubText extends BaseInstallGuideView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f20726f;

    public InstallGuideItemWithSubText(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    public void a(a aVar) {
        super.a(aVar);
        if (aVar instanceof e) {
            this.f20726f.setText(((e) aVar).g());
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20726f = (TextView) findViewById(u7.i.sub_text);
    }

    public InstallGuideItemWithSubText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InstallGuideItemWithSubText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
