package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class to5 {
    public static final Set b = bt.K(new Long[]{0L, 1L, 2L, 4L, 10L, 11L});
    public static final Set c = bt.K(new Long[]{1L, 2L, 10L, 11L});
    public static final List d = qz8.l(new ch5(er3.W, 6), new ch5(er3.o0, 2), new ch5(er3.q0, 2), new ch5(er3.v0, 2), new ch5(er3.t0, 1), new ch5(er3.s0, 1), new ch5(er3.r0, 1), new ch5(er3.h0, 1), new ch5(er3.i0, 1));
    public static final List e = qz8.l(er3.Z, er3.X, er3.a0, er3.c0, er3.n0);
    public static final List f;
    public static final List g;
    public final rz5 a = rz5.U;

    static {
        pq3 pq3Var = pq3.V;
        ch5 ch5Var = new ch5(pq3Var, 4);
        pq3 pq3Var2 = pq3.W;
        ch5 ch5Var2 = new ch5(pq3Var2, 4);
        pq3 pq3Var3 = pq3.U;
        ch5 ch5Var3 = new ch5(pq3Var3, 2);
        pq3 pq3Var4 = pq3.c0;
        ch5 ch5Var4 = new ch5(pq3Var4, 1);
        pq3 pq3Var5 = pq3.Y;
        ch5 ch5Var5 = new ch5(pq3Var5, 1);
        pq3 pq3Var6 = pq3.Z;
        ch5 ch5Var6 = new ch5(pq3Var6, 1);
        pq3 pq3Var7 = pq3.X;
        ch5 ch5Var7 = new ch5(pq3Var7, 1);
        pq3 pq3Var8 = pq3.a0;
        ch5 ch5Var8 = new ch5(pq3Var8, 1);
        pq3 pq3Var9 = pq3.b0;
        f = qz8.l(ch5Var, ch5Var2, ch5Var3, ch5Var4, ch5Var5, ch5Var6, ch5Var7, ch5Var8, new ch5(pq3Var9, 1));
        g = qz8.l(new ch5(pq3Var3, 3), new ch5(pq3Var2, 2), new ch5(pq3Var, 1), new ch5(pq3Var4, 2), new ch5(pq3Var5, 2), new ch5(pq3Var6, 2), new ch5(pq3Var7, 1), new ch5(pq3Var8, 1), new ch5(pq3Var9, 1));
    }

    public final k21 a(k21 k21Var, boolean z) {
        er3 er3Var;
        er3 er3Var2;
        iu0 iu0Var;
        List listS = m7a.s();
        rz5 rz5Var = this.a;
        dm1 dm1Var = (dm1) df1.X(listS, rz5Var);
        boolean z2 = (dm1Var == null || (iu0Var = dm1Var.c) == null || (iu0Var != iu0.N0 && iu0Var != iu0.O0)) ? false : true;
        pd4 pd4VarU = m7a.u();
        ArrayList arrayList = new ArrayList(ye1.r(pd4VarU, 10));
        ListIterator listIterator = pd4VarU.listIterator(0);
        while (true) {
            hk3 hk3Var = (hk3) listIterator;
            if (!hk3Var.hasNext()) {
                break;
            }
            dm1 dm1Var2 = (dm1) hk3Var.next();
            arrayList.add(new ch5(Long.valueOf(dm1Var2.a), Integer.valueOf(b.contains(Long.valueOf(dm1Var2.a)) ? 3 : 1)));
        }
        long jLongValue = !arrayList.isEmpty() ? ((Number) b(arrayList)).longValue() : k21Var.K0;
        List list = d;
        List list2 = e;
        if (z2) {
            er3Var = (er3) df1.W(ns4.a, rz5Var);
        } else {
            er3Var = (er3) (rz5Var.c() < 0.15f ? df1.W(list2, rz5Var) : b(list));
        }
        er3 er3Var3 = er3Var;
        boolean zContains = c.contains(Long.valueOf(jLongValue));
        er3 er3Var4 = er3.U;
        if (zContains || rz5Var.c() < 0.5f) {
            er3Var2 = er3Var4;
        } else if (z2 || rz5Var.c() >= 0.5f) {
            er3Var4 = (er3) (rz5Var.c() < 0.15f ? df1.W(list2, rz5Var) : b(list));
            er3Var2 = er3Var4;
        } else {
            er3Var2 = er3Var3;
        }
        pq3 pq3Var = pq3.U;
        pq3 pq3Var2 = z ? (pq3) b(f) : pq3Var;
        if (z) {
            pq3Var = (pq3) b(g);
        }
        pq3 pq3Var3 = pq3Var;
        ft2 ft2Var = gr3.Y;
        return k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, er3Var3, er3Var2, (gr3) df1.W(ft2Var, rz5Var), (gr3) df1.W(ft2Var, rz5Var), dm1Var != null ? dm1Var.a : k21Var.J0, jLongValue, null, null, pq3Var2, pq3Var3, null, -1, -1, -33031169, 32755);
    }

    public final Object b(List list) {
        Iterator it = list.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((ch5) it.next()).V).intValue();
        }
        int iE = this.a.e(iIntValue);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ch5 ch5Var = (ch5) it2.next();
            Object obj = ch5Var.U;
            int iIntValue2 = ((Number) ch5Var.V).intValue();
            if (iE < iIntValue2) {
                return obj;
            }
            iE -= iIntValue2;
        }
        return ((ch5) df1.F(list)).U;
    }
}
