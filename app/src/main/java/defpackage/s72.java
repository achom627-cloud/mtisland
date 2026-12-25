package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s72 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ vd6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s72(vd6 vd6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = vd6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        z9 z9Var = (z9) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((s72) v(rp1Var, z9Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                s72 s72Var = new s72(this.a0, rp1Var, 0);
                s72Var.Z = obj;
                return s72Var;
            default:
                s72 s72Var2 = new s72(this.a0, rp1Var, 1);
                s72Var2.Z = obj;
                return s72Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        vd6 vd6Var = this.a0;
        z9 z9Var = (z9) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                vy3 vy3VarX = z9Var.x();
                vy3VarX.getClass();
                if (!vy3VarX.isEmpty()) {
                    Iterator<E> it = vy3VarX.iterator();
                    while (it.hasNext()) {
                        String strD0 = ((ud6) it.next()).d0();
                        strD0.getClass();
                        vd6Var.getClass();
                        List listR = r27.R(strD0, new String[]{"|"});
                        List listR2 = r27.R(vd6Var.a, new String[]{"|"});
                        if (oz3.d(df1.I(0, listR), df1.I(0, listR2)) && oz3.d(df1.I(1, listR), df1.I(1, listR2)) && oz3.d(df1.I(3, listR), df1.I(3, listR2))) {
                            return z9Var;
                        }
                    }
                }
                y9 y9Var = (y9) z9Var.r();
                ud6 ud6VarU = e58.u(vd6Var);
                y9Var.c();
                z9.t((z9) y9Var.V, ud6VarU);
                return y9Var.a();
            default:
                fy9.e(obj);
                vy3 vy3VarX2 = z9Var.x();
                vy3VarX2.getClass();
                Iterator it2 = vy3VarX2.iterator();
                int i2 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        String strD1 = ((ud6) it2.next()).d0();
                        strD1.getClass();
                        List listR3 = r27.R(strD1, new String[]{"|"});
                        List listR4 = r27.R(vd6Var.a, new String[]{"|"});
                        if (!oz3.d(listR3.get(0), listR4.get(0)) || !oz3.d(listR3.get(1), listR4.get(1)) || !oz3.d(listR3.get(3), listR4.get(3))) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 == -1) {
                    return z9Var;
                }
                y9 y9Var2 = (y9) z9Var.r();
                ud6 ud6VarU2 = e58.u(vd6Var);
                y9Var2.c();
                z9.v((z9) y9Var2.V, i2, ud6VarU2);
                return y9Var2.a();
        }
    }
}
