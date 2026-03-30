package cn;

import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;

/* JADX INFO: compiled from: TaskManagerEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskEnum f2163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SubTaskEnum f2164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StatusType f2165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2166d;

    public p(TaskEnum taskEnum, SubTaskEnum subTaskEnum, StatusType statusType, String str) {
        this.f2163a = taskEnum;
        this.f2164b = subTaskEnum;
        this.f2165c = statusType;
        this.f2166d = str;
    }
}
