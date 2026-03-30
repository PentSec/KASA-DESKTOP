package com.tplink.libtpinappmessaging.windowmanager;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: WindowTaskManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager;", "", "Landroid/app/Activity;", "activity", "", "h", "Landroidx/fragment/app/FragmentManager;", "manager", "Lpf0/j;", "i", "Lcom/tplink/libtpinappmessaging/windowmanager/c;", "f", "windowWrapper", "g", "d", "e", "Ljava/util/TreeMap;", "", "a", "Ljava/util/TreeMap;", "windows", "b", "Z", PreviewAudio.AUDIO_ENABLE, "<init>", "()V", "c", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class WindowTaskManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f<WindowTaskManager> f69861d = kotlin.b.a(LazyThreadSafetyMode.SYNCHRONIZED, new yf0.a<WindowTaskManager>() { // from class: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WindowTaskManager invoke() {
            return new WindowTaskManager(null);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TreeMap<String, com.tplink.libtpinappmessaging.windowmanager.c> windows;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean enable;

    /* JADX INFO: renamed from: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WindowTaskManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$a;", "", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager;", "instance$delegate", "Lpf0/f;", "a", "()Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager;", "instance", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final WindowTaskManager a() {
            return (WindowTaskManager) WindowTaskManager.f69861d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: WindowTaskManager.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$b", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Lpf0/j;", "onDismiss", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements com.tplink.libtpinappmessaging.windowmanager.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tplink.libtpinappmessaging.windowmanager.c f69864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WindowTaskManager f69865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f69866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FragmentManager f69867d;

        b(com.tplink.libtpinappmessaging.windowmanager.c cVar, WindowTaskManager windowTaskManager, Activity activity, FragmentManager fragmentManager) {
            this.f69864a = cVar;
            this.f69865b = windowTaskManager;
            this.f69866c = activity;
            this.f69867d = fragmentManager;
        }

        @Override // com.tplink.libtpinappmessaging.windowmanager.b
        public void onDismiss() {
            a window = this.f69864a.getWindow();
            j.e(window);
            if (j.c(window.Q4(), this.f69864a.getWindowName())) {
                this.f69864a.g(false);
                TreeMap treeMap = this.f69865b.windows;
                String windowName = this.f69864a.getWindowName();
                j.e(windowName);
                treeMap.remove(windowName);
                if (this.f69864a.getAutoShowNext()) {
                    this.f69865b.i(this.f69866c, this.f69867d);
                }
            }
        }
    }

    /* JADX INFO: compiled from: WindowTaskManager.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$c", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Lpf0/j;", "onDismiss", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements com.tplink.libtpinappmessaging.windowmanager.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tplink.libtpinappmessaging.windowmanager.c f69868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WindowTaskManager f69869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f69870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FragmentManager f69871d;

        c(com.tplink.libtpinappmessaging.windowmanager.c cVar, WindowTaskManager windowTaskManager, Activity activity, FragmentManager fragmentManager) {
            this.f69868a = cVar;
            this.f69869b = windowTaskManager;
            this.f69870c = activity;
            this.f69871d = fragmentManager;
        }

        @Override // com.tplink.libtpinappmessaging.windowmanager.b
        public void onDismiss() {
            a window = this.f69868a.getWindow();
            j.e(window);
            if (j.c(window.Q4(), this.f69868a.getWindowName())) {
                this.f69868a.g(false);
                TreeMap treeMap = this.f69869b.windows;
                String windowName = this.f69868a.getWindowName();
                j.e(windowName);
                treeMap.remove(windowName);
                if (this.f69868a.getAutoShowNext()) {
                    this.f69869b.i(this.f69870c, this.f69871d);
                }
            }
        }
    }

    public /* synthetic */ WindowTaskManager(kotlin.jvm.internal.f fVar) {
        this();
    }

    private final com.tplink.libtpinappmessaging.windowmanager.c f() {
        Iterator<Map.Entry<String, com.tplink.libtpinappmessaging.windowmanager.c>> it = this.windows.entrySet().iterator();
        int priority = -1;
        int i11 = 0;
        com.tplink.libtpinappmessaging.windowmanager.c cVar = null;
        while (it.hasNext()) {
            com.tplink.libtpinappmessaging.windowmanager.c value = it.next().getValue();
            if (i11 == 0) {
                if (value != null) {
                    priority = value.getPriority();
                }
            } else if (value == null || value.getPriority() <= priority) {
                i11++;
            } else {
                priority = value.getPriority();
            }
            cVar = value;
            i11++;
        }
        if (cVar != null) {
            return this.windows.get(cVar.getWindowName());
        }
        return null;
    }

    private final synchronized boolean g(com.tplink.libtpinappmessaging.windowmanager.c windowWrapper) {
        boolean z11;
        Map.Entry<String, com.tplink.libtpinappmessaging.windowmanager.c> next;
        Iterator<Map.Entry<String, com.tplink.libtpinappmessaging.windowmanager.c>> it = this.windows.entrySet().iterator();
        do {
            z11 = false;
            if (!it.hasNext()) {
                return false;
            }
            next = it.next();
        } while (windowWrapper == null);
        if (windowWrapper.getWindowName() != null) {
            com.tplink.libtpinappmessaging.windowmanager.c value = next.getValue();
            if (j.c(value != null ? value.getWindowName() : null, windowWrapper.getWindowName())) {
                z11 = true;
            }
        }
        return z11;
    }

    private final boolean h(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(Activity activity, FragmentManager fragmentManager) {
        com.tplink.libtpinappmessaging.windowmanager.c cVarF;
        if (!this.enable || (cVarF = f()) == null || cVarF.getIsWindowShow() || !cVarF.getIsCanShow() || cVarF.getWindow() == null) {
            return;
        }
        cVarF.g(true);
        a window = cVarF.getWindow();
        j.e(window);
        window.Y5(new c(cVarF, this, activity, fragmentManager));
        a window2 = cVarF.getWindow();
        j.e(window2);
        window2.Z9(activity, fragmentManager);
    }

    public final synchronized void d(com.tplink.libtpinappmessaging.windowmanager.c cVar) {
        if (cVar != null) {
            if (g(cVar)) {
                return;
            }
            String windowName = cVar.getWindowName();
            if (windowName != null) {
                this.windows.put(windowName, cVar);
            }
        }
    }

    public final synchronized void e(Activity activity, FragmentManager manager) {
        a window;
        j.h(activity, "activity");
        j.h(manager, "manager");
        if (this.enable) {
            com.tplink.libtpinappmessaging.windowmanager.c cVarF = f();
            if (cVarF != null && !cVarF.getIsWindowShow() && cVarF.getIsCanShow() && (window = cVarF.getWindow()) != null && h(activity)) {
                cVarF.g(true);
                a window2 = cVarF.getWindow();
                j.e(window2);
                window2.Y5(new b(cVarF, this, activity, manager));
                window.Z9(activity, manager);
            }
        }
    }

    private WindowTaskManager() {
        this.windows = new TreeMap<>();
        this.enable = true;
    }
}
