package org.greenrobot.eventbus.util;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import mk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class ErrorDialogManager {

    public static class SupportManagerFragment extends Fragment {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f85505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f85506b;

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            throw null;
        }

        public void onEventMainThread(a aVar) {
            if (ErrorDialogManager.c(this.f85506b, aVar)) {
                ErrorDialogManager.b(aVar);
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.executePendingTransactions();
                DialogFragment dialogFragment = (DialogFragment) fragmentManager.findFragmentByTag("de.greenrobot.eventbus.error_dialog");
                if (dialogFragment != null) {
                    dialogFragment.dismiss();
                }
                throw null;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onPause() {
            throw null;
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            if (!this.f85505a) {
                throw null;
            }
            this.f85505a = false;
        }
    }

    protected static void b(a aVar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(Object obj, a aVar) {
        return true;
    }
}
