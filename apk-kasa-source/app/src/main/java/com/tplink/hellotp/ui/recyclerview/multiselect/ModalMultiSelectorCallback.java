package com.tplink.hellotp.ui.recyclerview.multiselect;

import android.view.Menu;
import androidx.appcompat.view.ActionMode;
import wn.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ModalMultiSelectorCallback implements ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f22683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22684b;

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        if (this.f22684b) {
            this.f22683a.c();
        }
        this.f22683a.h(true);
        return false;
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        this.f22683a.h(false);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
