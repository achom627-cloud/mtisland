package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zk2 {
    public static final List a;
    public static final List b;
    public static final List c;
    public static final Map d;
    public static final List e;
    public static final List f;
    public static final List g;

    static {
        er3 er3Var = er3.W;
        gr3 gr3Var = gr3.U;
        es4 es4Var = new es4(er3Var, er3Var, gr3Var, gr3Var, 1L, 3L);
        er3 er3Var2 = er3.G0;
        gr3 gr3Var2 = gr3.V;
        es4 es4Var2 = new es4(er3Var2, er3Var2, gr3Var2, gr3Var2, 12L, 12L);
        pq3 pq3Var = pq3.W;
        es4 es4Var3 = new es4(11L, 16L, pq3Var, pq3Var, er3Var, er3Var, gr3Var2, gr3Var2);
        pq3 pq3Var2 = pq3.c0;
        gr3 gr3Var3 = gr3.W;
        es4 es4Var4 = new es4(9L, 9L, pq3Var2, pq3Var2, er3Var, er3Var, gr3Var3, gr3Var3);
        pq3 pq3Var3 = pq3.V;
        er3 er3Var3 = er3.R0;
        er3 er3Var4 = er3.P0;
        es4 es4Var5 = new es4(13L, 17L, pq3Var3, pq3Var3, er3Var3, er3Var4, gr3Var, gr3Var);
        pq3 pq3Var4 = pq3.Y;
        er3 er3Var5 = er3.v0;
        es4 es4Var6 = new es4(14L, 11L, pq3Var4, pq3Var4, er3Var5, er3Var5, gr3Var, gr3Var);
        pq3 pq3Var5 = pq3.Z;
        es4 es4Var7 = new es4(16L, 14L, pq3Var5, pq3Var5, er3Var2, er3Var2, gr3Var2, gr3Var2);
        pq3 pq3Var6 = pq3.d0;
        a = qz8.l(es4Var, es4Var2, es4Var3, es4Var4, es4Var5, es4Var6, es4Var7, new es4(16L, 17L, pq3Var6, pq3Var6, er3Var, er3Var, gr3Var, gr3Var));
        b = qz8.l(new ch5(Integer.valueOf(R.drawable.ic_headphones_1), Integer.valueOf(R.drawable.ic_battery_50)), new ch5(Integer.valueOf(R.drawable.ic_timer), Integer.valueOf(R.drawable.ic_bluetooth)), new ch5(Integer.valueOf(R.drawable.ic_bt_headphones_connect), Integer.valueOf(R.drawable.ic_battery_charged)));
        c = qz8.l(new ch5(er3Var, 6), new ch5(er3Var2, 3), new ch5(er3.o0, 2), new ch5(er3.q0, 2), new ch5(er3Var5, 2), new ch5(er3.t0, 1), new ch5(er3.s0, 1), new ch5(er3.h0, 1), new ch5(er3Var3, 1), new ch5(er3.Z, 1), new ch5(er3.a0, 1));
        Map mapSingletonMap = Collections.singletonMap(er3Var3, er3Var4);
        mapSingletonMap.getClass();
        d = mapSingletonMap;
        e = qz8.l(new ch5(gr3Var, 3), new ch5(gr3Var2, 3), new ch5(gr3Var3, 1));
        f = qz8.l(new ch5(pq3.U, 4), new ch5(pq3Var, 3), new ch5(pq3Var3, 2), new ch5(pq3Var2, 2), new ch5(pq3Var4, 1), new ch5(pq3Var5, 1), new ch5(pq3.X, 1), new ch5(pq3Var6, 1));
        g = qz8.l(1L, 3L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L);
    }

    public static es4 a(boolean z, rz5 rz5Var) {
        er3 er3Var;
        List list = c;
        er3 er3Var2 = (er3) b(rz5Var, list);
        er3 er3Var3 = (er3) d.get(er3Var2);
        if (er3Var3 != null) {
            er3Var = er3Var3;
        } else if (rz5Var.c() < 0.6f) {
            er3Var = er3Var2;
        } else {
            er3Var3 = (er3) b(rz5Var, list);
            er3Var = er3Var3;
        }
        gr3 gr3Var = (gr3) b(rz5Var, e);
        pq3 pq3Var = (pq3) b(rz5Var, f);
        List list2 = g;
        long jLongValue = ((Number) df1.W(list2, rz5Var)).longValue();
        return c(new es4(jLongValue, rz5Var.c() < 0.4f ? jLongValue : ((Number) df1.W(list2, rz5Var)).longValue(), pq3Var, pq3Var, er3Var2, er3Var, gr3Var, gr3Var), !z);
    }

    public static final Object b(rz5 rz5Var, List list) {
        Iterator it = list.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((ch5) it.next()).V).intValue();
        }
        int iE = rz5Var.e(iIntValue);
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

    public static es4 c(es4 es4Var, boolean z) {
        if (!z) {
            return es4Var;
        }
        er3 er3Var = es4Var.a;
        er3 er3Var2 = es4Var.b;
        gr3 gr3Var = es4Var.c;
        gr3 gr3Var2 = es4Var.d;
        long j = es4Var.g;
        long j2 = es4Var.h;
        er3Var.getClass();
        er3Var2.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        pq3 pq3Var = pq3.U;
        return new es4(j, j2, pq3Var, pq3Var, er3Var, er3Var2, gr3Var, gr3Var2);
    }
}
