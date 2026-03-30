package e40;

import androidx.room.Dao;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: compiled from: TempEventDao.java */
/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface e {
    @Query("select EVENT_ID from TEMP_EVENT limit :start, 300")
    List<String> b(int i11);

    @Query("SELECT count(*) FROM TEMP_EVENT")
    int count();

    @Query("DELETE FROM TEMP_EVENT")
    void deleteAll();
}
