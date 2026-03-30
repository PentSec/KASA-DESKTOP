package com.tplink.iot.devicecommon.feature;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PAGViewFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u0006B\u0019\b\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/PAGViewFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lpf0/j;", "onResume", "onPause", "Lorg/libpag/PAGView;", "a", "Lorg/libpag/PAGView;", "mPagView", "Landroidx/lifecycle/LifecycleOwner;", "owner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lorg/libpag/PAGView;)V", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PAGViewFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final yf0.l<PAGView, pf0.j> f39098c = new yf0.l<PAGView, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.PAGViewFeature$Companion$CommonConfig$1
        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(PAGView pAGView) {
            invoke2(pAGView);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(PAGView pAGView) {
            kotlin.jvm.internal.j.h(pAGView, "$this$null");
            pAGView.setRepeatCount(0);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final PAGView mPagView;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.PAGViewFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PAGViewFeature.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u0007J6\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u0007R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/PAGViewFeature$a;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lorg/libpag/PAGView;", "pagView", "", "pagFilePath", "Lkotlin/Function1;", "Lpf0/j;", "config", "Lcom/tplink/iot/devicecommon/feature/PAGViewFeature;", "b", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "a", "CommonConfig", "Lyf0/l;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PAGViewFeature c(Companion companion, AppCompatActivity appCompatActivity, PAGView pAGView, String str, yf0.l lVar, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                lVar = PAGViewFeature.f39098c;
            }
            return companion.a(appCompatActivity, pAGView, str, lVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PAGViewFeature d(Companion companion, Fragment fragment, PAGView pAGView, String str, yf0.l lVar, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                lVar = PAGViewFeature.f39098c;
            }
            return companion.b(fragment, pAGView, str, lVar);
        }

        public final PAGViewFeature a(AppCompatActivity activity, PAGView pagView, String pagFilePath, yf0.l<? super PAGView, pf0.j> config) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(pagView, "pagView");
            kotlin.jvm.internal.j.h(pagFilePath, "pagFilePath");
            kotlin.jvm.internal.j.h(config, "config");
            pagView.setComposition(PAGFile.Load(activity.getAssets(), pagFilePath));
            config.invoke(pagView);
            return new PAGViewFeature(activity, pagView, null);
        }

        public final PAGViewFeature b(Fragment fragment, PAGView pagView, String pagFilePath, yf0.l<? super PAGView, pf0.j> config) {
            kotlin.jvm.internal.j.h(fragment, "fragment");
            kotlin.jvm.internal.j.h(pagView, "pagView");
            kotlin.jvm.internal.j.h(pagFilePath, "pagFilePath");
            kotlin.jvm.internal.j.h(config, "config");
            Context context = fragment.getContext();
            kotlin.jvm.internal.f fVar = null;
            pagView.setComposition(PAGFile.Load(context != null ? context.getAssets() : null, pagFilePath));
            config.invoke(pagView);
            LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
            kotlin.jvm.internal.j.g(viewLifecycleOwner, "fragment.viewLifecycleOwner");
            return new PAGViewFeature(viewLifecycleOwner, pagView, fVar);
        }

        private Companion() {
        }
    }

    public /* synthetic */ PAGViewFeature(LifecycleOwner lifecycleOwner, PAGView pAGView, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, pAGView);
    }

    public static final PAGViewFeature b(AppCompatActivity appCompatActivity, PAGView pAGView, String str, yf0.l<? super PAGView, pf0.j> lVar) {
        return INSTANCE.a(appCompatActivity, pAGView, str, lVar);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.mPagView.stop();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.mPagView.play();
    }

    private PAGViewFeature(LifecycleOwner lifecycleOwner, PAGView pAGView) {
        this.mPagView = pAGView;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
