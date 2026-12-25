package defpackage;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kf6 extends ni2 implements b44, qk6 {
    public final b25 D0;
    public a0 E0;
    public f1 F0;
    public boolean G0;
    public boolean H0;
    public mv4 I0;
    public ih7 J0;
    public final g92 K0;
    public final wf6 L0;
    public final if6 M0;
    public final b53 N0;
    public final jo1 O0;

    public kf6(ie ieVar, m80 m80Var, v03 v03Var, nx4 nx4Var, vd5 vd5Var, lf6 lf6Var, boolean z, boolean z2) {
        super(i70.a, z, nx4Var, vd5Var);
        this.D0 = new b25();
        g92 g92Var = new g92(new q82(new zm4((dc2) gf6.c)));
        this.K0 = g92Var;
        wf6 wf6Var = new wf6(lf6Var, ieVar, v03Var == null ? g92Var : v03Var, vd5Var, z2, this.D0, this, new jf6(this, 0));
        this.L0 = wf6Var;
        if6 if6Var = new if6(wf6Var, z);
        this.M0 = if6Var;
        b53 b53Var = new b53(2, null, 10);
        X0(b53Var);
        this.N0 = b53Var;
        jo1 jo1Var = new jo1(vd5Var, wf6Var, z2, m80Var, new jf6(this, 1));
        X0(jo1Var);
        this.O0 = jo1Var;
        X0(new f25(if6Var, this.D0));
        j80 j80Var = new j80();
        j80Var.i0 = jo1Var;
        X0(j80Var);
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ni2, defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        boolean z;
        int i;
        List list = dq5Var.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((Boolean) this.l0.n(new tq5(((lq5) list.get(i2)).i))).booleanValue()) {
                super.O(dq5Var, eq5Var, j);
                break;
            }
        }
        if (this.m0) {
            if (this.u0 == null) {
                tc3 tc3Var = new tc3(this);
                X0(tc3Var);
                this.u0 = tc3Var;
            }
            rp1 rp1Var = null;
            int i3 = 10;
            int i4 = 6;
            eq5 eq5Var2 = eq5.U;
            if (eq5Var == eq5Var2 && dq5Var.f == 6) {
                if (this.G0) {
                    z = true;
                } else {
                    z = true;
                    this.I0 = new mv4(this.L0, new i36(i4, ViewConfiguration.get(z99.d(this).getContext())), new hj1(2, this, kf6.class, "onMouseWheelScrollStopped", "onMouseWheelScrollStopped-TH1AsA0(J)V", 4, 1), x99.h(this).s0);
                    this.G0 = true;
                }
                mv4 mv4Var = this.I0;
                if (mv4Var != null) {
                    gr1 gr1VarL0 = L0();
                    if (mv4Var.h == null) {
                        mv4Var.h = t7a.e(gr1VarL0, null, null, new hn3(mv4Var, rp1Var, i3), 3);
                    }
                }
            } else {
                z = true;
            }
            mv4 mv4Var2 = this.I0;
            eq5 eq5Var3 = eq5.V;
            if (mv4Var2 != null && dq5Var.f == 6) {
                List list2 = dq5Var.a;
                int size2 = list2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        if (eq5Var == eq5Var2 && mv4Var2.d) {
                            mv4Var2.f(dq5Var);
                            j45.a(dq5Var);
                        }
                        if (eq5Var != eq5Var3 || mv4Var2.d || !mv4Var2.f(dq5Var)) {
                            break;
                            break;
                            break;
                        } else {
                            j45.a(dq5Var);
                            break;
                        }
                    }
                    if (((lq5) list2.get(i5)).c()) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            if (eq5Var == eq5Var2 && ((i = dq5Var.f) == 10 || i == 11 || i == 12)) {
                if (!this.H0) {
                    this.J0 = new ih7(this.L0, new hj1(2, this, kf6.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4, 2), x99.h(this).s0);
                    this.H0 = z;
                }
                ih7 ih7Var = this.J0;
                if (ih7Var != null) {
                    gr1 gr1VarL1 = L0();
                    if (ih7Var.g == null) {
                        ih7Var.g = t7a.e(gr1VarL1, null, null, new hf(ih7Var, rp1Var, 27), 3);
                    }
                }
            }
            ih7 ih7Var2 = this.J0;
            if (ih7Var2 != null) {
                int i6 = dq5Var.f;
                if (i6 == 10 || i6 == 11 || i6 == 12) {
                    List list3 = dq5Var.a;
                    int size3 = list3.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        if (((lq5) list3.get(i7)).c()) {
                            return;
                        }
                    }
                    if (eq5Var == eq5Var2 && ih7Var2.d) {
                        ih7Var2.d(dq5Var);
                        j45.a(dq5Var);
                    }
                    if (eq5Var == eq5Var3 && !ih7Var2.d && ih7Var2.d(dq5Var)) {
                        j45.a(dq5Var);
                    }
                }
            }
        }
    }

    @Override // defpackage.ku4
    public final void P0() {
        mv4 mv4Var = this.I0;
        if (mv4Var != null) {
            mv4Var.c = x99.h(this).s0;
        }
        ih7 ih7Var = this.J0;
        if (ih7Var != null) {
            ih7Var.c = x99.h(this).s0;
        }
        if (this.h0) {
            dc2 dc2Var = x99.h(this).s0;
            g92 g92Var = this.K0;
            g92Var.getClass();
            g92Var.a = new q82(new zm4(dc2Var));
        }
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        n0();
        mv4 mv4Var = this.I0;
        if (mv4Var != null) {
            mv4Var.c = x99.h(this).s0;
        }
        ih7 ih7Var = this.J0;
        if (ih7Var != null) {
            ih7Var.c = x99.h(this).s0;
        }
        n0();
        if (this.h0) {
            dc2 dc2Var = x99.h(this).s0;
            g92 g92Var = this.K0;
            g92Var.getClass();
            g92Var.a = new q82(new zm4(dc2Var));
        }
    }

    @Override // defpackage.b44
    public final boolean b0(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (!this.m0 || ((!v34.a(e7a.c(keyEvent), v34.D) && !v34.a(k7a.a(keyEvent.getKeyCode()), v34.C)) || e7a.d(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z = this.L0.d == vd5.U;
        jo1 jo1Var = this.O0;
        if (z) {
            int iY0 = (int) (jo1Var.Y0() & 4294967295L);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(v34.a(k7a.a(keyEvent.getKeyCode()), v34.C) ? iY0 : -iY0)));
        } else {
            int iY1 = (int) (jo1Var.Y0() >> 32);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(v34.a(k7a.a(keyEvent.getKeyCode()), v34.C) ? iY1 : -iY1)) << 32);
        }
        t7a.e(L0(), null, null, new f1(this, jFloatToRawIntBits, null, 1), 3);
        return true;
    }

    @Override // defpackage.ni2
    public final Object e1(mi2 mi2Var, mi2 mi2Var2) {
        wf6 wf6Var = this.L0;
        Object objG = wf6Var.g(vy4.V, new zx5(mi2Var, wf6Var, null, 6), mi2Var2);
        return objG == hr1.U ? objG : mm7.a;
    }

    @Override // defpackage.ni2
    public final void k1(sh2 sh2Var) {
        if (this.h0) {
            t7a.e(this.D0.c(), null, null, new xi5(sh2Var, this, (rp1) null, 11), 3);
        }
    }

    @Override // defpackage.b44
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        if (this.m0 && (this.E0 == null || this.F0 == null)) {
            this.E0 = new a0(1, this);
            this.F0 = new f1(this, null);
        }
        a0 a0Var = this.E0;
        if (a0Var != null) {
            o34[] o34VarArr = xk6.a;
            zk6Var.b(mk6.d, new l1(null, a0Var));
        }
        f1 f1Var = this.F0;
        if (f1Var != null) {
            o34[] o34VarArr2 = xk6.a;
            zk6Var.b(mk6.e, f1Var);
        }
    }

    @Override // defpackage.ni2
    public final boolean p1() {
        wf6 wf6Var = this.L0;
        if (wf6Var.a.b()) {
            return true;
        }
        ie ieVar = wf6Var.b;
        return ieVar != null ? ieVar.e() : false;
    }

    public final void s1(ie ieVar, m80 m80Var, v03 v03Var, nx4 nx4Var, vd5 vd5Var, lf6 lf6Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.m0 != z) {
            this.M0.V = z;
            this.E0 = null;
            this.F0 = null;
            o1a.c(this);
        }
        if (v03Var == null) {
            v03Var = this.K0;
        }
        wf6 wf6Var = this.L0;
        if (oz3.d(wf6Var.a, lf6Var)) {
            z3 = false;
        } else {
            wf6Var.a = lf6Var;
            z3 = true;
        }
        wf6Var.b = ieVar;
        if (wf6Var.d != vd5Var) {
            wf6Var.d = vd5Var;
            z3 = true;
        }
        if (wf6Var.e != z2) {
            wf6Var.e = z2;
            z4 = true;
        } else {
            z4 = z3;
        }
        wf6Var.c = v03Var;
        wf6Var.f = this.D0;
        jo1 jo1Var = this.O0;
        jo1Var.i0 = vd5Var;
        jo1Var.k0 = z2;
        jo1Var.l0 = m80Var;
        vd5 vd5Var2 = wf6Var.d;
        vd5 vd5Var3 = vd5.U;
        if (vd5Var2 != vd5Var3) {
            vd5Var3 = vd5.V;
        }
        r1(i70.a, z, nx4Var, vd5Var3, z4);
    }

    @Override // defpackage.ni2
    public final void j1(long j) {
    }
}
