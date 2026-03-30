package com.tplink.libbaseui.base.core;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.List;

/* JADX INFO: compiled from: FragmentBackListener.java */
/* JADX INFO: loaded from: classes6.dex */
public interface o {

    /* JADX INFO: compiled from: FragmentBackListener.java */
    public static class a {
        public static boolean a(Fragment fragment) {
            return c(fragment.getChildFragmentManager());
        }

        public static boolean b(FragmentActivity fragmentActivity) {
            return c(fragmentActivity.getSupportFragmentManager());
        }

        private static boolean c(FragmentManager fragmentManager) {
            List<Fragment> fragments = fragmentManager.getFragments();
            if (fragments == null) {
                return false;
            }
            for (int size = fragments.size() - 1; size >= 0; size--) {
                if (d(fragments.get(size))) {
                    return true;
                }
            }
            if (fragmentManager.getBackStackEntryCount() <= 0) {
                return false;
            }
            fragmentManager.popBackStack();
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static boolean d(Fragment fragment) {
            return fragment != 0 && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof o) && ((o) fragment).onBackPressed();
        }
    }

    boolean onBackPressed();
}
