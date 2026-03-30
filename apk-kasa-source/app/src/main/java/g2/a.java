package g2;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<Priority> f76275a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<Priority, Integer> f76276b;

    static {
        HashMap<Priority, Integer> map = new HashMap<>();
        f76276b = map;
        map.put(Priority.DEFAULT, 0);
        f76276b.put(Priority.VERY_LOW, 1);
        f76276b.put(Priority.HIGHEST, 2);
        for (Priority priority : f76276b.keySet()) {
            f76275a.append(f76276b.get(priority).intValue(), priority);
        }
    }

    public static int a(@NonNull Priority priority) {
        Integer num = f76276b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    @NonNull
    public static Priority b(int i11) {
        Priority priority = f76275a.get(i11);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i11);
    }
}
