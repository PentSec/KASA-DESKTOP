package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class LoadingView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoadingViewStatus f53443a;

    public enum LoadingViewStatus {
        SHOWN,
        HIDDEN
    }

    public LoadingView(Context context) {
        super(context);
        this.f53443a = LoadingViewStatus.HIDDEN;
        b(context);
    }

    private void b(Context context) {
        LayoutInflater.from(context);
        setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.d7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoadingView.c(view);
            }
        });
    }

    public LoadingViewStatus getStatus() {
        return this.f53443a;
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f53443a = LoadingViewStatus.HIDDEN;
        b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(View view) {
    }
}
