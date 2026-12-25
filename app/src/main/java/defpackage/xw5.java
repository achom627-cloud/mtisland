package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xw5 {
    public static final xw5 c = new xw5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final i36 a = new i36(2);

    public final xb6 a(Class cls) {
        rx2 rx2Var;
        xb6 xb6VarW;
        Class cls2;
        yy3.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        xb6 xb6Var = (xb6) concurrentHashMap.get(cls);
        if (xb6Var != null) {
            return xb6Var;
        }
        i36 i36Var = this.a;
        i36Var.getClass();
        Class cls3 = bc6.a;
        if (!ib3.class.isAssignableFrom(cls) && (cls2 = bc6.a) != null && !cls2.isAssignableFrom(cls)) {
            ev2.o("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        uz5 uz5VarA = ((fl4) i36Var.V).a(cls);
        if ((uz5VarA.d & 2) == 2) {
            if (ib3.class.isAssignableFrom(cls)) {
                xb6VarW = new br4(bc6.c, tx2.a, uz5VarA.a);
            } else {
                ym7 ym7Var = bc6.b;
                rx2 rx2Var2 = tx2.b;
                if (rx2Var2 == null) {
                    ev2.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                xb6VarW = new br4(ym7Var, rx2Var2, uz5VarA.a);
            }
        } else if (ib3.class.isAssignableFrom(cls)) {
            m35 m35Var = o35.b;
            sd4 sd4Var = ud4.b;
            ym7 ym7Var2 = bc6.c;
            rx2 rx2Var3 = uq1.D(uz5VarA.a()) != 1 ? tx2.a : null;
            tl4 tl4Var = vl4.b;
            if (!(uz5VarA instanceof uz5)) {
                int[] iArr = zq4.n;
                e83.s();
                return null;
            }
            xb6VarW = zq4.w(uz5VarA, m35Var, sd4Var, ym7Var2, rx2Var3, tl4Var);
        } else {
            m35 m35Var2 = o35.a;
            sd4 sd4Var2 = ud4.a;
            ym7 ym7Var3 = bc6.b;
            if (uq1.D(uz5VarA.a()) != 1) {
                rx2 rx2Var4 = tx2.b;
                if (rx2Var4 == null) {
                    ev2.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                rx2Var = rx2Var4;
            } else {
                rx2Var = null;
            }
            tl4 tl4Var2 = vl4.a;
            if (!(uz5VarA instanceof uz5)) {
                int[] iArr2 = zq4.n;
                e83.s();
                return null;
            }
            xb6VarW = zq4.w(uz5VarA, m35Var2, sd4Var2, ym7Var3, rx2Var, tl4Var2);
        }
        xb6 xb6Var2 = (xb6) concurrentHashMap.putIfAbsent(cls, xb6VarW);
        return xb6Var2 != null ? xb6Var2 : xb6VarW;
    }
}
