package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ac1 extends w {
    public lq5 E0;
    public wu3 F0;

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
        if (eq5Var != eq5.V) {
            if (eq5Var == eq5.W) {
                if (this.F0 != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        wu3 wu3Var = (wu3) arrayList.get(i);
                        if (wu3Var.i && wu3Var != this.F0) {
                            o1(true);
                            break;
                        }
                    }
                }
                if (oz3.d(this.u0, "recognized")) {
                    this.u0 = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.F0 == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (n5a.b((wu3) arrayList.get(i2))) {
                    wu3 wu3Var2 = (wu3) arrayList.get(0);
                    wu3Var2.i = true;
                    this.F0 = wu3Var2;
                    if (this.p0) {
                        this.u0 = "waiting";
                        g1(wu3Var2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            wu3 wu3Var3 = (wu3) arrayList.get(i3);
            if (wu3Var3.i || !wu3Var3.h || wu3Var3.d) {
                float fD = ((yt7) d39.b(this, ol1.t)).d();
                int size4 = arrayList.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    wu3 wu3Var4 = (wu3) arrayList.get(i4);
                    long j = wu3Var4.c;
                    wu3 wu3Var5 = this.F0;
                    wu3Var5.getClass();
                    boolean z = Math.abs(p95.d(p95.g(j, wu3Var5.c))) > fD;
                    if (wu3Var4.i || z) {
                        o1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((wu3) arrayList.get(0)).i = true;
        if (this.p0) {
            this.u0 = "recognized";
            wu3 wu3Var6 = this.F0;
            wu3Var6.getClass();
            f1(wu3Var6.c, true);
            m1();
        }
        this.F0 = null;
    }

    @Override // defpackage.w, defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        super.O(dq5Var, eq5Var, j);
        if (eq5Var != eq5.V) {
            if (eq5Var == eq5.W) {
                if (this.E0 != null) {
                    List list = dq5Var.a;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        lq5 lq5Var = (lq5) list.get(i);
                        if (lq5Var.c() && lq5Var != this.E0) {
                            o1(false);
                            break;
                        }
                    }
                }
                if (oz3.d(this.u0, "recognized")) {
                    this.u0 = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.E0 == null) {
            if (i87.e(dq5Var, true)) {
                lq5 lq5Var2 = (lq5) dq5Var.a.get(0);
                lq5Var2.a();
                this.E0 = lq5Var2;
                if (this.p0) {
                    this.u0 = "waiting";
                    h1(lq5Var2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = dq5Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!ag9.d((lq5) list2.get(i2))) {
                long jD1 = d1(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    lq5 lq5Var3 = (lq5) list2.get(i3);
                    if (lq5Var3.c() || ag9.g(lq5Var3, j, jD1)) {
                        o1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((lq5) list2.get(0)).a();
        if (this.p0) {
            this.u0 = "recognized";
            lq5 lq5Var4 = this.E0;
            lq5Var4.getClass();
            f1(lq5Var4.c, false);
            m1();
        }
        this.E0 = null;
    }

    @Override // defpackage.w
    public final boolean k1(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.w
    public final void l1(KeyEvent keyEvent) {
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
            this.F0 = null;
        } else {
            this.E0 = null;
        }
        e1(z);
        this.u0 = "idle";
    }
}
