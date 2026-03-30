package vd0;

import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: compiled from: MultiCommandRequest.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Request> f91388a;

    public List<Request> a() {
        return this.f91388a;
    }

    public void b(List<Request> list) {
        this.f91388a = list;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "multiCommand";
    }
}
