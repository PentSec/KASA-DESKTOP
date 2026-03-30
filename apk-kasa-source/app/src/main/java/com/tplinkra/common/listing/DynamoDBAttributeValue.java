package com.tplinkra.common.listing;

import com.tplink.libtpmediastatistics.SSLClient;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DynamoDBAttributeValue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f72408b;
    private Boolean bOOL;
    private List<ByteBuffer> bS;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<DynamoDBAttributeValue> f72409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<String, DynamoDBAttributeValue> f72410m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f72411n;
    private List<String> nS;
    private Boolean nULLValue;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f72412s;
    private List<String> sS;

    public DynamoDBAttributeValue() {
    }

    public DynamoDBAttributeValue addMEntry(String str, DynamoDBAttributeValue dynamoDBAttributeValue) {
        if (this.f72410m == null) {
            this.f72410m = new HashMap();
        }
        if (!this.f72410m.containsKey(str)) {
            this.f72410m.put(str, dynamoDBAttributeValue);
            return this;
        }
        throw new IllegalArgumentException("Duplicated keys (" + str.toString() + ") are provided.");
    }

    public DynamoDBAttributeValue clearMEntries() {
        this.f72410m = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DynamoDBAttributeValue)) {
            return false;
        }
        DynamoDBAttributeValue dynamoDBAttributeValue = (DynamoDBAttributeValue) obj;
        if ((dynamoDBAttributeValue.getS() == null) ^ (getS() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getS() != null && !dynamoDBAttributeValue.getS().equals(getS())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getN() == null) ^ (getN() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getN() != null && !dynamoDBAttributeValue.getN().equals(getN())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getB() == null) ^ (getB() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getB() != null && !dynamoDBAttributeValue.getB().equals(getB())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getSS() == null) ^ (getSS() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getSS() != null && !dynamoDBAttributeValue.getSS().equals(getSS())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getNS() == null) ^ (getNS() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getNS() != null && !dynamoDBAttributeValue.getNS().equals(getNS())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getBS() == null) ^ (getBS() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getBS() != null && !dynamoDBAttributeValue.getBS().equals(getBS())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getM() == null) ^ (getM() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getM() != null && !dynamoDBAttributeValue.getM().equals(getM())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getL() == null) ^ (getL() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getL() != null && !dynamoDBAttributeValue.getL().equals(getL())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getNULL() == null) ^ (getNULL() == null)) {
            return false;
        }
        if (dynamoDBAttributeValue.getNULL() != null && !dynamoDBAttributeValue.getNULL().equals(getNULL())) {
            return false;
        }
        if ((dynamoDBAttributeValue.getBOOL() == null) ^ (getBOOL() == null)) {
            return false;
        }
        return dynamoDBAttributeValue.getBOOL() == null || dynamoDBAttributeValue.getBOOL().equals(getBOOL());
    }

    public ByteBuffer getB() {
        return this.f72408b;
    }

    public Boolean getBOOL() {
        return this.bOOL;
    }

    public List<ByteBuffer> getBS() {
        return this.bS;
    }

    public List<DynamoDBAttributeValue> getL() {
        return this.f72409l;
    }

    public Map<String, DynamoDBAttributeValue> getM() {
        return this.f72410m;
    }

    public String getN() {
        return this.f72411n;
    }

    public List<String> getNS() {
        return this.nS;
    }

    public Boolean getNULL() {
        return this.nULLValue;
    }

    public String getS() {
        return this.f72412s;
    }

    public List<String> getSS() {
        return this.sS;
    }

    public int hashCode() {
        return (((((((((((((((((((getS() == null ? 0 : getS().hashCode()) + 31) * 31) + (getN() == null ? 0 : getN().hashCode())) * 31) + (getB() == null ? 0 : getB().hashCode())) * 31) + (getSS() == null ? 0 : getSS().hashCode())) * 31) + (getNS() == null ? 0 : getNS().hashCode())) * 31) + (getBS() == null ? 0 : getBS().hashCode())) * 31) + (getM() == null ? 0 : getM().hashCode())) * 31) + (getL() == null ? 0 : getL().hashCode())) * 31) + (getNULL() == null ? 0 : getNULL().hashCode())) * 31) + (getBOOL() != null ? getBOOL().hashCode() : 0);
    }

    public Boolean isBOOL() {
        return this.bOOL;
    }

    public Boolean isNULL() {
        return this.nULLValue;
    }

    public void setB(ByteBuffer byteBuffer) {
        this.f72408b = byteBuffer;
    }

    public void setBOOL(Boolean bool) {
        this.bOOL = bool;
    }

    public void setBS(Collection<ByteBuffer> collection) {
        if (collection == null) {
            this.bS = null;
        } else {
            this.bS = new ArrayList(collection);
        }
    }

    public void setL(Collection<DynamoDBAttributeValue> collection) {
        if (collection == null) {
            this.f72409l = null;
        } else {
            this.f72409l = new ArrayList(collection);
        }
    }

    public void setM(Map<String, DynamoDBAttributeValue> map) {
        this.f72410m = map;
    }

    public void setN(String str) {
        this.f72411n = str;
    }

    public void setNS(Collection<String> collection) {
        if (collection == null) {
            this.nS = null;
        } else {
            this.nS = new ArrayList(collection);
        }
    }

    public void setNULL(Boolean bool) {
        this.nULLValue = bool;
    }

    public void setS(String str) {
        this.f72412s = str;
    }

    public void setSS(Collection<String> collection) {
        if (collection == null) {
            this.sS = null;
        } else {
            this.sS = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (getS() != null) {
            sb2.append("S: ");
            sb2.append(getS());
            sb2.append(SSLClient.COMMA);
        }
        if (getN() != null) {
            sb2.append("N: ");
            sb2.append(getN());
            sb2.append(SSLClient.COMMA);
        }
        if (getB() != null) {
            sb2.append("B: ");
            sb2.append(getB());
            sb2.append(SSLClient.COMMA);
        }
        if (getSS() != null) {
            sb2.append("SS: ");
            sb2.append(getSS());
            sb2.append(SSLClient.COMMA);
        }
        if (getNS() != null) {
            sb2.append("NS: ");
            sb2.append(getNS());
            sb2.append(SSLClient.COMMA);
        }
        if (getBS() != null) {
            sb2.append("BS: ");
            sb2.append(getBS());
            sb2.append(SSLClient.COMMA);
        }
        if (getM() != null) {
            sb2.append("M: ");
            sb2.append(getM());
            sb2.append(SSLClient.COMMA);
        }
        if (getL() != null) {
            sb2.append("L: ");
            sb2.append(getL());
            sb2.append(SSLClient.COMMA);
        }
        if (getNULL() != null) {
            sb2.append("NULL: ");
            sb2.append(getNULL());
            sb2.append(SSLClient.COMMA);
        }
        if (getBOOL() != null) {
            sb2.append("BOOL: ");
            sb2.append(getBOOL());
        }
        sb2.append("}");
        return sb2.toString();
    }

    public DynamoDBAttributeValue withB(ByteBuffer byteBuffer) {
        setB(byteBuffer);
        return this;
    }

    public DynamoDBAttributeValue withBOOL(Boolean bool) {
        setBOOL(bool);
        return this;
    }

    public DynamoDBAttributeValue withBS(ByteBuffer... byteBufferArr) {
        if (this.bS == null) {
            setBS(new ArrayList(byteBufferArr.length));
        }
        for (ByteBuffer byteBuffer : byteBufferArr) {
            this.bS.add(byteBuffer);
        }
        return this;
    }

    public DynamoDBAttributeValue withL(DynamoDBAttributeValue... dynamoDBAttributeValueArr) {
        if (this.f72409l == null) {
            setL(new ArrayList(dynamoDBAttributeValueArr.length));
        }
        for (DynamoDBAttributeValue dynamoDBAttributeValue : dynamoDBAttributeValueArr) {
            this.f72409l.add(dynamoDBAttributeValue);
        }
        return this;
    }

    public DynamoDBAttributeValue withM(Map<String, DynamoDBAttributeValue> map) {
        setM(map);
        return this;
    }

    public DynamoDBAttributeValue withN(String str) {
        setN(str);
        return this;
    }

    public DynamoDBAttributeValue withNS(String... strArr) {
        if (this.nS == null) {
            setNS(new ArrayList(strArr.length));
        }
        for (String str : strArr) {
            this.nS.add(str);
        }
        return this;
    }

    public DynamoDBAttributeValue withNULL(Boolean bool) {
        setNULL(bool);
        return this;
    }

    public DynamoDBAttributeValue withS(String str) {
        setS(str);
        return this;
    }

    public DynamoDBAttributeValue withSS(String... strArr) {
        if (this.sS == null) {
            setSS(new ArrayList(strArr.length));
        }
        for (String str : strArr) {
            this.sS.add(str);
        }
        return this;
    }

    public DynamoDBAttributeValue(String str) {
        setS(str);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DynamoDBAttributeValue m121clone() {
        try {
            return (DynamoDBAttributeValue) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new IllegalStateException("Got a CloneNotSupportedException from Object.clone() even though we're Cloneable!", e11);
        }
    }

    public DynamoDBAttributeValue(List<String> list) {
        setSS(list);
    }

    public DynamoDBAttributeValue withBS(Collection<ByteBuffer> collection) {
        setBS(collection);
        return this;
    }

    public DynamoDBAttributeValue withL(Collection<DynamoDBAttributeValue> collection) {
        setL(collection);
        return this;
    }

    public DynamoDBAttributeValue withNS(Collection<String> collection) {
        setNS(collection);
        return this;
    }

    public DynamoDBAttributeValue withSS(Collection<String> collection) {
        setSS(collection);
        return this;
    }
}
