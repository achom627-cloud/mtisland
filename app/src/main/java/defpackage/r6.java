package defpackage;

import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x6 V;

    public /* synthetic */ r6(x6 x6Var, int i) {
        this.U = i;
        this.V = x6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        boolean z;
        int i = this.U;
        pq3 pq3Var = pq3.U;
        mm7 mm7Var = mm7.a;
        x6 x6Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o58.c(x6Var, ra3Var, 8);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ib9.b(x6Var, ra3Var2, 8);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ee9.b(x6Var, ra3Var3, 8);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                ((Integer) obj2).getClass();
                o58.h(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 4:
                ((Integer) obj2).getClass();
                o58.j(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 5:
                ((Integer) obj2).getClass();
                o58.b(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 6:
                ((Integer) obj2).getClass();
                o58.d(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 7:
                ((Integer) obj2).getClass();
                o58.m(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 8:
                ((Integer) obj2).getClass();
                o58.i(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 9:
                ((Integer) obj2).getClass();
                o58.c(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 10:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    no8.c(x6Var, ra3Var4, 8);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 11:
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ln8.d(x6Var, ra3Var5, 8);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 12:
                ((Integer) obj2).getClass();
                ib9.b(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 13:
                int iIntValue6 = ((Integer) obj).intValue();
                k21 k21Var = (k21) obj2;
                k21Var.getClass();
                x6Var.getClass();
                List list = so5.a;
                z = Build.VERSION.SDK_INT >= 33;
                ro5 ro5Var = (ro5) so5.a.get(iIntValue6);
                List list2 = so5.b;
                ch5 ch5Var = (ch5) list2.get(iIntValue6 % list2.size());
                long jLongValue = ((Number) ch5Var.U).longValue();
                long jLongValue2 = ((Number) ch5Var.U).longValue();
                Number number = (Number) ch5Var.V;
                long jLongValue3 = number.longValue();
                long jLongValue4 = number.longValue();
                long j = ro5Var.a;
                er3 er3Var = ro5Var.b;
                gr3 gr3Var = ro5Var.c;
                pq3 pq3Var2 = z ? ro5Var.d : pq3Var;
                long j2 = ro5Var.e;
                if (j2 == 2 && !z) {
                    j2 = 1;
                }
                return k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, jLongValue, true, jLongValue2, true, jLongValue3, true, jLongValue4, true, er3Var, ro5Var.f, gr3Var, ro5Var.g, j, j2, null, null, pq3Var2, z ? ro5Var.h : pq3Var, null, -1, -1, -33553409, 32755);
            case 14:
                ((Integer) obj2).getClass();
                ee9.b(x6Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            default:
                int iIntValue7 = ((Integer) obj).intValue();
                k21 k21Var2 = (k21) obj2;
                k21Var2.getClass();
                x6Var.getClass();
                List list3 = qo5.a;
                z = Build.VERSION.SDK_INT >= 33;
                po5 po5Var = (po5) qo5.a.get(iIntValue7);
                zm5 zm5Var = po5Var.a;
                if (zm5Var == zm5.c0 && !z) {
                    zm5Var = zm5.a0;
                }
                zm5 zm5Var2 = zm5Var;
                xo5 xo5Var = iIntValue7 % 2 == 0 ? xo5.U : xo5.V;
                List list4 = qo5.b;
                long jLongValue5 = ((Number) list4.get(iIntValue7 % list4.size())).longValue();
                float f = po5Var.b;
                float f2 = po5Var.c;
                pq3 pq3Var3 = z ? po5Var.d : pq3Var;
                er3 er3Var2 = po5Var.e;
                pr1 pr1Var = po5Var.f;
                pq3 pq3Var4 = z ? po5Var.g : pq3Var;
                er3 er3Var3 = po5Var.h;
                dn5 dn5Var = po5Var.i;
                cn5 cn5Var = po5Var.j;
                pq3 pq3Var5 = po5Var.k;
                pq3 pq3Var6 = z ? pq3Var5 : pq3Var;
                gp5 gp5Var = po5Var.l;
                pq3 pq3Var7 = z ? pq3Var5 : pq3Var;
                pq3 pq3Var8 = z ? po5Var.m : pq3Var;
                fp5 fp5Var = po5Var.n;
                if (fp5Var == null) {
                    fp5Var = k21Var2.c1;
                }
                fp5 fp5Var2 = fp5Var;
                Boolean bool = po5Var.o;
                return k21.a(k21Var2, 0, null, jLongValue5, er3Var2, er3Var3, zm5Var2, cn5Var, dn5Var, pq3Var4, pq3Var8, pq3Var7, pq3Var3, pq3Var6, f, f2, false, false, false, bool != null ? bool.booleanValue() : k21Var2.t0, pr1Var, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, xo5Var, gp5Var, null, null, fp5Var2, -70254593, 553647935, -672, 31740);
        }
    }

    public /* synthetic */ r6(x6 x6Var, int i, int i2) {
        this.U = i2;
        this.V = x6Var;
    }
}
