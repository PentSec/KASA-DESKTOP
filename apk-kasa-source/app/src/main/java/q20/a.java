package q20;

import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.YearlyPlaybackItem;
import java.util.Date;
import java.util.List;
import ze0.q;

/* JADX INFO: compiled from: CameraClient.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    q<Response<List<YearlyPlaybackItem>>> a(Date date, Date date2);
}
