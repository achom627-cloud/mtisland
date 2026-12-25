package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xx1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx1(sy1 sy1Var, boolean z, String str, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.b0 = sy1Var;
        this.a0 = z;
        this.c0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((xx1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 1:
                ((xx1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((xx1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                ((xx1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 4:
                ((xx1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 5:
                return ((xx1) v((rp1) obj2, (x9) obj)).x(mm7Var);
            case 6:
                ((xx1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            default:
                ((xx1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        switch (i) {
            case 0:
                xx1 xx1Var = new xx1((sy1) obj3, z, (String) obj2, rp1Var);
                xx1Var.Z = obj;
                return xx1Var;
            case 1:
                xx1 xx1Var2 = new xx1(this.a0, (d12) obj3, (pq3) obj2, rp1Var, 1);
                xx1Var2.Z = obj;
                return xx1Var2;
            case 2:
                xx1 xx1Var3 = new xx1(this.a0, (d12) obj3, (gr3) obj2, rp1Var, 2);
                xx1Var3.Z = obj;
                return xx1Var3;
            case 3:
                xx1 xx1Var4 = new xx1(this.a0, (d12) obj3, (er3) obj2, rp1Var, 3);
                xx1Var4.Z = obj;
                return xx1Var4;
            case 4:
                xx1 xx1Var5 = new xx1((z83) obj3, (b52) obj2, z, rp1Var);
                xx1Var5.Z = obj;
                return xx1Var5;
            case 5:
                xx1 xx1Var6 = new xx1(this.a0, (jq3) obj3, (rv2) obj2, rp1Var, 5);
                xx1Var6.Z = obj;
                return xx1Var6;
            case 6:
                xx1 xx1Var7 = new xx1(this.a0, (Long) obj3, (Long) obj2, rp1Var, 6);
                xx1Var7.Z = obj;
                return xx1Var7;
            default:
                xx1 xx1Var8 = new xx1(this.a0, (lj) obj3, (lj) obj2, rp1Var, 7);
                xx1Var8.Z = obj;
                return xx1Var8;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.b0;
        boolean z = this.a0;
        Object obj3 = this.c0;
        switch (i) {
            case 0:
                dy4 dy4Var = (dy4) this.Z;
                fy9.e(obj);
                ty1 ty1Var = ((sy1) obj2).b;
                Set set = (Set) dy4Var.c(ty1Var.U);
                if (set == null) {
                    set = qr2.U;
                }
                String str = (String) obj3;
                dy4Var.e(ty1Var.U, z ? wm6.f(set, str) : wm6.c(set, str));
                return mm7Var;
            case 1:
                dy4 dy4Var2 = (dy4) this.Z;
                fy9.e(obj);
                ty1 ty1Var2 = ((d12) obj2).b;
                hi0.s(((pq3) obj3).ordinal(), dy4Var2, z ? ty1Var2.g1 : ty1Var2.h1);
                return mm7Var;
            case 2:
                dy4 dy4Var3 = (dy4) this.Z;
                fy9.e(obj);
                ty1 ty1Var3 = ((d12) obj2).b;
                hi0.s(((gr3) obj3).ordinal(), dy4Var3, z ? ty1Var3.e1 : ty1Var3.f1);
                return mm7Var;
            case 3:
                dy4 dy4Var4 = (dy4) this.Z;
                fy9.e(obj);
                ty1 ty1Var4 = ((d12) obj2).b;
                hi0.s(((er3) obj3).ordinal(), dy4Var4, z ? ty1Var4.c1 : ty1Var4.d1);
                return mm7Var;
            case 4:
                dy4 dy4Var5 = (dy4) this.Z;
                fy9.e(obj);
                b52 b52Var = (b52) obj3;
                gp0 gp0Var = (gp0) ((z83) obj2).n(b52.a(b52Var, dy4Var5, z));
                ty1 ty1Var5 = b52Var.b;
                bs5 bs5Var = z ? ty1Var5.E : ty1Var5.D;
                f24 f24Var = b52Var.c;
                f24Var.getClass();
                dy4Var5.e(bs5Var, f24Var.b(gp0.Companion.serializer(), gp0Var));
                return mm7Var;
            case 5:
                x9 x9Var = (x9) this.Z;
                fy9.e(obj);
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                rv2 rv2Var = (rv2) obj3;
                Iterator it = vy3VarU.iterator();
                int i2 = 0;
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
                jq3 jq3Var = (jq3) obj2;
                if (z) {
                    kq3 kq3VarQ = e58.q(jq3Var);
                    z75Var.c();
                    a85.I((a85) z75Var.V, kq3VarQ);
                } else {
                    kq3 kq3VarQ2 = e58.q(jq3Var);
                    z75Var.c();
                    a85.J((a85) z75Var.V, kq3VarQ2);
                }
                w9 w9Var = (w9) x9Var.r();
                w9Var.g(i2, (a85) z75Var.a());
                return w9Var.a();
            case 6:
                dy4 dy4Var6 = (dy4) this.Z;
                fy9.e(obj);
                dy4Var6.e(n72.d, Boolean.valueOf(z));
                Long l = (Long) obj2;
                bs5 bs5Var2 = n72.e;
                if (l != null) {
                    dy4Var6.e(bs5Var2, l);
                } else {
                    dy4Var6.d(bs5Var2);
                }
                Long l2 = (Long) obj3;
                bs5 bs5Var3 = n72.f;
                if (l2 != null) {
                    dy4Var6.e(bs5Var3, l2);
                } else {
                    dy4Var6.d(bs5Var3);
                }
                return mm7Var;
            default:
                lj ljVar = (lj) obj3;
                gr1 gr1Var = (gr1) this.Z;
                fy9.e(obj);
                lj ljVar2 = (lj) obj2;
                rp1 rp1Var = null;
                if (z) {
                    t7a.e(gr1Var, null, null, new qh5(ljVar2, rp1Var, 14), 3);
                    t7a.e(gr1Var, null, null, new qh5(ljVar, rp1Var, 15), 3);
                } else {
                    t7a.e(gr1Var, null, null, new qh5(ljVar2, rp1Var, 16), 3);
                    t7a.e(gr1Var, null, null, new qh5(ljVar, rp1Var, 17), 3);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx1(z83 z83Var, b52 b52Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 4;
        this.b0 = z83Var;
        this.c0 = b52Var;
        this.a0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xx1(boolean z, Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z;
        this.b0 = obj;
        this.c0 = obj2;
    }
}
