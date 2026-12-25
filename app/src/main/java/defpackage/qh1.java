package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qh1 extends w {
    public x83 E0;
    public boolean F0;
    public final qx4 G0;
    public final qx4 H0;
    public lq5 I0;
    public dz6 J0;
    public dz6 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public boolean O0;
    public wu3 P0;
    public dz6 Q0;
    public dz6 R0;
    public boolean S0;
    public boolean T0;
    public long U0;
    public boolean V0;

    public qh1(x83 x83Var, x83 x83Var2, nx4 nx4Var, ru3 ru3Var, boolean z) {
        super(nx4Var, ru3Var, z, true, null, null, x83Var);
        this.E0 = x83Var2;
        this.F0 = true;
        int i = kg4.a;
        this.G0 = new qx4(6);
        this.H0 = new qx4(6);
        this.N0 = -1L;
        this.U0 = -1L;
    }

    @Override // defpackage.ev3
    public final void F() {
        o1(true);
    }

    @Override // defpackage.ev3
    public final void L(cf cfVar, eq5 eq5Var) {
        ArrayList arrayList = (ArrayList) cfVar.W;
        i1();
        if (this.p0 && this.t0 == null) {
            tc3 tc3Var = new tc3(this);
            X0(tc3Var);
            this.t0 = tc3Var;
        }
        int i = 0;
        if (eq5Var != eq5.V) {
            if (eq5Var != eq5.W || this.P0 == null || this.T0) {
                return;
            }
            int size = arrayList.size();
            while (i < size) {
                wu3 wu3Var = (wu3) arrayList.get(i);
                if (wu3Var.i && wu3Var != this.P0) {
                    o1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.P0 == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (n5a.b((wu3) arrayList.get(i2))) {
                    wu3 wu3Var2 = (wu3) arrayList.get(0);
                    wu3Var2.i = true;
                    this.P0 = wu3Var2;
                    if (this.p0) {
                        dz6 dz6Var = this.R0;
                        if (dz6Var != null && dz6Var.h()) {
                            ((yt7) d39.b(this, ol1.t)).getClass();
                            if (wu3Var2.b - this.U0 < 40) {
                                this.V0 = true;
                                return;
                            }
                            this.S0 = true;
                            dz6 dz6Var2 = this.R0;
                            if (dz6Var2 != null) {
                                dz6Var2.m(null);
                            }
                            this.R0 = null;
                        }
                        this.T0 = false;
                        g1(wu3Var2);
                        if (this.E0 != null) {
                            this.Q0 = t7a.e(L0(), null, null, new ph1(this, null, 1), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.T0) {
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                wu3 wu3Var3 = (wu3) arrayList.get(i3);
                if (!wu3Var3.h || wu3Var3.d) {
                    int size4 = arrayList.size();
                    while (i < size4) {
                        ((wu3) arrayList.get(i)).i = true;
                        i++;
                    }
                    return;
                }
            }
            wu3 wu3Var4 = (wu3) arrayList.get(0);
            wu3Var4.i = true;
            long j = wu3Var4.b;
            wu3 wu3Var5 = this.P0;
            wu3Var5.getClass();
            p1(j, wu3Var5);
            return;
        }
        int size5 = arrayList.size();
        for (int i4 = 0; i4 < size5; i4++) {
            wu3 wu3Var6 = (wu3) arrayList.get(i4);
            if (wu3Var6.i || !wu3Var6.h || wu3Var6.d) {
                float fD = ((yt7) d39.b(this, ol1.t)).d();
                int size6 = arrayList.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    wu3 wu3Var7 = (wu3) arrayList.get(i5);
                    long j2 = wu3Var7.c;
                    wu3 wu3Var8 = this.P0;
                    wu3Var8.getClass();
                    boolean z = Math.abs(p95.d(p95.g(j2, wu3Var8.c))) > fD;
                    if (wu3Var7.i || z) {
                        o1(true);
                        return;
                    }
                }
                return;
            }
        }
        wu3 wu3Var9 = (wu3) arrayList.get(0);
        wu3Var9.i = true;
        long j3 = wu3Var9.b;
        wu3 wu3Var10 = this.P0;
        wu3Var10.getClass();
        p1(j3, wu3Var10);
    }

    @Override // defpackage.w, defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        super.O(dq5Var, eq5Var, j);
        if (eq5Var != eq5.V) {
            if (eq5Var != eq5.W || this.I0 == null || this.M0) {
                return;
            }
            List list = dq5Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                lq5 lq5Var = (lq5) list.get(i);
                if (lq5Var.c() && lq5Var != this.I0) {
                    o1(false);
                    return;
                }
            }
            return;
        }
        if (this.I0 == null) {
            if (i87.e(dq5Var, true)) {
                lq5 lq5Var2 = (lq5) dq5Var.a.get(0);
                lq5Var2.a();
                this.I0 = lq5Var2;
                if (this.p0) {
                    dz6 dz6Var = this.K0;
                    if (dz6Var != null && dz6Var.h()) {
                        ((yt7) d39.b(this, ol1.t)).getClass();
                        if (lq5Var2.b - this.N0 < 40) {
                            this.O0 = true;
                            return;
                        }
                        this.L0 = true;
                        dz6 dz6Var2 = this.K0;
                        if (dz6Var2 != null) {
                            dz6Var2.m(null);
                        }
                        this.K0 = null;
                    }
                    this.M0 = false;
                    h1(lq5Var2);
                    if (this.E0 != null) {
                        this.J0 = t7a.e(L0(), null, null, new ph1(this, null, 0), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean z = dq5Var.c == 2;
        List list2 = dq5Var.a;
        if (z && !this.M0 && this.p0 && this.E0 != null) {
            dz6 dz6Var3 = this.J0;
            if (dz6Var3 != null) {
                dz6Var3.m(null);
            }
            this.J0 = null;
            x83 x83Var = this.E0;
            if (x83Var != null) {
                x83Var.c();
            }
            if (this.F0) {
                ((yl5) ((ni3) d39.b(this, ol1.l))).a(0);
            }
            this.M0 = true;
        }
        if (this.M0) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!ag9.e((lq5) list2.get(i2))) {
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ((lq5) list2.get(i3)).a();
                    }
                    return;
                }
            }
            lq5 lq5Var3 = (lq5) list2.get(0);
            lq5Var3.a();
            long j2 = lq5Var3.b;
            lq5 lq5Var4 = this.I0;
            lq5Var4.getClass();
            q1(j2, lq5Var4);
            return;
        }
        int size4 = list2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!ag9.d((lq5) list2.get(i4))) {
                long jD1 = d1(j);
                int size5 = list2.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    lq5 lq5Var5 = (lq5) list2.get(i5);
                    if (lq5Var5.c() || ag9.g(lq5Var5, j, jD1)) {
                        o1(false);
                        return;
                    }
                }
                return;
            }
        }
        lq5 lq5Var6 = (lq5) list2.get(0);
        lq5Var6.a();
        long j3 = lq5Var6.b;
        lq5 lq5Var7 = this.I0;
        lq5Var7.getClass();
        q1(j3, lq5Var7);
    }

    @Override // defpackage.ku4
    public final void R0() {
        r1();
    }

    @Override // defpackage.w
    public final void a1(zk6 zk6Var) {
        if (this.E0 != null) {
            o8 o8Var = new o8(21, this);
            o34[] o34VarArr = xk6.a;
            zk6Var.b(mk6.c, new l1(null, o8Var));
        }
    }

    @Override // defpackage.w
    public final void j1() {
        r1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // defpackage.w
    public final boolean k1(KeyEvent keyEvent) {
        boolean z;
        long jC = e7a.c(keyEvent);
        if (this.E0 != null) {
            qx4 qx4Var = this.G0;
            if (qx4Var.d(jC) == null) {
                qx4Var.g(jC, t7a.e(L0(), null, null, new ph1(this, null, 2), 3));
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // defpackage.w
    public final void l1(KeyEvent keyEvent) {
        long jC = e7a.c(keyEvent);
        qx4 qx4Var = this.G0;
        boolean z = false;
        if (qx4Var.d(jC) != null) {
            t04 t04Var = (t04) qx4Var.d(jC);
            if (t04Var != null) {
                if (t04Var.h()) {
                    t04Var.m(null);
                } else {
                    z = true;
                }
            }
            qx4Var.f(jC);
        }
        if (z) {
            return;
        }
        m1();
    }

    @Override // defpackage.oq5
    public final void n0() {
        ol3 ol3Var;
        nx4 nx4Var = this.k0;
        if (nx4Var != null && (ol3Var = this.x0) != null) {
            nx4Var.b(new pl3(ol3Var));
        }
        this.x0 = null;
        o1(false);
    }

    public final void o1(boolean z) {
        if (z) {
            this.P0 = null;
            dz6 dz6Var = this.Q0;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.Q0 = null;
            dz6 dz6Var2 = this.R0;
            if (dz6Var2 != null) {
                dz6Var2.m(null);
            }
            this.R0 = null;
            this.S0 = false;
            this.T0 = false;
            this.U0 = -1L;
            this.V0 = false;
        } else {
            this.I0 = null;
            dz6 dz6Var3 = this.J0;
            if (dz6Var3 != null) {
                dz6Var3.m(null);
            }
            this.J0 = null;
            dz6 dz6Var4 = this.K0;
            if (dz6Var4 != null) {
                dz6Var4.m(null);
            }
            this.K0 = null;
            this.L0 = false;
            this.M0 = false;
            this.N0 = -1L;
            this.O0 = false;
        }
        e1(z);
    }

    public final void p1(long j, wu3 wu3Var) {
        if (this.p0 && !this.V0) {
            f1(wu3Var.c, true);
            this.U0 = j;
            if (!this.T0 && !this.S0) {
                m1();
            }
        }
        this.P0 = null;
        this.V0 = false;
        this.S0 = false;
        dz6 dz6Var = this.Q0;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.Q0 = null;
        this.T0 = false;
    }

    public final void q1(long j, lq5 lq5Var) {
        if (this.p0 && !this.O0) {
            f1(lq5Var.c, false);
            this.N0 = j;
            if (!this.M0 && !this.L0) {
                m1();
            }
        }
        this.I0 = null;
        this.O0 = false;
        this.L0 = false;
        dz6 dz6Var = this.J0;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.J0 = null;
        this.M0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[LOOP:2: B:24:0x0071->B:35:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:36:0x00a2 BREAK  A[LOOP:2: B:24:0x0071->B:35:0x009f], SYNTHETIC] */
    public final void r1() {
        char c;
        long j;
        long j2;
        qx4 qx4Var = this.G0;
        Object[] objArr = qx4Var.c;
        long[] jArr = qx4Var.a;
        int length = jArr.length - 2;
        char c2 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            ((t04) objArr[(i << 3) + i3]).m(null);
                        }
                        j3 >>= 8;
                        i3++;
                        c2 = c2;
                    }
                    c = c2;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c2;
                }
                if (i == length) {
                    break;
                }
                i++;
                c2 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        qx4Var.a();
        qx4 qx4Var2 = this.H0;
        Object[] objArr2 = qx4Var2.c;
        long[] jArr2 = qx4Var2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length2) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((oh1) objArr2[(i4 << 3) + i6]).getClass();
                            throw null;
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        qx4Var2.a();
    }
}
