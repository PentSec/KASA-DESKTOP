package x0;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: ListChangeListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface d<T> {
    void onCurrentListChanged(@NonNull List<T> previousList, @NonNull List<T> currentList);
}
