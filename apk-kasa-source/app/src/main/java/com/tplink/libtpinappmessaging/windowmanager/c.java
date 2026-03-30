package com.tplink.libtpinappmessaging.windowmanager;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: WindowWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R$\u0010!\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010(\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%\"\u0004\b&\u0010'R\"\u0010*\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0012\u001a\u0004\b#\u0010\u0013\"\u0004\b)\u0010\u0015¨\u0006/"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/c;", "", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "a", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "c", "()Lcom/tplink/libtpinappmessaging/windowmanager/a;", "setWindow", "(Lcom/tplink/libtpinappmessaging/windowmanager/a;)V", "window", "", "b", "I", "()I", "setPriority", "(I)V", "priority", "", "Z", "()Z", "setAutoShowNext", "(Z)V", "autoShowNext", "d", "e", "setCanShow", "isCanShow", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "getWindowType", "()Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "setWindowType", "(Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;)V", "windowType", "", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "setWindowName", "(Ljava/lang/String;)V", "windowName", "g", "isWindowShow", "Lcom/tplink/libtpinappmessaging/windowmanager/c$a;", "builder", "<init>", "(Lcom/tplink/libtpinappmessaging/windowmanager/c$a;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtpinappmessaging.windowmanager.a window;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int priority;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean autoShowNext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isCanShow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private WindowType windowType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String windowName;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isWindowShow;

    /* JADX INFO: compiled from: WindowWrapper.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b/\u00100J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u000f\u001a\u00020\u000eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u0004\u0018\u00010\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010'\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u0015\u0010$\"\u0004\b-\u0010&¨\u00061"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/c$a;", "", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "window", "k", "", "priority", "h", "", "canShow", "i", "", "windowName", "j", "Lcom/tplink/libtpinappmessaging/windowmanager/c;", "a", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "d", "()Lcom/tplink/libtpinappmessaging/windowmanager/a;", "setWindow$libtpinappmessaging_release", "(Lcom/tplink/libtpinappmessaging/windowmanager/a;)V", "b", "I", "c", "()I", "setPriority$libtpinappmessaging_release", "(I)V", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "f", "()Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "setWindowType$libtpinappmessaging_release", "(Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;)V", "windowType", "Z", "g", "()Z", "setCanShow$libtpinappmessaging_release", "(Z)V", "isCanShow", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "setWindowName$libtpinappmessaging_release", "(Ljava/lang/String;)V", "setAutoShowNext$libtpinappmessaging_release", "autoShowNext", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private com.tplink.libtpinappmessaging.windowmanager.a window;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int priority;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private WindowType windowType;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean isCanShow;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private String windowName;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean autoShowNext = true;

        public final c a() {
            return new c(this, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAutoShowNext() {
            return this.autoShowNext;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPriority() {
            return this.priority;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final com.tplink.libtpinappmessaging.windowmanager.a getWindow() {
            return this.window;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getWindowName() {
            return this.windowName;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final WindowType getWindowType() {
            return this.windowType;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsCanShow() {
            return this.isCanShow;
        }

        public final a h(int priority) {
            this.priority = priority;
            return this;
        }

        public final a i(boolean canShow) {
            this.isCanShow = canShow;
            return this;
        }

        public final a j(String windowName) {
            this.windowName = windowName;
            return this;
        }

        public final a k(com.tplink.libtpinappmessaging.windowmanager.a window) {
            this.window = window;
            return this;
        }
    }

    public /* synthetic */ c(a aVar, f fVar) {
        this(aVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAutoShowNext() {
        return this.autoShowNext;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final com.tplink.libtpinappmessaging.windowmanager.a getWindow() {
        return this.window;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getWindowName() {
        return this.windowName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsCanShow() {
        return this.isCanShow;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsWindowShow() {
        return this.isWindowShow;
    }

    public final void g(boolean z11) {
        this.isWindowShow = z11;
    }

    private c(a aVar) {
        this.autoShowNext = true;
        this.window = aVar.getWindow();
        this.priority = aVar.getPriority();
        this.windowType = aVar.getWindowType();
        this.isCanShow = aVar.getIsCanShow();
        this.windowName = aVar.getWindowName();
        this.autoShowNext = aVar.getAutoShowNext();
    }
}
