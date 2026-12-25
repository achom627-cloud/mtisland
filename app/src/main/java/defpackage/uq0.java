package defpackage;

import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uq0 extends e67 implements n93 {
    public final /* synthetic */ fi5 A0;
    public final /* synthetic */ an0 B0;
    public final /* synthetic */ qz6 C0;
    public final /* synthetic */ dt7 D0;
    public xz0 Y;
    public xl Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ qz6 f0;
    public final /* synthetic */ ed0 g0;
    public final /* synthetic */ oy4 h0;
    public final /* synthetic */ oy4 i0;
    public final /* synthetic */ oy4 j0;
    public final /* synthetic */ oy4 k0;
    public final /* synthetic */ fi5 l0;
    public final /* synthetic */ qx0 m0;
    public final /* synthetic */ oy4 n0;
    public final /* synthetic */ oy4 o0;
    public final /* synthetic */ oy4 p0;
    public final /* synthetic */ oy4 q0;
    public final /* synthetic */ bx6 r0;
    public final /* synthetic */ oy4 s0;
    public final /* synthetic */ z83 t0;
    public final /* synthetic */ kj1 u0;
    public final /* synthetic */ dc2 v0;
    public final /* synthetic */ fi5 w0;
    public final /* synthetic */ fi5 x0;
    public final /* synthetic */ qz6 y0;
    public final /* synthetic */ qz6 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq0(oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, qz6 qz6Var, ed0 ed0Var, oy4 oy4Var4, oy4 oy4Var5, oy4 oy4Var6, oy4 oy4Var7, fi5 fi5Var, qx0 qx0Var, oy4 oy4Var8, oy4 oy4Var9, oy4 oy4Var10, oy4 oy4Var11, bx6 bx6Var, oy4 oy4Var12, z83 z83Var, kj1 kj1Var, dc2 dc2Var, fi5 fi5Var2, fi5 fi5Var3, qz6 qz6Var2, qz6 qz6Var3, fi5 fi5Var4, an0 an0Var, qz6 qz6Var4, dt7 dt7Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = qz6Var;
        this.g0 = ed0Var;
        this.h0 = oy4Var4;
        this.i0 = oy4Var5;
        this.j0 = oy4Var6;
        this.k0 = oy4Var7;
        this.l0 = fi5Var;
        this.m0 = qx0Var;
        this.n0 = oy4Var8;
        this.o0 = oy4Var9;
        this.p0 = oy4Var10;
        this.q0 = oy4Var11;
        this.r0 = bx6Var;
        this.s0 = oy4Var12;
        this.t0 = z83Var;
        this.u0 = kj1Var;
        this.v0 = dc2Var;
        this.w0 = fi5Var2;
        this.x0 = fi5Var3;
        this.y0 = qz6Var2;
        this.z0 = qz6Var3;
        this.A0 = fi5Var4;
        this.B0 = an0Var;
        this.C0 = qz6Var4;
        this.D0 = dt7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((uq0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        uq0 uq0Var = new uq0(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, rp1Var);
        uq0Var.b0 = obj;
        return uq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x010f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x013c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Code duplicated, block: B:55:0x016d  */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0201  */
    /* JADX WARN: Code duplicated, block: B:76:0x0227  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object obj2;
        y31 y31Var;
        ed0 ed0Var;
        Object obj3;
        hr1 hr1Var;
        Object next;
        Object obj4;
        oy4 oy4Var;
        zz0 zz0Var;
        boolean zD;
        an0 an0Var;
        fi5 fi5Var;
        yz0 yz0Var;
        wz0 wz0Var;
        float fI;
        mm7 mm7Var;
        xl xlVar;
        float fJ;
        boolean zD2;
        dt7 dt7Var;
        qz6 qz6Var;
        bx6 bx6Var;
        xl xlVar2;
        gr1 gr1Var = (gr1) this.b0;
        int i = this.a0;
        oy4 oy4Var2 = this.s0;
        mm7 mm7Var2 = mm7.a;
        qx0 qx0Var = this.m0;
        oy4 oy4Var3 = this.k0;
        ed0 ed0Var2 = this.g0;
        hr1 hr1Var2 = hr1.U;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.Y;
                fy9.e(obj);
            } else {
                if (i != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xlVar2 = this.Z;
                fy9.e(obj);
                mm7Var = mm7Var2;
            }
            ro0.e(gr1Var, xlVar2, new rh(oy4Var3, 6), new hq0(qx0Var, oy4Var2));
            return mm7Var;
        }
        fy9.e(obj);
        obj2 = (zz0) this.c0.getValue();
        Boolean bool = Boolean.FALSE;
        this.d0.setValue(bool);
        this.e0.setValue(bool);
        er0 er0Var = (er0) this.f0.getValue();
        if (er0Var != null) {
            ch5 ch5Var = (ch5) this.t0.n(er0Var);
            ed0Var2.A(((Number) ch5Var.U).floatValue(), ((Number) ch5Var.V).floatValue());
        }
        ed0Var2.a((ie3) this.h0.getValue());
        if (obj2 instanceof xz0) {
            xz0 xz0Var = (xz0) obj2;
            g21 g21Var = xz0Var.a;
            w11 w11Var = g21Var instanceof w11 ? (w11) g21Var : null;
            if (w11Var != null) {
                Iterator it = w11Var.c.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((y31) next).a.c != x31.Y);
                y31Var = (y31) next;
            } else {
                y31Var = null;
            }
            this.i0.setValue(y31Var);
            g21 g21Var2 = xz0Var.a;
            this.b0 = gr1Var;
            this.Y = xz0Var;
            this.a0 = 1;
            ed0Var = ed0Var2;
            obj3 = obj2;
            hr1Var = hr1Var2;
            if (f58.r(ed0Var, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, g21Var2, this) != hr1Var) {
            }
            return hr1Var;
        }
        obj4 = obj3;
        oy4Var = this.j0;
        zz0Var = (zz0) oy4Var.getValue();
        zD = oz3.d(obj4, zz0Var);
        an0Var = this.B0;
        fi5Var = this.A0;
        yz0Var = yz0.a;
        wz0Var = wz0.a;
        if (zD) {
            if (oz3.d(obj4, wz0Var)) {
                ro0.k(gr1Var, f58.h(fi5Var, oy4Var, ed0Var, an0Var));
                return mm7Var2;
            }
            if (oz3.d(obj4, yz0Var)) {
                ro0.l(gr1Var, f58.h(fi5Var, oy4Var, ed0Var, an0Var));
                return mm7Var2;
            }
            if (obj4 instanceof xz0) {
                ev2.m();
                return null;
            }
            xl xlVarH = f58.h(fi5Var, oy4Var, ed0Var, an0Var);
            WeakHashMap weakHashMap = ro0.a;
            gr1Var.getClass();
            ro0.i((ed0) xlVarH.W);
            t7a.e(gr1Var, null, null, new qo0(xlVarH, null, 1), 3);
            oy4Var3.setValue(Boolean.TRUE);
            return mm7Var2;
        }
        oy4Var3.setValue(Boolean.FALSE);
        fI = fi5Var.i();
        mm7Var = mm7Var2;
        fi5Var.k(0.0f);
        xlVar = new xl((zz0) oy4Var.getValue(), ed0Var, an0Var, fI);
        oy4Var.setValue(obj4);
        if (oz3.d(obj4, yz0Var)) {
            fJ = qz0.j(qz0.k(fI));
        } else {
            fJ = 1.0f;
        }
        this.l0.k(fJ);
        qx0Var.v(true);
        if (obj4 instanceof xz0) {
            xz0 xz0Var2 = (xz0) obj4;
            this.n0.setValue(xz0Var2.a);
            this.o0.setValue(Boolean.valueOf(xz0Var2.b));
            this.p0.setValue(new Long(xz0Var2.c));
            this.q0.setValue(Boolean.TRUE);
            this.b0 = gr1Var;
            this.Y = null;
            this.Z = xlVar;
            this.a0 = 2;
            if (fi3.c(this) != hr1Var) {
                xlVar2 = xlVar;
                ro0.e(gr1Var, xlVar2, new rh(oy4Var3, 6), new hq0(qx0Var, oy4Var2));
                return mm7Var;
            }
            return hr1Var;
        }
        zD2 = oz3.d(obj4, wz0Var);
        dt7Var = this.D0;
        qz6Var = this.C0;
        bx6Var = this.r0;
        if (zD2) {
            if (bx6Var != null) {
                ((sb2) bx6Var).a();
            }
            qx0Var.b(fm0.p);
            ed0Var.f(zz0Var);
            ro0.d(gr1Var, xlVar, new rp0(qz6Var, dt7Var, 2), new hg(qx0Var, this.q0, this.s0, this.n0, this.i0, 3));
            return mm7Var;
        }
        if (oz3.d(obj4, yz0Var)) {
            ev2.m();
            return null;
        }
        if (bx6Var != null) {
            ((sb2) bx6Var).a();
        }
        ed0Var.g(zz0Var);
        oy4Var2.setValue(Boolean.TRUE);
        ro0.g(gr1Var, xlVar, new rp0(qz6Var, dt7Var, 3), new hg(this.l0, qx0Var, this.i0, this.q0, this.n0, 4));
        return mm7Var;
        obj3 = obj2;
        ed0Var = ed0Var2;
        hr1Var = hr1Var2;
        obj4 = obj3;
        oy4Var = this.j0;
        zz0Var = (zz0) oy4Var.getValue();
        zD = oz3.d(obj4, zz0Var);
        an0Var = this.B0;
        fi5Var = this.A0;
        yz0Var = yz0.a;
        wz0Var = wz0.a;
        if (zD) {
            if (oz3.d(obj4, wz0Var)) {
                ro0.k(gr1Var, f58.h(fi5Var, oy4Var, ed0Var, an0Var));
                return mm7Var2;
            }
            if (oz3.d(obj4, yz0Var)) {
                ro0.l(gr1Var, f58.h(fi5Var, oy4Var, ed0Var, an0Var));
                return mm7Var2;
            }
            if (obj4 instanceof xz0) {
                ev2.m();
                return null;
            }
            xl xlVarH2 = f58.h(fi5Var, oy4Var, ed0Var, an0Var);
            WeakHashMap weakHashMap2 = ro0.a;
            gr1Var.getClass();
            ro0.i((ed0) xlVarH2.W);
            t7a.e(gr1Var, null, null, new qo0(xlVarH2, null, 1), 3);
            oy4Var3.setValue(Boolean.TRUE);
            return mm7Var2;
        }
        oy4Var3.setValue(Boolean.FALSE);
        fI = fi5Var.i();
        mm7Var = mm7Var2;
        fi5Var.k(0.0f);
        xlVar = new xl((zz0) oy4Var.getValue(), ed0Var, an0Var, fI);
        oy4Var.setValue(obj4);
        if (oz3.d(obj4, yz0Var)) {
            fJ = qz0.j(qz0.k(fI));
        } else {
            fJ = 1.0f;
        }
        this.l0.k(fJ);
        qx0Var.v(true);
        if (obj4 instanceof xz0) {
            xz0 xz0Var3 = (xz0) obj4;
            this.n0.setValue(xz0Var3.a);
            this.o0.setValue(Boolean.valueOf(xz0Var3.b));
            this.p0.setValue(new Long(xz0Var3.c));
            this.q0.setValue(Boolean.TRUE);
            this.b0 = gr1Var;
            this.Y = null;
            this.Z = xlVar;
            this.a0 = 2;
            if (fi3.c(this) != hr1Var) {
                xlVar2 = xlVar;
                ro0.e(gr1Var, xlVar2, new rh(oy4Var3, 6), new hq0(qx0Var, oy4Var2));
                return mm7Var;
            }
            return hr1Var;
        }
        zD2 = oz3.d(obj4, wz0Var);
        dt7Var = this.D0;
        qz6Var = this.C0;
        bx6Var = this.r0;
        if (zD2) {
            if (bx6Var != null) {
                ((sb2) bx6Var).a();
            }
            qx0Var.b(fm0.p);
            ed0Var.f(zz0Var);
            ro0.d(gr1Var, xlVar, new rp0(qz6Var, dt7Var, 2), new hg(qx0Var, this.q0, this.s0, this.n0, this.i0, 3));
            return mm7Var;
        }
        if (oz3.d(obj4, yz0Var)) {
            ev2.m();
            return null;
        }
        if (bx6Var != null) {
            ((sb2) bx6Var).a();
        }
        ed0Var.g(zz0Var);
        oy4Var2.setValue(Boolean.TRUE);
        ro0.g(gr1Var, xlVar, new rp0(qz6Var, dt7Var, 3), new hg(this.l0, qx0Var, this.i0, this.q0, this.n0, 4));
        return mm7Var;
    }
}
