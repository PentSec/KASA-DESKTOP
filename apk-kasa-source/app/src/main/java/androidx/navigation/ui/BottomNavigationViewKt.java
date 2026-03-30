package androidx.navigation.ui;

import androidx.navigation.NavController;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BottomNavigationView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Landroidx/navigation/NavController;", "navController", "Lpf0/j;", "setupWithNavController", "navigation-ui-ktx_release"}, k = 2, mv = {1, 4, 0})
public final class BottomNavigationViewKt {
    public static final void setupWithNavController(BottomNavigationView setupWithNavController, NavController navController) {
        j.i(setupWithNavController, "$this$setupWithNavController");
        j.i(navController, "navController");
        NavigationUI.setupWithNavController(setupWithNavController, navController);
    }
}
