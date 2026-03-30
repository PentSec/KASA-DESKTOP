package de.greenrobot.event.util;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import ve0.c;
import we0.a;

/* JADX INFO: loaded from: classes7.dex */
public class ErrorDialogManager {

    public static class SupportManagerFragment extends Fragment {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f74653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f74654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f74655c;

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            throw null;
        }

        public void onEventMainThread(a aVar) {
            if (ErrorDialogManager.c(this.f74655c, aVar)) {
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
            this.f74653a.s(this);
            super.onPause();
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            if (!this.f74654b) {
                throw null;
            }
            this.f74654b = false;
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
