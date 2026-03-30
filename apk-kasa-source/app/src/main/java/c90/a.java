package c90;

import cl0.t;
import com.tplink.libtpnetwork.robotnetwork.datamodel.LoginResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.TPRobotResponse;

/* JADX INFO: compiled from: RobotHttpsApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @cl0.o("/app")
    ze0.q<TPRobotResponse> a(@t("token") String str, @cl0.a Request request);

    @cl0.o("/app")
    ze0.q<Response<LoginResult>> b(@cl0.a Request request);

    @cl0.o("/app")
    ze0.q<TPRobotResponse> c(@t("token") String str, @cl0.a Request request);
}
