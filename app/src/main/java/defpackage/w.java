package defpackage;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends qb2 implements oq5, b44, qk6, kl1, l95, ev3, rb3 {
    public us5 A0;
    public nx4 B0;
    public boolean C0;
    public dz6 D0;
    public nx4 k0;
    public ru3 l0;
    public boolean m0;
    public String n0;
    public y76 o0;
    public boolean p0;
    public x83 q0;
    public final g53 r0;
    public ru3 s0;
    public tc3 t0;
    public String u0 = "idle";
    public ob2 v0;
    public us5 w0;
    public ol3 x0;
    public final qx4 y0;
    public long z0;

    public w(nx4 nx4Var, ru3 ru3Var, boolean z, boolean z2, String str, y76 y76Var, x83 x83Var) {
        this.k0 = nx4Var;
        this.l0 = ru3Var;
        this.m0 = z;
        this.n0 = str;
        this.o0 = y76Var;
        this.p0 = z2;
        this.q0 = x83Var;
        this.r0 = new g53(nx4Var, 0, new p(1, this, w.class, "onFocusChange", "onFocusChange(Z)V", 0, 0, 0));
        int i = kg4.a;
        this.y0 = new qx4(6);
        this.z0 = 0L;
        nx4 nx4Var2 = this.k0;
        this.B0 = nx4Var2;
        this.C0 = nx4Var2 == null;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    public void O(dq5 dq5Var, eq5 eq5Var, long j) {
        long j2 = (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
        this.z0 = (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
        i1();
        if (this.p0) {
            if (this.t0 == null) {
                tc3 tc3Var = new tc3(this);
                X0(tc3Var);
                this.t0 = tc3Var;
            }
            if (eq5Var == eq5.V) {
                int i = dq5Var.f;
                rp1 rp1Var = null;
                if (i == 4) {
                    t7a.e(L0(), null, null, new v(this, rp1Var, 0), 3);
                } else if (i == 5) {
                    t7a.e(L0(), null, null, new v(this, rp1Var, 1), 3);
                }
            }
        }
    }

    @Override // defpackage.ku4
    public final void P0() {
        Q();
        if (!this.C0) {
            i1();
        }
        if (this.p0) {
            X0(this.r0);
        }
    }

    @Override // defpackage.l95
    public final void Q() {
        if (this.m0) {
            b79.a(this, new m(this, 0));
        }
    }

    @Override // defpackage.ku4
    public final void Q0() {
        c1();
        if (this.B0 == null) {
            this.k0 = null;
        }
        ob2 ob2Var = this.v0;
        if (ob2Var != null) {
            Y0(ob2Var);
        }
        this.v0 = null;
        tc3 tc3Var = this.t0;
        if (tc3Var != null) {
            Y0(tc3Var);
        }
        this.t0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[RETURN] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.b44
    public final boolean b0(KeyEvent keyEvent) {
        boolean z;
        i1();
        long jC = e7a.c(keyEvent);
        boolean z2 = this.p0;
        int i = 3;
        rp1 rp1Var = null;
        qx4 qx4Var = this.y0;
        if (z2) {
            int i2 = 2;
            if (e7a.d(keyEvent) == 2 && u58.g(keyEvent)) {
                if (qx4Var.b(jC)) {
                    z = false;
                } else {
                    us5 us5Var = new us5(this.z0);
                    qx4Var.g(jC, us5Var);
                    if (this.k0 != null) {
                        t7a.e(L0(), null, null, new u(this, us5Var, rp1Var, i2), 3);
                    }
                    z = true;
                }
                if (k1(keyEvent) || z) {
                    return true;
                }
                return false;
            }
        }
        if (this.p0 && e7a.d(keyEvent) == 1 && u58.g(keyEvent)) {
            us5 us5Var2 = (us5) qx4Var.f(jC);
            if (us5Var2 != null) {
                if (this.k0 != null) {
                    t7a.e(L0(), null, null, new u(this, us5Var2, rp1Var, i), 3);
                }
                l1(keyEvent);
            }
            if (us5Var2 != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean b1() {
        j26 j26Var = new j26();
        i18.f(this, tc3.j0, new u4(28, new hc(4, j26Var)));
        if (j26Var.U != null) {
            return true;
        }
        int i = bc1.b;
        ViewParent parent = z99.d(this).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void c1() {
        nx4 nx4Var = this.k0;
        qx4 qx4Var = this.y0;
        if (nx4Var != null) {
            us5 us5Var = this.w0;
            if (us5Var != null) {
                nx4Var.b(new ts5(us5Var));
            }
            us5 us5Var2 = this.A0;
            if (us5Var2 != null) {
                nx4Var.b(new ts5(us5Var2));
            }
            ol3 ol3Var = this.x0;
            if (ol3Var != null) {
                nx4Var.b(new pl3(ol3Var));
            }
            Object[] objArr = qx4Var.c;
            long[] jArr = qx4Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                nx4Var.b(new ts5((us5) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.w0 = null;
        this.A0 = null;
        this.x0 = null;
        qx4Var.a();
    }

    public final long d1(long j) {
        long jG0 = x99.h(this).s0.g0(((yt7) d39.b(this, ol1.t)).g());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jG0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jG0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    public final void e1(boolean z) {
        nx4 nx4Var = this.k0;
        if (nx4Var != null) {
            dz6 dz6Var = this.D0;
            rp1 rp1Var = null;
            if (dz6Var == null || !dz6Var.h()) {
                us5 us5Var = z ? this.A0 : this.w0;
                if (us5Var != null) {
                    ts5 ts5Var = new ts5(us5Var);
                    t04 t04Var = (t04) ((lc0) L0()).V.Q(m7a.d0);
                    t7a.e(L0(), null, null, new q(nx4Var, ts5Var, t04Var != null ? t04Var.b0(new n(0, nx4Var, ts5Var)) : null, rp1Var, 0), 3);
                }
            } else {
                dz6 dz6Var2 = this.D0;
                if (dz6Var2 != null) {
                    dz6Var2.m(null);
                }
            }
            if (z) {
                this.A0 = null;
            } else {
                this.w0 = null;
            }
        }
    }

    public final void f1(long j, boolean z) {
        nx4 nx4Var = this.k0;
        if (nx4Var != null) {
            dz6 dz6Var = this.D0;
            if (dz6Var == null || !dz6Var.h()) {
                us5 us5Var = z ? this.A0 : this.w0;
                if (us5Var != null) {
                    t7a.e(L0(), null, null, new s(us5Var, nx4Var, null), 3);
                }
            } else {
                dz6Var.m(null);
                t7a.e(L0(), null, null, new r(dz6Var, j, nx4Var, (rp1) null, 0), 3);
            }
            if (z) {
                this.A0 = null;
            } else {
                this.w0 = null;
            }
        }
    }

    public final void g1(wu3 wu3Var) {
        nx4 nx4Var = this.k0;
        if (nx4Var != null) {
            us5 us5Var = new us5(wu3Var.c);
            rp1 rp1Var = null;
            if (b1()) {
                this.D0 = t7a.e(L0(), null, null, new t(nx4Var, us5Var, this, rp1Var, 0), 3);
            } else {
                this.A0 = us5Var;
                t7a.e(L0(), null, null, new s(nx4Var, us5Var, null, 1), 3);
            }
        }
    }

    public final void h1(lq5 lq5Var) {
        nx4 nx4Var = this.k0;
        if (nx4Var != null) {
            us5 us5Var = new us5(lq5Var.c);
            rp1 rp1Var = null;
            if (b1()) {
                this.D0 = t7a.e(L0(), null, null, new t(nx4Var, us5Var, this, rp1Var, 1), 3);
            } else {
                this.w0 = us5Var;
                t7a.e(L0(), null, null, new s(nx4Var, us5Var, null, 2), 3);
            }
        }
    }

    public final void i1() {
        if (this.v0 != null) {
            return;
        }
        ru3 ru3Var = this.m0 ? this.s0 : this.l0;
        if (ru3Var != null) {
            if (this.k0 == null) {
                this.k0 = new nx4();
            }
            this.r0.c1(this.k0);
            nx4 nx4Var = this.k0;
            nx4Var.getClass();
            ob2 ob2VarA = ru3Var.a(nx4Var);
            X0(ob2VarA);
            this.v0 = ob2VarA;
        }
    }

    public abstract boolean k1(KeyEvent keyEvent);

    public abstract void l1(KeyEvent keyEvent);

    @Override // defpackage.b44
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        y76 y76Var = this.o0;
        if (y76Var != null) {
            xk6.k(zk6Var, y76Var.a);
        }
        String str = this.n0;
        m mVar = new m(this, 1);
        o34[] o34VarArr = xk6.a;
        zk6Var.b(mk6.b, new l1(str, mVar));
        if (this.p0) {
            this.r0.m0(zk6Var);
        } else {
            zk6Var.b(wk6.j, mm7.a);
        }
        a1(zk6Var);
    }

    public final void m1() {
        hx6 hx6Var = (hx6) d39.b(this, ol1.v);
        if (hx6Var != null) {
            hx6Var.a();
        }
        this.q0.c();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    public final void n1(nx4 nx4Var, ru3 ru3Var, boolean z, boolean z2, String str, y76 y76Var, x83 x83Var) {
        boolean z3;
        boolean z4;
        ob2 ob2Var;
        if (oz3.d(this.B0, nx4Var)) {
            z3 = false;
        } else {
            c1();
            this.B0 = nx4Var;
            this.k0 = nx4Var;
            z3 = true;
        }
        if (!oz3.d(this.l0, ru3Var)) {
            this.l0 = ru3Var;
            z3 = true;
        }
        if (this.m0 != z) {
            this.m0 = z;
            if (z) {
                Q();
            }
            z3 = true;
        }
        boolean z5 = this.p0;
        g53 g53Var = this.r0;
        if (z5 != z2) {
            if (z2) {
                X0(g53Var);
            } else {
                Y0(g53Var);
                c1();
            }
            o1a.c(this);
            if (!z2) {
                ob2 ob2Var2 = this.t0;
                if (ob2Var2 != null) {
                    Y0(ob2Var2);
                }
                this.t0 = null;
                this.u0 = "idle";
            }
            this.p0 = z2;
        }
        if (!oz3.d(this.n0, str)) {
            this.n0 = str;
            o1a.c(this);
        }
        if (!oz3.d(this.o0, y76Var)) {
            this.o0 = y76Var;
            o1a.c(this);
        }
        this.q0 = x83Var;
        boolean z6 = this.C0;
        nx4 nx4Var2 = this.B0;
        if (z6 != (nx4Var2 == null)) {
            boolean z7 = nx4Var2 == null;
            this.C0 = z7;
            z4 = (z7 || this.v0 != null) ? z3 : true;
        }
        if (z4 && ((ob2Var = this.v0) != null || !this.C0)) {
            if (ob2Var != null) {
                Y0(ob2Var);
            }
            this.v0 = null;
            i1();
        }
        g53Var.c1(this.k0);
    }

    @Override // defpackage.qk6
    public final boolean q0() {
        return true;
    }

    @Override // defpackage.rb3
    public final String z0() {
        return this.u0;
    }

    public void a1(zk6 zk6Var) {
    }

    public void j1() {
    }
}
