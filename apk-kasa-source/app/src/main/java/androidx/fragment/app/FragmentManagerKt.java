package androidx.fragment.app;

import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: FragmentManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086\b\u001a+\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086\b\u001a5\u0010\n\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0087\b¨\u0006\u000b"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "", "allowStateLoss", "Lkotlin/Function1;", "Landroidx/fragment/app/FragmentTransaction;", "Lpf0/j;", "body", "commit", "commitNow", "now", "transaction", "fragment-ktx_release"}, k = 2, mv = {1, 4, 0})
public final class FragmentManagerKt {
    public static final void commit(FragmentManager commit, boolean z11, l<? super FragmentTransaction, j> body) {
        kotlin.jvm.internal.j.i(commit, "$this$commit");
        kotlin.jvm.internal.j.i(body, "body");
        FragmentTransaction fragmentTransactionBeginTransaction = commit.beginTransaction();
        kotlin.jvm.internal.j.d(fragmentTransactionBeginTransaction, "beginTransaction()");
        body.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static /* synthetic */ void commit$default(FragmentManager commit, boolean z11, l body, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        kotlin.jvm.internal.j.i(commit, "$this$commit");
        kotlin.jvm.internal.j.i(body, "body");
        FragmentTransaction fragmentTransactionBeginTransaction = commit.beginTransaction();
        kotlin.jvm.internal.j.d(fragmentTransactionBeginTransaction, "beginTransaction()");
        body.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static final void commitNow(FragmentManager commitNow, boolean z11, l<? super FragmentTransaction, j> body) {
        kotlin.jvm.internal.j.i(commitNow, "$this$commitNow");
        kotlin.jvm.internal.j.i(body, "body");
        FragmentTransaction fragmentTransactionBeginTransaction = commitNow.beginTransaction();
        kotlin.jvm.internal.j.d(fragmentTransactionBeginTransaction, "beginTransaction()");
        body.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    public static /* synthetic */ void commitNow$default(FragmentManager commitNow, boolean z11, l body, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        kotlin.jvm.internal.j.i(commitNow, "$this$commitNow");
        kotlin.jvm.internal.j.i(body, "body");
        FragmentTransaction fragmentTransactionBeginTransaction = commitNow.beginTransaction();
        kotlin.jvm.internal.j.d(fragmentTransactionBeginTransaction, "beginTransaction()");
        body.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    public static final void transaction(FragmentManager transaction, boolean z11, boolean z12, l<? super FragmentTransaction, j> body) {
        kotlin.jvm.internal.j.i(transaction, "$this$transaction");
        kotlin.jvm.internal.j.i(body, "body");
        FragmentTransaction fragmentTransactionBeginTransaction = transaction.beginTransaction();
        kotlin.jvm.internal.j.d(fragmentTransactionBeginTransaction, "beginTransaction()");
        body.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            if (z12) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.commitNow();
                return;
            }
        }
        if (z12) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static /* synthetic */ void transaction$default(FragmentManager transaction, boolean z11, boolean z12, l body, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        kotlin.jvm.internal.j.i(transaction, "$this$transaction");
        kotlin.jvm.internal.j.i(body, "body");
        FragmentTransaction fragmentTransactionBeginTransaction = transaction.beginTransaction();
        kotlin.jvm.internal.j.d(fragmentTransactionBeginTransaction, "beginTransaction()");
        body.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            if (z12) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.commitNow();
                return;
            }
        }
        if (z12) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
