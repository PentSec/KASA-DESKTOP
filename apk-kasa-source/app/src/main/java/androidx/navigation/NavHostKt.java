package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: NavHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\b¨\u0006\n"}, d2 = {"Landroidx/navigation/NavHost;", "", "id", "startDestination", "Lkotlin/Function1;", "Landroidx/navigation/NavGraphBuilder;", "Lpf0/j;", "builder", "Landroidx/navigation/NavGraph;", "createGraph", "navigation-runtime-ktx_release"}, k = 2, mv = {1, 4, 0})
public final class NavHostKt {
    public static final NavGraph createGraph(NavHost createGraph, @IdRes int i11, @IdRes int i12, l<? super NavGraphBuilder, j> builder) {
        kotlin.jvm.internal.j.i(createGraph, "$this$createGraph");
        kotlin.jvm.internal.j.i(builder, "builder");
        NavController navController = createGraph.getNavController();
        kotlin.jvm.internal.j.d(navController, "navController");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        kotlin.jvm.internal.j.d(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i11, i12);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph createGraph$default(NavHost createGraph, int i11, int i12, l builder, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        kotlin.jvm.internal.j.i(createGraph, "$this$createGraph");
        kotlin.jvm.internal.j.i(builder, "builder");
        NavController navController = createGraph.getNavController();
        kotlin.jvm.internal.j.d(navController, "navController");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        kotlin.jvm.internal.j.d(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i11, i12);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }
}
