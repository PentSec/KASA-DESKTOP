package com.tplink.libbaseui.base.utils;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;

/* JADX INFO: compiled from: FragmentUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {
    public static void a(FragmentActivity fragmentActivity, int i11, String str) {
        if (fragmentActivity.getSupportFragmentManager().findFragmentById(i11) == null) {
            Fragment fragmentInstantiate = Fragment.instantiate(fragmentActivity, str);
            Bundle extras = fragmentActivity.getIntent().getExtras();
            if (extras != null) {
                fragmentInstantiate.setArguments(extras);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(i11, fragmentInstantiate);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
