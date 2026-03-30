package zi0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.p;

/* JADX INFO: loaded from: classes8.dex */
public class f implements fj0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Hashtable f93878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f93879b;

    public f() {
        this(new Hashtable(), new Vector());
    }

    public void a(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        if (object instanceof Hashtable) {
            this.f93878a = (Hashtable) object;
            this.f93879b = (Vector) objectInputStream.readObject();
        } else {
            i iVar = new i((byte[]) object);
            while (true) {
                m mVar = (m) iVar.l();
                if (mVar == null) {
                    return;
                } else {
                    setBagAttribute(mVar, iVar.l());
                }
            }
        }
    }

    public void b(ObjectOutputStream objectOutputStream) throws IOException {
        if (this.f93879b.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        p pVar = new p(byteArrayOutputStream);
        Enumeration bagAttributeKeys = getBagAttributeKeys();
        while (bagAttributeKeys.hasMoreElements()) {
            m mVar = (m) bagAttributeKeys.nextElement();
            pVar.j(mVar);
            pVar.j((ASN1Encodable) this.f93878a.get(mVar));
        }
        objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
    }

    @Override // fj0.b
    public ASN1Encodable getBagAttribute(m mVar) {
        return (ASN1Encodable) this.f93878a.get(mVar);
    }

    @Override // fj0.b
    public Enumeration getBagAttributeKeys() {
        return this.f93879b.elements();
    }

    @Override // fj0.b
    public void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable) {
        if (this.f93878a.containsKey(mVar)) {
            this.f93878a.put(mVar, aSN1Encodable);
        } else {
            this.f93878a.put(mVar, aSN1Encodable);
            this.f93879b.addElement(mVar);
        }
    }

    f(Hashtable hashtable, Vector vector) {
        this.f93878a = hashtable;
        this.f93879b = vector;
    }
}
