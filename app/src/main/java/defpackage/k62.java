package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k62 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ rv2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k62(int i, rv2 rv2Var, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = i;
        this.b0 = rv2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        x9 x9Var = (x9) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((k62) v(rp1Var, x9Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                k62 k62Var = new k62(this.a0, this.b0, rp1Var, 0);
                k62Var.Z = obj;
                return k62Var;
            case 1:
                k62 k62Var2 = new k62(this.a0, this.b0, rp1Var, 1);
                k62Var2.Z = obj;
                return k62Var2;
            case 2:
                k62 k62Var3 = new k62(this.a0, this.b0, rp1Var, 2);
                k62Var3.Z = obj;
                return k62Var3;
            case 3:
                k62 k62Var4 = new k62(this.a0, this.b0, rp1Var, 3);
                k62Var4.Z = obj;
                return k62Var4;
            default:
                k62 k62Var5 = new k62(this.a0, this.b0, rp1Var, 4);
                k62Var5.Z = obj;
                return k62Var5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        int i2 = this.a0;
        int i3 = 0;
        rv2 rv2Var = this.b0;
        int i4 = -1;
        x9 x9Var = (x9) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                Iterator it = vy3VarU.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (((a85) it.next()).z0() != e58.t(rv2Var)) {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return x9Var;
                }
                z75 z75Var = (z75) ((a85) vy3VarU.get(i3)).r();
                z75Var.c();
                a85.P(i2, (a85) z75Var.V);
                a85 a85Var = (a85) z75Var.a();
                w9 w9Var = (w9) x9Var.r();
                w9Var.g(i3, a85Var);
                return w9Var.a();
            case 1:
                fy9.e(obj);
                vy3 vy3VarU2 = x9Var.u();
                vy3VarU2.getClass();
                Iterator it2 = vy3VarU2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                    } else if (((a85) it2.next()).z0() != e58.t(rv2Var)) {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return x9Var;
                }
                z75 z75Var2 = (z75) ((a85) vy3VarU2.get(i3)).r();
                z75Var2.c();
                a85.Q(i2, (a85) z75Var2.V);
                a85 a85Var2 = (a85) z75Var2.a();
                w9 w9Var2 = (w9) x9Var.r();
                w9Var2.g(i3, a85Var2);
                return w9Var2.a();
            case 2:
                fy9.e(obj);
                vy3 vy3VarU3 = x9Var.u();
                vy3VarU3.getClass();
                Iterator it3 = vy3VarU3.iterator();
                while (it3.hasNext()) {
                    if (((a85) it3.next()).z0() == e58.t(rv2Var)) {
                        i4 = i3;
                        if (i4 < 0) {
                            return x9Var;
                        }
                        w9 w9Var3 = (w9) x9Var.r();
                        z75 z75Var3 = (z75) ((a85) x9Var.u().get(i4)).r();
                        z75Var3.c();
                        a85.R(i2, (a85) z75Var3.V);
                        w9Var3.g(i4, (a85) z75Var3.a());
                        return w9Var3.a();
                    }
                    i3++;
                }
                if (i4 < 0) {
                    return x9Var;
                }
                w9 w9Var4 = (w9) x9Var.r();
                z75 z75Var4 = (z75) ((a85) x9Var.u().get(i4)).r();
                z75Var4.c();
                a85.R(i2, (a85) z75Var4.V);
                w9Var4.g(i4, (a85) z75Var4.a());
                return w9Var4.a();
            case 3:
                fy9.e(obj);
                vy3 vy3VarU4 = x9Var.u();
                vy3VarU4.getClass();
                Iterator it4 = vy3VarU4.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        i3 = -1;
                    } else if (((a85) it4.next()).z0() != e58.t(rv2Var)) {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return x9Var;
                }
                z75 z75Var5 = (z75) ((a85) vy3VarU4.get(i3)).r();
                z75Var5.c();
                a85.S(i2, (a85) z75Var5.V);
                a85 a85Var3 = (a85) z75Var5.a();
                w9 w9Var5 = (w9) x9Var.r();
                w9Var5.g(i3, a85Var3);
                return w9Var5.a();
            default:
                fy9.e(obj);
                vy3 vy3VarU5 = x9Var.u();
                vy3VarU5.getClass();
                Iterator it5 = vy3VarU5.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        i3 = -1;
                    } else if (((a85) it5.next()).z0() != e58.t(rv2Var)) {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    return x9Var;
                }
                z75 z75Var6 = (z75) ((a85) vy3VarU5.get(i3)).r();
                z75Var6.c();
                a85.T(i2, (a85) z75Var6.V);
                a85 a85Var4 = (a85) z75Var6.a();
                w9 w9Var6 = (w9) x9Var.r();
                w9Var6.g(i3, a85Var4);
                return w9Var6.a();
        }
    }
}
