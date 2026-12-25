package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ww5 {
    public static final ww5 c = new ww5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final i86 a = new i86(2);

    public final wb6 a(Class cls) {
        qx2 qx2Var;
        wb6 wb6VarZ;
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (wb6) obj;
        }
        i86 i86Var = this.a;
        i86Var.getClass();
        Class cls2 = ac6.a;
        if (!hb3.class.isAssignableFrom(cls)) {
            Class cls3 = mb.a;
            Class cls4 = ac6.a;
            if (cls4 != null && !cls4.isAssignableFrom(cls)) {
                ev2.o("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
        }
        tz5 tz5VarA = ((el4) i86Var.V).a(cls);
        if ((tz5VarA.d & 2) == 2) {
            Class cls5 = mb.a;
            if (hb3.class.isAssignableFrom(cls)) {
                wb6VarZ = new ar4(ac6.c, sx2.a, tz5VarA.a);
            } else {
                xm7 xm7Var = ac6.b;
                qx2 qx2Var2 = sx2.b;
                if (qx2Var2 == null) {
                    ev2.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                wb6VarZ = new ar4(xm7Var, qx2Var2, tz5VarA.a);
            }
        } else {
            Class cls6 = mb.a;
            if (hb3.class.isAssignableFrom(cls)) {
                l35 l35Var = n35.b;
                rd4 rd4Var = td4.b;
                xm7 xm7Var2 = ac6.c;
                qx2 qx2Var3 = uq1.D(tz5VarA.a()) != 1 ? sx2.a : null;
                sl4 sl4Var = ul4.b;
                if (!(tz5VarA instanceof tz5)) {
                    int[] iArr = yq4.n;
                    e83.s();
                    return null;
                }
                wb6VarZ = yq4.z(tz5VarA, l35Var, rd4Var, xm7Var2, qx2Var3, sl4Var);
            } else {
                l35 l35Var2 = n35.a;
                rd4 rd4Var2 = td4.a;
                xm7 xm7Var3 = ac6.b;
                if (uq1.D(tz5VarA.a()) != 1) {
                    qx2 qx2Var4 = sx2.b;
                    if (qx2Var4 == null) {
                        ev2.r("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                    qx2Var = qx2Var4;
                } else {
                    qx2Var = null;
                }
                sl4 sl4Var2 = ul4.a;
                if (!(tz5VarA instanceof tz5)) {
                    int[] iArr2 = yq4.n;
                    e83.s();
                    return null;
                }
                wb6VarZ = yq4.z(tz5VarA, l35Var2, rd4Var2, xm7Var3, qx2Var, sl4Var2);
            }
        }
        byte[] bArr = xy3.a;
        wb6 wb6Var = (wb6) concurrentHashMap.putIfAbsent(cls, wb6VarZ);
        return wb6Var != null ? wb6Var : wb6VarZ;
    }
}
