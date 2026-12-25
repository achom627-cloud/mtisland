package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h72 {
    public final ov1 a;
    public final sy1 b;

    public h72(gr1 gr1Var, ov1 ov1Var, sy1 sy1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
        this.b = sy1Var;
        t7a.e(gr1Var, null, null, new mz1(this, null), 3);
    }

    public static final bd3 a(v9 v9Var, j21 j21Var) {
        Object next;
        vc3 vc3Var;
        vy3 vy3VarW = v9Var.w();
        vy3VarW.getClass();
        Iterator<E> it = vy3VarW.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            vc3Var = (vc3) next;
            vc3Var.getClass();
        } while (e58.h(vc3Var).b != j21Var);
        vc3 vc3Var2 = (vc3) next;
        if (vc3Var2 != null) {
            xc3 xc3VarH = e58.h(vc3Var2);
            if (xc3VarH.i <= 0) {
                xc3VarH = null;
            }
            if (xc3VarH != null) {
                return new bd3(xc3VarH.i, xc3VarH.j, xc3VarH.k, xc3VarH.n);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(sp1 sp1Var) {
        t62 t62Var;
        if (sp1Var instanceof t62) {
            t62Var = (t62) sp1Var;
            int i = t62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                t62Var.Z = i - Integer.MIN_VALUE;
            } else {
                t62Var = new t62(this, sp1Var);
            }
        } else {
            t62Var = new t62(this, sp1Var);
        }
        Object obj = t62Var.X;
        int i2 = t62Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            q3 q3Var = new q3(2, 8, rp1Var);
            t62Var.Z = 1;
            Object objR = this.a.r(q3Var, t62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(j21 j21Var, sp1 sp1Var) {
        u62 u62Var;
        if (sp1Var instanceof u62) {
            u62Var = (u62) sp1Var;
            int i = u62Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u62Var.Z = i - Integer.MIN_VALUE;
            } else {
                u62Var = new u62(this, sp1Var);
            }
        } else {
            u62Var = new u62(this, sp1Var);
        }
        Object obj = u62Var.X;
        int i2 = u62Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            v62 v62Var = new v62(j21Var, rp1Var, 0);
            u62Var.Z = 1;
            Object objR = this.a.r(v62Var, u62Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    public final su0 d(j21 j21Var) {
        j21Var.getClass();
        return new su0(4, this.a.v(), j21Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(j21 j21Var, sp1 sp1Var) {
        d72 d72Var;
        if (sp1Var instanceof d72) {
            d72Var = (d72) sp1Var;
            int i = d72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                d72Var.Z = i - Integer.MIN_VALUE;
            } else {
                d72Var = new d72(this, sp1Var);
            }
        } else {
            d72Var = new d72(this, sp1Var);
        }
        Object obj = d72Var.X;
        int i2 = d72Var.Z;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(obj);
            v62 v62Var = new v62(j21Var, rp1Var, i3);
            d72Var.Z = 1;
            Object objR = this.a.r(v62Var, d72Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(j21 j21Var, String str, sp1 sp1Var) {
        e72 e72Var;
        if (sp1Var instanceof e72) {
            e72Var = (e72) sp1Var;
            int i = e72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                e72Var.Z = i - Integer.MIN_VALUE;
            } else {
                e72Var = new e72(this, sp1Var);
            }
        } else {
            e72Var = new e72(this, sp1Var);
        }
        Object obj = e72Var.X;
        int i2 = e72Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(str, j21Var, rp1Var, 27);
            e72Var.Z = 1;
            Object objR = this.a.r(csVar, e72Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(j21 j21Var, boolean z, sp1 sp1Var) {
        f72 f72Var;
        if (sp1Var instanceof f72) {
            f72Var = (f72) sp1Var;
            int i = f72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f72Var.Z = i - Integer.MIN_VALUE;
            } else {
                f72Var = new f72(this, sp1Var);
            }
        } else {
            f72Var = new f72(this, sp1Var);
        }
        Object obj = f72Var.X;
        int i2 = f72Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            r10 r10Var = new r10(z, j21Var, (rp1) null);
            f72Var.Z = 1;
            Object objR = this.a.r(r10Var, f72Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(xc3 xc3Var, rp1 rp1Var) {
        g72 g72Var;
        if (rp1Var instanceof g72) {
            g72Var = (g72) rp1Var;
            int i = g72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g72Var.Z = i - Integer.MIN_VALUE;
            } else {
                g72Var = new g72(this, rp1Var);
            }
        } else {
            g72Var = new g72(this, rp1Var);
        }
        Object obj = g72Var.X;
        int i2 = g72Var.Z;
        rp1 rp1Var2 = null;
        if (i2 == 0) {
            fy9.e(obj);
            bb1 bb1Var = new bb1(xc3Var, rp1Var2, 6);
            g72Var.Z = 1;
            Object objR = this.a.r(bb1Var, g72Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
