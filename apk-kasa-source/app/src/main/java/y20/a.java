package y20;

import com.tplink.libtapocameranetwork.model.LoginResult;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import okhttp3.ResponseBody;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: LocalAccessApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @cl0.o(MqttTopic.TOPIC_LEVEL_SEPARATOR)
    ze0.q<Response<Wrappers>> a(@cl0.a Request request);

    @cl0.o(MqttTopic.TOPIC_LEVEL_SEPARATOR)
    ze0.q<Response<LoginResult>> b(@cl0.a Request request);

    @cl0.o("/stok={token}/ds")
    ze0.q<Response<MultipleResponse>> c(@cl0.s("token") String str, @cl0.a Request request);

    @cl0.o("/stok={token}/admin/system/diagnose_logs")
    ze0.q<ResponseBody> d(@cl0.s("token") String str);
}
