package com.tplink.libwidgetui.multishortcutswidget;

import android.content.Intent;
import android.widget.RemoteViewsService;

/* JADX INFO: loaded from: classes6.dex */
public class MultiShortcutsRemoteViewsService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        qb0.a.d("MultiShortcutsRemoteViewsService", "onGetViewFactory ");
        return new d(getApplicationContext(), intent);
    }
}
