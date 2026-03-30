package f70;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: RateMessageModule.java */
/* JADX INFO: loaded from: classes6.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IAMRepository f75735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<HitTask> f75736b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75737c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f75738d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f75739e = "";

    public w(IAMRepository iAMRepository) {
        this.f75735a = iAMRepository;
    }
}
