package org.quartz;

import java.util.Date;
import org.quartz.Trigger;

/* JADX INFO: compiled from: TriggerBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class l<T extends Trigger> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TriggerKey f85865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f85866b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f85868d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f85870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JobKey f85871g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f85867c = new Date();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f85869e = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JobDataMap f85872h = new JobDataMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i<?> f85873i = null;

    private l() {
    }

    public static l<Trigger> d() {
        return new l<>();
    }

    public l<T> a(Date date) {
        this.f85868d = date;
        return this;
    }

    public l<T> b(JobKey jobKey) {
        this.f85871g = jobKey;
        return this;
    }

    public l<T> c(String str) {
        this.f85870f = str;
        return this;
    }

    public l<T> e(Date date) {
        this.f85867c = date;
        return this;
    }

    public l<T> f(JobDataMap jobDataMap) {
        for (String str : this.f85872h.keySet()) {
            jobDataMap.put(str, this.f85872h.get(str));
        }
        this.f85872h = jobDataMap;
        return this;
    }

    public l<T> g(String str) {
        this.f85866b = str;
        return this;
    }

    public l<T> h(TriggerKey triggerKey) {
        this.f85865a = triggerKey;
        return this;
    }

    public l<T> i(int i11) {
        this.f85869e = i11;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <SBT extends T> l<SBT> j(i<SBT> iVar) {
        this.f85873i = iVar;
        return this;
    }
}
