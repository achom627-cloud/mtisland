package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro0 {
    public static final WeakHashMap a = new WeakHashMap();

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object a(lj ljVar, g70 g70Var, int i, ns1 ns1Var, int i2, ns1 ns1Var2, int i3, ns1 ns1Var3, Float f, Float f2, sp1 sp1Var) {
        lo0 lo0Var;
        Object obj;
        ns1 ns1Var4;
        int i4;
        int i5 = i3;
        if (sp1Var instanceof lo0) {
            lo0Var = (lo0) sp1Var;
            int i6 = lo0Var.e0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                lo0Var.e0 = i6 - Integer.MIN_VALUE;
            } else {
                lo0Var = new lo0(sp1Var);
            }
        } else {
            lo0Var = new lo0(sp1Var);
        }
        lo0 lo0Var2 = lo0Var;
        Object obj2 = lo0Var2.d0;
        int i7 = lo0Var2.e0;
        hr1 hr1Var = hr1.U;
        if (i7 == 0) {
            fy9.e(obj2);
            int iOrdinal = g70Var.ordinal();
            if (iOrdinal == 0) {
                lo0Var2.X = null;
                lo0Var2.Y = null;
                lo0Var2.Z = null;
                lo0Var2.a0 = i;
                lo0Var2.b0 = i2;
                lo0Var2.c0 = i5;
                lo0Var2.e0 = 1;
                Object objC = c(ljVar, f2, i, ns1Var, 0, lo0Var2);
                if (objC != hr1Var) {
                    return objC;
                }
            } else {
                if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                    ev2.m();
                    return null;
                }
                lo0Var2.X = ljVar;
                lo0Var2.Y = ns1Var3;
                obj = f2;
                lo0Var2.Z = obj;
                lo0Var2.a0 = i;
                lo0Var2.b0 = i2;
                lo0Var2.c0 = i5;
                lo0Var2.e0 = 2;
                if (c(ljVar, f, i2, ns1Var2, 0, lo0Var2) != hr1Var) {
                    ns1Var4 = ns1Var3;
                    i4 = i2;
                }
            }
        }
        if (i7 == 1) {
            fy9.e(obj2);
            return obj2;
        }
        if (i7 != 2) {
            if (i7 == 3) {
                fy9.e(obj2);
                return obj2;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i8 = lo0Var2.c0;
        i4 = lo0Var2.b0;
        i = lo0Var2.a0;
        Object obj3 = lo0Var2.Z;
        ns1Var4 = lo0Var2.Y;
        lj ljVar2 = lo0Var2.X;
        fy9.e(obj2);
        i5 = i8;
        obj = obj3;
        ljVar = ljVar2;
        lo0Var2.X = null;
        lo0Var2.Y = null;
        lo0Var2.Z = null;
        lo0Var2.a0 = i;
        lo0Var2.b0 = i4;
        lo0Var2.c0 = i5;
        lo0Var2.e0 = 3;
        Object objC2 = c(ljVar, obj, i5, ns1Var4, 0, lo0Var2);
        return objC2 == hr1Var ? hr1Var : objC2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(lj ljVar, float f, int i, km2 km2Var, int i2, rp1 rp1Var) {
        wn0 wn0Var;
        if (rp1Var instanceof wn0) {
            wn0Var = (wn0) rp1Var;
            int i3 = wn0Var.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wn0Var.Y = i3 - Integer.MIN_VALUE;
            } else {
                wn0Var = new wn0(rp1Var);
            }
        } else {
            wn0Var = new wn0(rp1Var);
        }
        wn0 wn0Var2 = wn0Var;
        Object obj = wn0Var2.X;
        int i4 = wn0Var2.Y;
        if (i4 == 0) {
            fy9.e(obj);
            Float f2 = new Float(f);
            lj7 lj7Var = new lj7(i, i2, km2Var);
            wn0Var2.Y = 1;
            Object objC = lj.c(ljVar, f2, lj7Var, null, null, wn0Var2, 12);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i4 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object c(lj ljVar, Object obj, int i, km2 km2Var, int i2, sp1 sp1Var) {
        vn0 vn0Var;
        if (sp1Var instanceof vn0) {
            vn0Var = (vn0) sp1Var;
            int i3 = vn0Var.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vn0Var.Y = i3 - Integer.MIN_VALUE;
            } else {
                vn0Var = new vn0(sp1Var);
            }
        } else {
            vn0Var = new vn0(sp1Var);
        }
        vn0 vn0Var2 = vn0Var;
        Object obj2 = vn0Var2.X;
        int i4 = vn0Var2.Y;
        if (i4 == 0) {
            fy9.e(obj2);
            lj7 lj7Var = new lj7(i, i2, km2Var);
            vn0Var2.Y = 1;
            Object objC = lj.c(ljVar, obj, lj7Var, null, null, vn0Var2, 12);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i4 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj2);
        }
        return mm7.a;
    }

    public static final void d(gr1 gr1Var, xl xlVar, rp0 rp0Var, x83 x83Var) {
        gr1Var.getClass();
        zz0 zz0Var = (zz0) xlVar.V;
        ed0 ed0Var = (ed0) xlVar.W;
        x83Var.getClass();
        if (g58.a) {
            WeakHashMap weakHashMap = qz0.a;
            bn0 bn0Var = ed0Var.h;
            an0 an0Var = (an0) xlVar.X;
            an0Var.m.setValue(qz0.e(ed0Var, an0Var, bn0Var));
            an0Var.n.setValue(qz0.v(ed0Var, bn0Var));
            boolean z = zz0Var instanceof xz0;
            if (z && ed0Var.M == cm.V) {
                qz0.s(gr1Var, xlVar, bn0Var, 0.0f, rp0Var, x83Var);
                return;
            } else if (z) {
                qz0.x(gr1Var, xlVar, bn0Var, ed0Var.f, 0.0f, rp0Var, x83Var);
                return;
            } else {
                qz0.w(gr1Var, xlVar, bn0Var, 0.0f, rp0Var, x83Var);
                return;
            }
        }
        g70 g70Var = ed0Var.O;
        g70 g70Var2 = g70.U;
        boolean z2 = g70Var != g70Var2;
        if (!(zz0Var instanceof xz0)) {
            j(gr1Var, ed0Var, new fo0(x83Var, ed0Var.j(), rp0Var, xlVar, ed0Var.t().m, ed0Var.h, (rp1) null));
            return;
        }
        int iN = ed0Var.n();
        int iL = ed0Var.l();
        int iO = ed0Var.o();
        int iM = ed0Var.m();
        ns1 ns1Var = ed0Var.t().d;
        ns1 ns1Var2 = ed0Var.t().e;
        ns1 ns1Var3 = ed0Var.t().l;
        int iQ = ed0Var.q();
        ns1 ns1Var4 = ed0Var.t().h;
        ns1 ns1Var5 = ed0Var.t().i;
        ns1 ns1Var6 = ed0Var.t().j;
        bn0 bn0Var2 = ed0Var.f;
        bn0 bn0Var3 = ed0Var.h;
        ed0Var.t().getClass();
        boolean z3 = z2;
        int iMin = Math.min((int) ((1.0f + ed0Var.N) * 180.0f), ed0Var.o());
        ed0Var.t().getClass();
        int i = (int) ((1.0f + ed0Var.N) * 400.0f);
        ns1 ns1Var7 = ed0Var.t().q;
        ns1 ns1Var8 = ed0Var.t().r;
        float fM = ed0Var.m() + ed0Var.o();
        ed0Var.t().getClass();
        int i2 = (int) (fM * 0.5f);
        int iM2 = ed0Var.m() + ed0Var.o();
        float fM2 = ed0Var.m() + ed0Var.o();
        ed0Var.t().getClass();
        int i3 = iM2 - ((int) (fM2 * 0.5f));
        ns1 ns1Var9 = ed0Var.t().s;
        ns1 ns1Var10 = ed0Var.t().t;
        float f = bn0Var3.i;
        j(gr1Var, ed0Var, new co0(x83Var, z3, iO, rp0Var, iM, iQ, iL, ns1Var6, ns1Var3, iN, xlVar, bn0Var2, ns1Var, bn0Var3, ns1Var2, ed0Var.O != g70Var2 ? 1.04f : 1.0f, i2, ns1Var9, i3, ns1Var10, iMin, ns1Var7, i, ns1Var8, ns1Var4, ns1Var5, null));
    }

    public static final void e(gr1 gr1Var, xl xlVar, x83 x83Var, x83 x83Var2) {
        float f;
        gr1Var.getClass();
        xlVar.getClass();
        ed0 ed0Var = (ed0) xlVar.W;
        x83Var2.getClass();
        if (!g58.a) {
            g70 g70Var = ed0Var.O;
            ns1 ns1Var = ed0Var.t().c;
            int iP = ed0Var.p();
            ns1 ns1Var2 = ed0Var.t().a;
            ed0Var.t().getClass();
            int i = (int) ((1.0f + ed0Var.N) * 260.0f);
            ns1 ns1Var3 = ed0Var.t().b;
            ns1 ns1Var4 = ed0Var.t().k;
            ed0Var.t().getClass();
            int i2 = (int) ((1.0f + ed0Var.N) * 380.0f);
            ed0Var.e();
            j(gr1Var, ed0Var, new ko0(g70Var, i2, iP, ns1Var4, ns1Var, ed0Var, x83Var2, x83Var, xlVar, ed0Var.j, ed0Var.k, ns1Var2, i, ns1Var3, null));
            return;
        }
        WeakHashMap weakHashMap = qz0.a;
        an0 an0Var = (an0) xlVar.X;
        an0Var.m.setValue(qz0.e(ed0Var, an0Var, ed0Var.k));
        lj ljVar = an0Var.d;
        lj ljVar2 = an0Var.c;
        an0Var.n.setValue(null);
        cm cmVar = ed0Var.M;
        cm cmVar2 = cm.V;
        g70 g70Var2 = g70.U;
        vr vrVar = g58.k;
        if (cmVar == cmVar2) {
            ed0Var.e();
            bn0 bn0Var = ed0Var.k;
            bn0 bn0Var2 = ed0Var.j;
            f = ed0Var.O == g70Var2 ? 0.0f : 1.25f;
            float fR = qz0.r(ed0Var, an0Var);
            float f2 = bn0Var.i;
            float f3 = f * fR;
            float fB = uq1.b(bn0Var2.i, f2, f3, f2);
            float f4 = bn0Var.j;
            float fB2 = uq1.b(bn0Var2.j, f4, f3, f4);
            vr vrVar2 = g58.f;
            float F = qz0.F(ed0Var, vrVar2);
            xy6 xy6VarH = qz0.h(qz0.g(((Number) ljVar2.e()).floatValue(), bn0Var.i, fB, F, 0.0f, 0.9f), vrVar2, ed0Var);
            xy6 xy6VarH2 = qz0.h(qz0.g(((Number) ljVar.e()).floatValue(), bn0Var.j, fB2, F, 0.0f, 0.9f), vrVar2, ed0Var);
            vr vrVar3 = g58.g;
            j(gr1Var, ed0Var, new ty0(an0Var, bn0Var, x83Var, x83Var2, qz0.G(ed0Var, vrVar), qz0.q(ed0Var, vrVar3), (float) Math.sqrt(qz0.F(ed0Var, vrVar3)), xy6VarH, (float) Math.sqrt(F), xy6VarH2, qz0.G(ed0Var, vrVar3), ed0Var, (rp1) null));
            return;
        }
        ed0Var.e();
        bn0 bn0Var3 = ed0Var.k;
        bn0 bn0Var4 = ed0Var.j;
        f = ed0Var.O == g70Var2 ? 0.0f : 1.25f;
        vr vrVar4 = g58.b;
        xy6 xy6VarQ = qz0.q(ed0Var, vrVar4);
        xy6 xy6VarG = qz0.G(ed0Var, vrVar4);
        float fR2 = qz0.r(ed0Var, an0Var);
        float f5 = bn0Var3.i;
        float f6 = f * fR2;
        float fB3 = uq1.b(bn0Var4.i, f5, f6, f5);
        float f7 = bn0Var3.j;
        float fB4 = uq1.b(bn0Var4.j, f7, f6, f7);
        float F2 = qz0.F(ed0Var, vrVar4);
        float f8 = ((zz0) xlVar.V) instanceof yz0 ? 0.0f : 7.0f / (ed0Var.N + 1.0f);
        float f9 = f8;
        j(gr1Var, ed0Var, new ty0(an0Var, bn0Var3, x83Var, x83Var2, ed0Var, xy6VarG, qz0.h(qz0.g(((Number) ljVar2.e()).floatValue(), bn0Var3.i, fB3, F2, f8, 0.91f), vrVar4, ed0Var), F2, f9, qz0.h(qz0.g(((Number) ljVar.e()).floatValue(), bn0Var3.j, fB4, F2, f9, 0.91f), vrVar4, ed0Var), xy6VarQ, qz0.G(ed0Var, vrVar), (rp1) null));
    }

    public static final void g(gr1 gr1Var, xl xlVar, z83 z83Var, x83 x83Var) {
        gr1Var.getClass();
        zz0 zz0Var = (zz0) xlVar.V;
        ed0 ed0Var = (ed0) xlVar.W;
        x83Var.getClass();
        if (g58.a) {
            WeakHashMap weakHashMap = qz0.a;
            an0 an0Var = (an0) xlVar.X;
            an0Var.m.setValue(qz0.e(ed0Var, an0Var, ed0Var.m));
            an0Var.n.setValue(qz0.v(ed0Var, ed0Var.m));
            boolean z = zz0Var instanceof xz0;
            if (z && ed0Var.M == cm.V) {
                qz0.s(gr1Var, xlVar, ed0Var.m, 1.0f, z83Var, x83Var);
                return;
            }
            bn0 bn0Var = ed0Var.m;
            if (z) {
                qz0.x(gr1Var, xlVar, bn0Var, ed0Var.l, 1.0f, z83Var, x83Var);
                return;
            } else {
                qz0.w(gr1Var, xlVar, bn0Var, 1.0f, z83Var, x83Var);
                return;
            }
        }
        g70 g70Var = ed0Var.O;
        boolean z2 = zz0Var instanceof xz0;
        g70 g70Var2 = g70.U;
        boolean z3 = (g70Var == g70Var2 || (zz0Var instanceof yz0)) ? false : true;
        if (!z2) {
            ed0Var.t().getClass();
            j(gr1Var, ed0Var, new fo0(x83Var, (int) ((1.0f + ed0Var.N) * 560.0f), ed0Var.t().n, z83Var, xlVar, ed0Var.m, (rp1) null));
            return;
        }
        bn0 bn0Var2 = ed0Var.l;
        bn0 bn0Var3 = ed0Var.m;
        ed0Var.t().getClass();
        int iMin = Math.min((int) ((ed0Var.N + 1.0f) * 180.0f), ed0Var.o());
        ed0Var.t().getClass();
        int i = (int) ((ed0Var.N + 1.0f) * 400.0f);
        ns1 ns1Var = ed0Var.t().q;
        ns1 ns1Var2 = ed0Var.t().r;
        float fM = ed0Var.m() + ed0Var.o();
        ed0Var.t().getClass();
        int i2 = (int) (fM * 0.5f);
        int iM = ed0Var.m() + ed0Var.o();
        float fM2 = ed0Var.m() + ed0Var.o();
        ed0Var.t().getClass();
        int i3 = iM - ((int) (fM2 * 0.5f));
        ns1 ns1Var3 = ed0Var.t().s;
        ns1 ns1Var4 = ed0Var.t().t;
        float f = bn0Var3.i;
        float f2 = ed0Var.O != g70Var2 ? 1.04f : 1.0f;
        boolean z4 = z3;
        j(gr1Var, ed0Var, new mo0(x83Var, z4, ed0Var.n(), z83Var, ed0Var.l(), ed0Var.q(), ed0Var.t().j, ed0Var.t().l, xlVar, bn0Var2, ed0Var.t().d, bn0Var3, ed0Var.t().e, ed0Var.o(), ed0Var.t().f, ed0Var.m(), ed0Var.t().g, f2, i2, ns1Var3, i3, ns1Var4, iMin, ns1Var, i, ns1Var2, ed0Var.t().h, ed0Var.t().i, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(lj ljVar, List list, rp1 rp1Var) {
        no0 no0Var;
        lj ljVar2;
        Iterator it;
        if (rp1Var instanceof no0) {
            no0Var = (no0) rp1Var;
            int i = no0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                no0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                no0Var = new no0(rp1Var);
            }
        } else {
            no0Var = new no0(rp1Var);
        }
        Object obj = no0Var.Z;
        int i2 = no0Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            ljVar2 = ljVar;
            it = list.iterator();
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = no0Var.Y;
            lj ljVar3 = no0Var.X;
            fy9.e(obj);
            ljVar2 = ljVar3;
        }
        no0 no0Var2 = no0Var;
        while (it.hasNext()) {
            yi yiVar = (yi) it.next();
            Float f = yiVar.a;
            int i3 = yiVar.b;
            km2 km2Var = yiVar.c;
            int i4 = yiVar.d;
            no0Var2.X = ljVar2;
            no0Var2.Y = it;
            no0Var2.a0 = 1;
            Object objC = c(ljVar2, f, i3, km2Var, i4, no0Var2);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        }
        return mm7.a;
    }

    public static final void i(ed0 ed0Var) {
        WeakHashMap weakHashMap = a;
        synchronized (weakHashMap) {
            t04 t04Var = (t04) weakHashMap.remove(ed0Var);
            if (t04Var != null) {
                t04Var.m(null);
            }
        }
    }

    public static final void j(gr1 gr1Var, ed0 ed0Var, n93 n93Var) {
        gr1Var.getClass();
        ed0Var.getClass();
        i(ed0Var);
        dz6 dz6VarE = t7a.e(gr1Var, null, null, new po0(n93Var, null, 0), 3);
        WeakHashMap weakHashMap = a;
        synchronized (weakHashMap) {
            weakHashMap.put(ed0Var, dz6VarE);
        }
        dz6VarE.b0(new n(20, ed0Var, dz6VarE));
    }

    public static final void k(gr1 gr1Var, xl xlVar) {
        gr1Var.getClass();
        i((ed0) xlVar.W);
        t7a.e(gr1Var, null, null, new qo0(xlVar, null, 0), 3);
    }

    public static final void l(gr1 gr1Var, xl xlVar) {
        gr1Var.getClass();
        i((ed0) xlVar.W);
        t7a.e(gr1Var, null, null, new qo0(xlVar, null, 2), 3);
    }
}
