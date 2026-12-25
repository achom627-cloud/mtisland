package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y52 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y52(boolean z, d12 d12Var, long j, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.a0 = z;
        this.d0 = d12Var;
        this.b0 = j;
        this.c0 = z2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((y52) v((rp1) obj2, (x9) obj)).x(mm7Var);
            case 1:
                return ((y52) v((rp1) obj2, (x9) obj)).x(mm7Var);
            case 2:
                return ((y52) v((rp1) obj2, (x9) obj)).x(mm7Var);
            default:
                ((y52) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        switch (i) {
            case 0:
                y52 y52Var = new y52(this.a0, this.b0, this.c0, (rv2) obj2, rp1Var, 0);
                y52Var.Z = obj;
                return y52Var;
            case 1:
                y52 y52Var2 = new y52(this.a0, this.b0, this.c0, (rv2) obj2, rp1Var, 1);
                y52Var2.Z = obj;
                return y52Var2;
            case 2:
                y52 y52Var3 = new y52(this.a0, this.b0, this.c0, (rv2) obj2, rp1Var, 2);
                y52Var3.Z = obj;
                return y52Var3;
            default:
                long j = this.b0;
                boolean z = this.c0;
                y52 y52Var4 = new y52(this.a0, (d12) obj2, j, z, rp1Var);
                y52Var4.Z = obj;
                return y52Var4;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        int i2 = 0;
        Object obj2 = this.d0;
        boolean z = this.a0;
        long j = this.b0;
        boolean z2 = this.c0;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                x9 x9Var = (x9) obj3;
                fy9.e(obj);
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                rv2 rv2Var = (rv2) obj2;
                Iterator it = vy3VarU.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it.next()).z0() != e58.t(rv2Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var;
                }
                z75 z75Var = (z75) ((a85) vy3VarU.get(i2)).r();
                if (z) {
                    z75Var.c();
                    a85.w((a85) z75Var.V, j);
                    z75Var.c();
                    a85.y((a85) z75Var.V, !z2);
                } else {
                    z75Var.c();
                    a85.v((a85) z75Var.V, j);
                    z75Var.c();
                    a85.x((a85) z75Var.V, !z2);
                }
                w9 w9Var = (w9) x9Var.r();
                w9Var.g(i2, (a85) z75Var.a());
                return w9Var.a();
            case 1:
                x9 x9Var2 = (x9) obj3;
                fy9.e(obj);
                vy3 vy3VarU2 = x9Var2.u();
                vy3VarU2.getClass();
                rv2 rv2Var2 = (rv2) obj2;
                Iterator it2 = vy3VarU2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it2.next()).z0() != e58.t(rv2Var2)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var2;
                }
                z75 z75Var2 = (z75) ((a85) vy3VarU2.get(i2)).r();
                if (z) {
                    z75Var2.c();
                    a85.B((a85) z75Var2.V, j);
                    z75Var2.c();
                    a85.F((a85) z75Var2.V, z2);
                } else {
                    z75Var2.c();
                    a85.A((a85) z75Var2.V, j);
                    z75Var2.c();
                    a85.E((a85) z75Var2.V, z2);
                }
                w9 w9Var2 = (w9) x9Var2.r();
                w9Var2.g(i2, (a85) z75Var2.a());
                return w9Var2.a();
            case 2:
                x9 x9Var3 = (x9) obj3;
                fy9.e(obj);
                vy3 vy3VarU3 = x9Var3.u();
                vy3VarU3.getClass();
                rv2 rv2Var3 = (rv2) obj2;
                Iterator it3 = vy3VarU3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it3.next()).z0() != e58.t(rv2Var3)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var3;
                }
                z75 z75Var3 = (z75) ((a85) vy3VarU3.get(i2)).r();
                if (z) {
                    z75Var3.c();
                    a85.D((a85) z75Var3.V, j);
                    z75Var3.c();
                    a85.H((a85) z75Var3.V, z2);
                } else {
                    z75Var3.c();
                    a85.C((a85) z75Var3.V, j);
                    z75Var3.c();
                    a85.G((a85) z75Var3.V, z2);
                }
                w9 w9Var3 = (w9) x9Var3.r();
                w9Var3.g(i2, (a85) z75Var3.a());
                return w9Var3.a();
            default:
                dy4 dy4Var = (dy4) obj3;
                fy9.e(obj);
                ty1 ty1Var = ((d12) obj2).b;
                if (z) {
                    dy4Var.e(ty1Var.n1, new Long(j));
                    dy4Var.e(ty1Var.p1, Boolean.valueOf(z2));
                } else {
                    dy4Var.e(ty1Var.m1, new Long(j));
                    dy4Var.e(ty1Var.o1, Boolean.valueOf(z2));
                }
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y52(boolean z, long j, boolean z2, rv2 rv2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z;
        this.b0 = j;
        this.c0 = z2;
        this.d0 = rv2Var;
    }
}
