package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f9 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n93 V;

    public /* synthetic */ f9(int i, n93 n93Var) {
        this.U = 4;
        this.V = n93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ka6 ka6Var;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        e04 e04Var = u64.M0;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    lu4 lu4VarD = hi0.d(ro3.h0, ze9.h(new k74(1.0f, false), ze9.d(0.0f, 0.0f, 0.0f, ((Boolean) sr5.a.getValue()).booleanValue() ? 16.0f : 24.0f, 7)));
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    n93Var.k(ra3Var, 0);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    lu4 lu4VarD3 = hi0.d(ro3.i0, ze9.h(iu4Var, n9.a));
                    sn4 sn4VarD2 = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarD3);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD4);
                    n93Var.k(ra3Var2, 0);
                    ra3Var2.p(true);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    n93Var.k(ra3Var3, 0);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                ga6 ga6Var = (ga6) obj;
                List list = (List) n93Var.k(ga6Var, obj2);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj3 = list.get(i2);
                    if (obj3 != null && (ka6Var = ga6Var.V) != null && !ka6Var.d(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i2 + " can't be saved: " + obj3).toString());
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case 4:
                ((Integer) obj2).getClass();
                j79.b(n93Var, (ra3) obj, hv9.j(1));
                return mm7Var;
            default:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    lu4 lu4VarC = z99.c(iu4Var, "Container");
                    sn4 sn4VarD3 = o70.d(ro3.V, true);
                    int iHashCode3 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL3 = ra3Var4.l();
                    lu4 lu4VarD5 = x29.d(ra3Var4, lu4VarC);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, sn4VarD3);
                    t58.e(m7a.Z, ra3Var4, qk5VarL3);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD5);
                    n93Var.k(ra3Var4, 0);
                    ra3Var4.p(true);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ f9(n93 n93Var, int i, byte b) {
        this.U = i;
        this.V = n93Var;
    }
}
