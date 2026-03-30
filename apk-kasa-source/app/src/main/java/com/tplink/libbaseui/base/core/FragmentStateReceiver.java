package com.tplink.libbaseui.base.core;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: FragmentStateReceiver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\b\u000e*\u0001,\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005%)-0\u000eB\t\b\u0002¢\u0006\u0004\b7\u00108J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\f\u001a\u00020\u0004H\u0007J\u001c\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\"\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J*\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!R\u001e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0018\u00106\u001a\u00020\u000f*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u00105¨\u00069"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver;", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "Landroid/app/Activity;", "activity", "Lpf0/j;", "k", "q", "Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$b;", "observer", "j", "p", "i", "o", "Landroidx/fragment/app/Fragment;", "f", "", "allowSame", "g", "", NotificationCompat.CATEGORY_MESSAGE, "n", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroid/os/Bundle;", "savedInstanceState", "onFragmentCreated", "Landroid/view/View;", "v", "onFragmentViewCreated", "onFragmentStarted", "onFragmentResumed", "onFragmentPaused", "onFragmentDestroyed", "Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$c;", "helper", "m", "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/ref/WeakReference;", "mCurrentFragment", "", "c", "Ljava/util/List;", "mObservers", "com/tplink/libbaseui/base/core/FragmentStateReceiver$a", "d", "Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$a;", "DEFAULT_OBSERVER", "e", "Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$c;", "mHelper", "Z", "mLogWarnings", "(Landroidx/fragment/app/Fragment;)Z", "isVisibleActually", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FragmentStateReceiver extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FragmentStateReceiver f64108a = new FragmentStateReceiver();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static WeakReference<Fragment> mCurrentFragment = new WeakReference<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final List<b> mObservers = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final a DEFAULT_OBSERVER = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static c mHelper;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final boolean mLogWarnings = false;

    /* JADX INFO: compiled from: FragmentStateReceiver.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/libbaseui/base/core/FragmentStateReceiver$a", "Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$b;", "Landroidx/fragment/app/Fragment;", "f", "Lpf0/j;", "a", "old", AppSettingsData.STATUS_NEW, "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements b {
        a() {
        }

        @Override // com.tplink.libbaseui.base.core.FragmentStateReceiver.b
        public void a(Fragment fragment) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FragmentStateObserver onFragmentForeground: ");
            sb2.append(fragment != null ? fragment.getClass().getSimpleName() : null);
            qb0.a.f("FragmentStateReceiver", sb2.toString());
            c cVar = FragmentStateReceiver.mHelper;
            if (cVar != null) {
                cVar.a(fragment);
            }
        }

        @Override // com.tplink.libbaseui.base.core.FragmentStateReceiver.b
        public void b(Fragment fragment, Fragment fragment2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FragmentStateObserver onFragmentSwitched: ");
            sb2.append(fragment != null ? fragment.getClass().getSimpleName() : null);
            sb2.append(" -> ");
            sb2.append(fragment2 != null ? fragment2.getClass().getSimpleName() : null);
            qb0.a.f("FragmentStateReceiver", sb2.toString());
        }
    }

    /* JADX INFO: compiled from: FragmentStateReceiver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001c\u0010\b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¨\u0006\t"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$b;", "", "Landroidx/fragment/app/Fragment;", "f", "Lpf0/j;", "a", "old", AppSettingsData.STATUS_NEW, "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(Fragment fragment);

        void b(Fragment fragment, Fragment fragment2);
    }

    /* JADX INFO: compiled from: FragmentStateReceiver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$c;", "", "Landroidx/fragment/app/Fragment;", "f", "Lpf0/j;", "a", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a(Fragment fragment);
    }

    /* JADX INFO: compiled from: FragmentStateReceiver.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$d;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "Lpf0/j;", "onBackStackChanged", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentManager;", "a", "Ljava/lang/ref/WeakReference;", "mFragmentManager", "fm", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class d implements FragmentManager.OnBackStackChangedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final WeakReference<FragmentManager> mFragmentManager;

        /* JADX INFO: renamed from: com.tplink.libbaseui.base.core.FragmentStateReceiver$d$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: FragmentStateReceiver.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$d$a;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lpf0/j;", "b", "Landroidx/fragment/app/Fragment;", "fragment", "a", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final void a(Fragment fragment) {
                kotlin.jvm.internal.j.h(fragment, "fragment");
                FragmentManager it = fragment.getChildFragmentManager();
                kotlin.jvm.internal.j.g(it, "it");
                it.addOnBackStackChangedListener(new d(it, null));
            }

            public final void b(FragmentActivity activity) {
                kotlin.jvm.internal.j.h(activity, "activity");
                FragmentManager it = activity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(it, "it");
                it.addOnBackStackChangedListener(new d(it, null));
            }

            private Companion() {
            }
        }

        public /* synthetic */ d(FragmentManager fragmentManager, kotlin.jvm.internal.f fVar) {
            this(fragmentManager);
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            Fragment fragmentPrevious;
            FragmentManager fragmentManager = this.mFragmentManager.get();
            if (fragmentManager == null) {
                return;
            }
            FragmentStateReceiver.f64108a.n("onBackStackChanged: fragments number: " + fragmentManager.getFragments().size());
            List<Fragment> fragments = fragmentManager.getFragments();
            kotlin.jvm.internal.j.g(fragments, "fm.fragments");
            ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    fragmentPrevious = null;
                    break;
                } else {
                    fragmentPrevious = listIterator.previous();
                    if (fragmentPrevious.getView() != null) {
                        break;
                    }
                }
            }
            Fragment fragment = fragmentPrevious;
            if (fragment == null) {
                return;
            }
            FragmentStateReceiver fragmentStateReceiver = FragmentStateReceiver.f64108a;
            fragmentStateReceiver.n("onBackStackChanged: " + fragment.getClass().getSimpleName() + " isVisibleActually: " + fragmentStateReceiver.f(fragment));
            if (kotlin.jvm.internal.j.c(fragment, FragmentStateReceiver.mCurrentFragment.get()) || !fragmentStateReceiver.f(fragment)) {
                return;
            }
            FragmentStateReceiver.h(fragmentStateReceiver, fragment, false, 2, null);
        }

        private d(FragmentManager fragmentManager) {
            this.mFragmentManager = new WeakReference<>(fragmentManager);
        }
    }

    /* JADX INFO: compiled from: FragmentStateReceiver.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0005B\u0019\b\u0002\u0012\u0006\u0010\u0015\u001a\u00020\n\u0012\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$e;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroidx/fragment/app/Fragment;", "fragment", "Lpf0/j;", "a", "onGlobalLayout", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "mFragment", "Landroid/view/View;", "b", "mView", "", "c", "Ljava/lang/String;", "mFragmentName", "", "d", "I", "mFragmentViewVisibility", "v", "f", "<init>", "(Landroid/view/View;Landroidx/fragment/app/Fragment;)V", "e", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final WeakReference<Fragment> mFragment;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final WeakReference<View> mView;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String mFragmentName;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int mFragmentViewVisibility;

        /* JADX INFO: renamed from: com.tplink.libbaseui.base.core.FragmentStateReceiver$e$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: FragmentStateReceiver.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$e$a;", "", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Lpf0/j;", "a", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final void a(Fragment f11, View v11) {
                kotlin.jvm.internal.j.h(f11, "f");
                kotlin.jvm.internal.j.h(v11, "v");
                v11.getViewTreeObserver().addOnGlobalLayoutListener(new e(v11, f11, null));
            }

            private Companion() {
            }
        }

        public /* synthetic */ e(View view, Fragment fragment, kotlin.jvm.internal.f fVar) {
            this(view, fragment);
        }

        private final void a(Fragment fragment) {
            if (fragment == null) {
                return;
            }
            List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
            kotlin.jvm.internal.j.g(fragments, "f.childFragmentManager.fragments");
            for (Fragment it : fragments) {
                FragmentStateReceiver fragmentStateReceiver = FragmentStateReceiver.f64108a;
                kotlin.jvm.internal.j.g(it, "it");
                if (fragmentStateReceiver.f(it)) {
                    FragmentStateReceiver.h(fragmentStateReceiver, it, false, 2, null);
                    a(it);
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view = this.mView.get();
            if (view == null || view.getVisibility() == this.mFragmentViewVisibility) {
                return;
            }
            int visibility = view.getVisibility();
            this.mFragmentViewVisibility = visibility;
            if (visibility == 0) {
                FragmentStateReceiver.h(FragmentStateReceiver.f64108a, this.mFragment.get(), false, 2, null);
                a(this.mFragment.get());
            }
            String str = this.mFragmentViewVisibility == 0 ? "SHOW" : "HIDE";
            FragmentStateReceiver.f64108a.n("Fragment State: " + this.mFragmentName + ' ' + str + "!!!!!!!!");
        }

        private e(View view, Fragment fragment) {
            this.mFragment = new WeakReference<>(fragment);
            this.mView = new WeakReference<>(view);
            this.mFragmentName = fragment.getClass().getSimpleName();
            this.mFragmentViewVisibility = view.getVisibility();
        }
    }

    /* JADX INFO: compiled from: FragmentStateReceiver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$f;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "onPageScrollStateChanged", "position", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "onPageSelected", "Ljava/lang/ref/WeakReference;", "Landroidx/viewpager/widget/PagerAdapter;", "a", "Ljava/lang/ref/WeakReference;", "mAdapter", "adapter", "<init>", "(Landroidx/viewpager/widget/PagerAdapter;)V", "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class f implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final WeakReference<PagerAdapter> mAdapter;

        /* JADX INFO: renamed from: com.tplink.libbaseui.base.core.FragmentStateReceiver$f$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: FragmentStateReceiver.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libbaseui/base/core/FragmentStateReceiver$f$a;", "", "Landroid/view/View;", "v", "Lpf0/j;", "a", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final void a(View v11) {
                PagerAdapter pagerAdapter;
                kotlin.jvm.internal.j.h(v11, "v");
                if (v11 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) v11;
                    int childCount = viewGroup.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = viewGroup.getChildAt(i11);
                        kotlin.jvm.internal.j.g(childAt, "getChildAt(index)");
                        if (childAt instanceof ViewPager) {
                            ViewPager viewPager = (ViewPager) childAt;
                            if (((viewPager.getAdapter() instanceof FragmentPagerAdapter) || (viewPager.getAdapter() instanceof FragmentStatePagerAdapter)) && (pagerAdapter = viewPager.getAdapter()) != null) {
                                kotlin.jvm.internal.j.g(pagerAdapter, "pagerAdapter");
                                viewPager.addOnPageChangeListener(new f(pagerAdapter, null));
                            }
                        }
                        f.INSTANCE.a(childAt);
                    }
                }
            }

            private Companion() {
            }
        }

        public /* synthetic */ f(PagerAdapter pagerAdapter, kotlin.jvm.internal.f fVar) {
            this(pagerAdapter);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            FragmentStateReceiver fragmentStateReceiver = FragmentStateReceiver.f64108a;
            fragmentStateReceiver.n("ViewPager onPageSelected: " + i11);
            PagerAdapter pagerAdapter = this.mAdapter.get();
            if (pagerAdapter instanceof FragmentPagerAdapter) {
                FragmentStateReceiver.h(fragmentStateReceiver, ((FragmentPagerAdapter) pagerAdapter).getItem(i11), false, 2, null);
            } else if (pagerAdapter instanceof FragmentStatePagerAdapter) {
                FragmentStateReceiver.h(fragmentStateReceiver, ((FragmentStatePagerAdapter) pagerAdapter).getItem(i11), false, 2, null);
            }
        }

        private f(PagerAdapter pagerAdapter) {
            this.mAdapter = new WeakReference<>(pagerAdapter);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    private FragmentStateReceiver() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f(Fragment fragment) {
        return (fragment.isHidden() || !fragment.getUserVisibleHint() || fragment.getView() == null) ? false : true;
    }

    private final void g(Fragment fragment, boolean z11) {
        if (z11 || mCurrentFragment.get() == null || fragment == null || !kotlin.jvm.internal.j.c(mCurrentFragment.get(), fragment)) {
            for (b bVar : mObservers) {
                if (bVar != null) {
                    bVar.a(fragment);
                }
                if (bVar != null) {
                    bVar.b(mCurrentFragment.get(), fragment);
                }
            }
            mCurrentFragment = new WeakReference<>(fragment);
        }
    }

    static /* synthetic */ void h(FragmentStateReceiver fragmentStateReceiver, Fragment fragment, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        fragmentStateReceiver.g(fragment, z11);
    }

    public static final void i() {
        j(DEFAULT_OBSERVER);
    }

    public static final void j(b bVar) {
        if (bVar != null) {
            List<b> list = mObservers;
            if (list.contains(bVar)) {
                return;
            }
            list.add(bVar);
        }
    }

    public static final void k(Activity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(f64108a, true);
            d.INSTANCE.b(fragmentActivity);
            final View viewFindViewById = fragmentActivity.getWindow().getDecorView().findViewById(R.id.content);
            if (viewFindViewById != null) {
                viewFindViewById.post(new Runnable() { // from class: com.tplink.libbaseui.base.core.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentStateReceiver.l(viewFindViewById);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(View it) {
        kotlin.jvm.internal.j.h(it, "$it");
        f.INSTANCE.a(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(String str) {
        if (mLogWarnings) {
            qb0.a.q("FragmentStateReceiver", str);
        }
    }

    public static final void o() {
        p(DEFAULT_OBSERVER);
    }

    public static final void p(b bVar) {
        if (bVar != null) {
            mObservers.remove(bVar);
        }
    }

    public static final void q(Activity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(f64108a);
        }
    }

    public final void m(c helper) {
        kotlin.jvm.internal.j.h(helper, "helper");
        mHelper = helper;
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentCreated(FragmentManager fm2, Fragment f11, Bundle bundle) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(f11, "f");
        n("Fragment State: " + f11.getClass().getSimpleName() + " Created!!!!!!!!!");
        d.INSTANCE.a(f11);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDestroyed(FragmentManager fm2, Fragment f11) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(f11, "f");
        n("Fragment State: " + f11.getClass().getSimpleName() + " Destroyed!!!!!!!!!");
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPaused(FragmentManager fm2, Fragment f11) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(f11, "f");
        n("Fragment State: " + f11.getClass().getSimpleName() + " Paused!!!!!!!!!");
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(FragmentManager fm2, Fragment f11) {
        boolean z11;
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(f11, "f");
        n("Fragment State: " + f11.getClass().getSimpleName() + " Resumed!!!!!!!!!");
        Fragment parentFragment = f11;
        while (true) {
            if (parentFragment == null) {
                z11 = true;
                break;
            } else {
                if (!f(parentFragment)) {
                    z11 = false;
                    break;
                }
                parentFragment = parentFragment.getParentFragment();
            }
        }
        if (z11) {
            n("Fragment State: " + f11.getClass().getSimpleName() + " Resumed & VISIBLE & UserVisibleHint");
            g(f11, true);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStarted(FragmentManager fm2, Fragment f11) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(f11, "f");
        n("Fragment State: " + f11.getClass().getSimpleName() + " Started!!!!!!!!!");
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewCreated(FragmentManager fm2, Fragment f11, View v11, Bundle bundle) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(f11, "f");
        kotlin.jvm.internal.j.h(v11, "v");
        e.INSTANCE.a(f11, v11);
        f.INSTANCE.a(v11);
    }
}
