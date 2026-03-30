package vd0;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: compiled from: MultiCommandResponse.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<IOTResponse> f91389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<IOTResponse> f91390b;

    public List<IOTResponse> a() {
        return this.f91389a;
    }

    public List<IOTResponse> b() {
        return this.f91390b;
    }

    public void c(List<IOTResponse> list) {
        this.f91389a = list;
    }

    public void d(List<IOTResponse> list) {
        this.f91390b = list;
    }
}
