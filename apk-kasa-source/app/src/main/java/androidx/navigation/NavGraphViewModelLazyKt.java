package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import fg0.j;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.m;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\b¨\u0006\n"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "", "navGraphId", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Lpf0/f;", "navGraphViewModels", "navigation-fragment-ktx_release"}, k = 2, mv = {1, 4, 0})
public final class NavGraphViewModelLazyKt {

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class AnonymousClass1 extends Lambda implements a<ViewModelProvider.Factory> {
        final /* synthetic */ f $backStackEntry;
        final /* synthetic */ j $backStackEntry$metadata;
        final /* synthetic */ a $factoryProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, f fVar, j jVar) {
            super(0);
            this.$factoryProducer = aVar;
            this.$backStackEntry = fVar;
            this.$backStackEntry$metadata = jVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory factory;
            a aVar = this.$factoryProducer;
            if (aVar != null && (factory = (ViewModelProvider.Factory) aVar.invoke()) != null) {
                return factory;
            }
            NavBackStackEntry backStackEntry = (NavBackStackEntry) this.$backStackEntry.getValue();
            kotlin.jvm.internal.j.d(backStackEntry, "backStackEntry");
            ViewModelProvider.Factory defaultViewModelProviderFactory = backStackEntry.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "backStackEntry.defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> f<VM> navGraphViewModels(Fragment navGraphViewModels, @IdRes int i11, a<? extends ViewModelProvider.Factory> aVar) {
        kotlin.jvm.internal.j.i(navGraphViewModels, "$this$navGraphViewModels");
        f fVarB = b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(navGraphViewModels, i11));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(fVarB, null);
        kotlin.jvm.internal.j.m(4, "VM");
        return FragmentViewModelLazyKt.createViewModelLazy(navGraphViewModels, m.b(ViewModel.class), navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1, new AnonymousClass1(aVar, fVarB, null));
    }

    public static /* synthetic */ f navGraphViewModels$default(Fragment navGraphViewModels, int i11, a aVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            aVar = null;
        }
        kotlin.jvm.internal.j.i(navGraphViewModels, "$this$navGraphViewModels");
        f fVarB = b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(navGraphViewModels, i11));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(fVarB, null);
        kotlin.jvm.internal.j.m(4, "VM");
        return FragmentViewModelLazyKt.createViewModelLazy(navGraphViewModels, m.b(ViewModel.class), navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1, new AnonymousClass1(aVar, fVarB, null));
    }
}
