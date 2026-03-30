package e40;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: compiled from: EventDao.java */
/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface c {
    @Query("SELECT DISTINCT ACCOUNT_ID FROM EVENT")
    List<String> a();

    @Insert(onConflict = 1)
    void b(d40.b... bVarArr);

    @Delete
    void c(List<d40.b> list);

    @Query("SELECT count(*) FROM EVENT")
    int count();

    @Query("SELECT * FROM EVENT WHERE EVENT_ID IN (:ids)")
    List<d40.b> d(List<String> list);

    @Query("DELETE FROM EVENT")
    void deleteAll();
}
