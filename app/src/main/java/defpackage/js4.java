package defpackage;

import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class js4 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u10 V;

    public /* synthetic */ js4(u10 u10Var) {
        this.U = 2;
        this.V = u10Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        u10 u10Var = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                wm8.a(u10Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 1:
                ((Integer) obj2).getClass();
                wm8.a(u10Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                k21 k21Var = (k21) obj2;
                k21Var.getClass();
                u10Var.getClass();
                boolean z = Build.VERSION.SDK_INT >= 33;
                long jLongValue = k21Var.J0;
                int iOrdinal = k21Var.c.ordinal();
                if (iOrdinal != 3 && iOrdinal != 4) {
                    List listB = o82.b(k21Var.c);
                    Long l = k21Var.c == x31.b0 ? 0L : null;
                    if (iIntValue >= listB.size()) {
                        List list = zk2.a;
                        k21 k21VarG = hg9.g(k21Var, zk2.c((es4) zk2.a.get(iIntValue - listB.size()), !z));
                        if (l != null) {
                            jLongValue = l.longValue();
                        }
                        return k21.a(k21VarG, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, jLongValue, 0L, null, null, null, null, null, -1, -1, -8389633, 32767);
                    }
                    m21 m21Var = (m21) listB.get(iIntValue);
                    k21 k21VarG2 = hg9.g(k21Var, m21Var.a);
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        Long l2 = m21Var.b;
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        }
                    }
                    return k21.a(k21VarG2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, jLongValue, m21Var.c.longValue(), null, null, null, null, null, -1, -1, -25166849, 32767);
                }
                su6 su6Var = (su6) tu6.a.get(iIntValue);
                int iOrdinal2 = k21Var.c.ordinal();
                if (iOrdinal2 == 3) {
                    jLongValue = su6Var.a;
                } else if (iOrdinal2 == 4) {
                    jLongValue = su6Var.b;
                }
                long j = jLongValue;
                long j2 = su6Var.f;
                er3 er3Var = su6Var.c;
                gr3 gr3Var = su6Var.d;
                pq3 pq3Var = su6Var.e;
                pq3 pq3Var2 = pq3.U;
                pq3 pq3Var3 = z ? pq3Var : pq3Var2;
                er3 er3Var2 = su6Var.g;
                gr3 gr3Var2 = su6Var.h;
                pq3 pq3Var4 = z ? su6Var.i : pq3Var2;
                long j3 = su6Var.j;
                long j4 = su6Var.k;
                return k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, j3, true, j3, true, j4, true, j4, true, er3Var, er3Var2, gr3Var, gr3Var2, j, j2, null, null, pq3Var3, pq3Var4, null, -1, -1, -33553409, 32755);
            case 3:
                ((Integer) obj2).getClass();
                ln8.d(u10Var, (ra3) obj, hv9.j(9));
                return mm7Var;
            default:
                ((Integer) obj2).getClass();
                no8.c(u10Var, (ra3) obj, hv9.j(9));
                return mm7Var;
        }
    }

    public /* synthetic */ js4(u10 u10Var, int i, int i2) {
        this.U = i2;
        this.V = u10Var;
    }
}
