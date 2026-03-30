package km;

import com.tplink.hellotp.dependencyinjection.n1;
import com.tplink.hellotp.features.smartactions.AppLocalSmartActions;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.smartactions.SmartActions;

/* JADX INFO: compiled from: SmartActionsProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements n1<SmartActions> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f81102b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SmartActions f81103c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vm.f f81104a;

    public b(vm.f fVar) {
        this.f81104a = fVar;
    }

    @Override // com.tplink.hellotp.dependencyinjection.n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SmartActions a() {
        if (f81103c == null) {
            synchronized (f81102b) {
                f81103c = new AppLocalSmartActions(MessageBrokerFactory.getDefaultMessageBroker(), new a(this.f81104a));
            }
        }
        return f81103c;
    }
}
