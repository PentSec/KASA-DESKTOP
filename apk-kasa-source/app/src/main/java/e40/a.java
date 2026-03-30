package e40;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: compiled from: EncryptInfoDao.java */
/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface a {
    @Insert(onConflict = 1)
    void a(d40.a... aVarArr);

    @Query("DELETE FROM ENCRYPT")
    void deleteAll();

    @Query("SELECT * FROM ENCRYPT")
    List<d40.a> getAll();
}
