package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v62 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ j21 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v62(j21 j21Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j21Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        v9 v9Var = (v9) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((v62) v(rp1Var, v9Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                v62 v62Var = new v62(this.a0, rp1Var, 0);
                v62Var.Z = obj;
                return v62Var;
            default:
                v62 v62Var2 = new v62(this.a0, rp1Var, 1);
                v62Var2.Z = obj;
                return v62Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        int i2 = 0;
        j21 j21Var = this.a0;
        v9 v9Var = (v9) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                vy3 vy3VarW = v9Var.w();
                vy3VarW.getClass();
                Iterator it = vy3VarW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (((vc3) it.next()).m0() != e58.p(j21Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return v9Var;
                }
                vc3 vc3Var = (vc3) v9Var.w().get(i2);
                u9 u9Var = (u9) v9Var.r();
                uc3 uc3Var = (uc3) vc3Var.r();
                uc3Var.f(true);
                uc3Var.c();
                vc3.y(20, (vc3) uc3Var.V);
                u9Var.f(i2, (vc3) uc3Var.a());
                return u9Var.a();
            default:
                fy9.e(obj);
                vy3 vy3VarW2 = v9Var.w();
                vy3VarW2.getClass();
                Iterator it2 = vy3VarW2.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                    } else if (((vc3) it2.next()).m0() != e58.p(j21Var)) {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return v9Var;
                }
                vc3 vc3Var2 = (vc3) v9Var.w().get(i3);
                u9 u9Var2 = (u9) v9Var.r();
                uc3 uc3Var2 = (uc3) vc3Var2.r();
                uc3Var2.c();
                vc3.O(0, (vc3) uc3Var2.V);
                u9Var2.f(i3, (vc3) uc3Var2.a());
                return u9Var2.a();
        }
    }
}
