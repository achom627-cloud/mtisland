package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gz extends ku4 implements m64, kj2, qk6, oq5, nu4, ki5, a64, ke3, x33, q43, t43, pf5, w90 {
    public ju4 i0;
    public fz j0;
    public HashSet k0;

    @Override // defpackage.pf5
    public final boolean D() {
        return this.h0;
    }

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        return ((k64) ju4Var).e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, ao4.U, bo4.V, 1), jn1.b(0, i, 0, 0, 13)).b();
    }

    @Override // defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        gh5 gh5Var = ((rq5) ju4Var).e;
        rq5 rq5Var = (rq5) gh5Var.Y;
        List list = dq5Var.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            lq5 lq5Var = (lq5) list.get(i);
            if (ag9.c(lq5Var) || ag9.e(lq5Var)) {
                z = false;
                break;
            }
            i++;
        }
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = true;
                break;
            } else {
                if (((lq5) list.get(i2)).c()) {
                    z2 = false;
                    break;
                }
                i2++;
            }
        }
        if (rq5Var.d) {
            z3 = true;
            break;
        }
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                if (!z2) {
                    z3 = false;
                    break;
                }
                break;
            } else {
                lq5 lq5Var2 = (lq5) list.get(i3);
                if (!ag9.c(lq5Var2) && !ag9.e(lq5Var2)) {
                    i3++;
                }
            }
            z3 = true;
            break;
        }
        qq5 qq5Var = (qq5) gh5Var.W;
        qq5 qq5Var2 = qq5.W;
        eq5 eq5Var2 = eq5.W;
        if (qq5Var != qq5Var2) {
            if (eq5Var == eq5.U && z3) {
                gh5Var.X = dq5Var;
                gh5Var.n(dq5Var, !z || rq5Var.d);
            }
            if (eq5Var == eq5.V && z && dq5Var == ((dq5) gh5Var.X) && rq5Var.d) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((lq5) list.get(i4)).a();
                }
            }
            if (eq5Var == eq5Var2 && !z3 && dq5Var != ((dq5) gh5Var.X)) {
                gh5Var.n(dq5Var, true);
            }
        }
        if (eq5Var == eq5Var2) {
            int size5 = list.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    gh5Var.W = qq5.U;
                    ((rq5) gh5Var.Y).d = false;
                    gh5Var.X = null;
                    break;
                } else if (!ag9.e((lq5) list.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (dq5Var == ((dq5) gh5Var.X) && z) {
                int size6 = list.size();
                for (int i6 = 0; i6 < size6; i6++) {
                    if (((lq5) list.get(i6)).c()) {
                        if (rq5Var.d) {
                            break;
                        }
                        gh5Var.I(dq5Var);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((lq5) list.get(i7)).a();
                }
            }
        }
    }

    @Override // defpackage.ku4
    public final void P0() {
        X0(true);
    }

    @Override // defpackage.ku4
    public final void Q0() {
        Y0();
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        w64Var.a();
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        return ((k64) ju4Var).e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, ao4.U, bo4.U, 1), jn1.b(0, 0, 0, i, 7)).c();
    }

    public final void X0(boolean z) {
        if (!this.h0) {
            vv3.b("initializeModifier called on unattached node");
        }
        ju4 ju4Var = this.i0;
        if ((this.W & 32) != 0 && (ju4Var instanceof ou4)) {
            ou4 ou4Var = (ou4) ju4Var;
            fz fzVar = this.j0;
            ex5 ex5Var = o69.a;
            if (fzVar == null || !fzVar.a(ex5Var)) {
                fz fzVar2 = new fz();
                fzVar2.e = ou4Var;
                this.j0 = fzVar2;
                w77 w77Var = (w77) x99.h(this).z0.f;
                w77Var.getClass();
                if (w77Var.i0) {
                    mu4 modifierLocalManager = ((uc) x99.i(this)).getModifierLocalManager();
                    yx4 yx4Var = modifierLocalManager.b;
                    if (yx4Var == null) {
                        yx4Var = new yx4();
                        modifierLocalManager.b = yx4Var;
                    }
                    yx4Var.a(this);
                    yx4 yx4Var2 = modifierLocalManager.c;
                    if (yx4Var2 == null) {
                        yx4Var2 = new yx4();
                        modifierLocalManager.c = yx4Var2;
                    }
                    yx4Var2.a(ex5Var);
                    modifierLocalManager.a();
                }
            } else {
                fzVar.e = ou4Var;
                mu4 modifierLocalManager2 = ((uc) x99.i(this)).getModifierLocalManager();
                yx4 yx4Var3 = modifierLocalManager2.b;
                if (yx4Var3 == null) {
                    yx4Var3 = new yx4();
                    modifierLocalManager2.b = yx4Var3;
                }
                yx4Var3.a(this);
                yx4 yx4Var4 = modifierLocalManager2.c;
                if (yx4Var4 == null) {
                    yx4Var4 = new yx4();
                    modifierLocalManager2.c = yx4Var4;
                }
                yx4Var4.a(ex5Var);
                modifierLocalManager2.a();
            }
        }
        if ((this.W & 4) != 0 && !z) {
            x99.f(this, 2).n1();
        }
        if ((this.W & 2) != 0) {
            w77 w77Var2 = (w77) x99.h(this).z0.f;
            w77Var2.getClass();
            if (w77Var2.i0) {
                z35 z35Var = this.b0;
                z35Var.getClass();
                ((o64) z35Var).J1(this);
                nf5 nf5Var = z35Var.N0;
                if (nf5Var != null) {
                    ((vg3) nf5Var).c();
                }
            }
            if (!z) {
                x99.f(this, 2).n1();
                x99.h(this).F();
            }
        }
        if (ju4Var instanceof t94) {
            t94 t94Var = (t94) ju4Var;
            u64 u64VarH = x99.h(this);
            switch (t94Var.b) {
                case 0:
                    ((v94) t94Var.c).l = u64VarH;
                    break;
                case 1:
                    ((va4) t94Var.c).h = u64VarH;
                    break;
                default:
                    ((ug5) t94Var.c).x.setValue(u64VarH);
                    break;
            }
        }
        int i = this.W;
        if ((i & 16) != 0 && (ju4Var instanceof rq5)) {
            ((rq5) ju4Var).e.V = this.b0;
        }
        if ((i & 8) != 0) {
            ((uc) x99.i(this)).y();
        }
    }

    public final void Y0() {
        if (!this.h0) {
            vv3.b("unInitializeModifier called on unattached node");
        }
        ju4 ju4Var = this.i0;
        if ((this.W & 32) != 0 && (ju4Var instanceof ou4)) {
            mu4 modifierLocalManager = ((uc) x99.i(this)).getModifierLocalManager();
            yx4 yx4Var = modifierLocalManager.d;
            if (yx4Var == null) {
                yx4Var = new yx4();
                modifierLocalManager.d = yx4Var;
            }
            yx4Var.a(x99.h(this));
            yx4 yx4Var2 = modifierLocalManager.e;
            if (yx4Var2 == null) {
                yx4Var2 = new yx4();
                modifierLocalManager.e = yx4Var2;
            }
            yx4Var2.a(o69.a);
            modifierLocalManager.a();
        }
        if ((this.W & 8) != 0) {
            ((uc) x99.i(this)).y();
        }
    }

    @Override // defpackage.q43
    public final void Z(o43 o43Var) {
        ju4 ju4Var = this.i0;
        vv3.b("applyFocusProperties called on wrong node");
        ju4Var.getClass();
        throw new ClassCastException();
    }

    public final void Z0() {
        if (this.h0) {
            this.k0.clear();
            qf5 snapshotObserver = ((uc) x99.i(this)).getSnapshotObserver();
            snapshotObserver.a.d(this, s48.a, new o8(6, this));
        }
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        if (this.i0 instanceof rq5) {
            n0();
        }
    }

    @Override // defpackage.w90
    public final dc2 b() {
        return x99.h(this).s0;
    }

    @Override // defpackage.x33
    public final void c0(x43 x43Var) {
        ju4 ju4Var = this.i0;
        vv3.b("onFocusEvent called on wrong node");
        ju4Var.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.w90
    public final long d() {
        return m6a.f(x99.f(this, 128).W);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        return ((k64) ju4Var).e(vn4Var, nn4Var, j);
    }

    @Override // defpackage.oq5
    public final boolean e0() {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        ((rq5) ju4Var).e.getClass();
        return true;
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        return ((k64) ju4Var).e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, ao4.V, bo4.U, 1), jn1.b(0, 0, 0, i, 7)).c();
    }

    @Override // defpackage.w90
    public final d64 getLayoutDirection() {
        return x99.h(this).t0;
    }

    @Override // defpackage.nu4
    public final lp8 k() {
        fz fzVar = this.j0;
        return fzVar != null ? fzVar : mr2.e;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        nk6 nk6VarF = ((ok6) ju4Var).f();
        zk6Var.getClass();
        nk6 nk6Var = (nk6) zk6Var;
        hy4 hy4Var = nk6Var.U;
        if (nk6VarF.W) {
            nk6Var.W = true;
        }
        if (nk6VarF.X) {
            nk6Var.X = true;
        }
        hy4 hy4Var2 = nk6VarF.U;
        Object[] objArr = hy4Var2.b;
        Object[] objArr2 = hy4Var2.c;
        long[] jArr = hy4Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        yk6 yk6Var = (yk6) obj;
                        if (!hy4Var.b(yk6Var)) {
                            hy4Var.m(yk6Var, obj2);
                        } else if (obj2 instanceof l1) {
                            Object objG = hy4Var.g(yk6Var);
                            objG.getClass();
                            l1 l1Var = (l1) objG;
                            String str = l1Var.a;
                            if (str == null) {
                                str = ((l1) obj2).a;
                            }
                            j93 j93Var = l1Var.b;
                            if (j93Var == null) {
                                j93Var = ((l1) obj2).b;
                            }
                            hy4Var.m(yk6Var, new l1(str, j93Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.oq5
    public final void n0() {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        gh5 gh5Var = ((rq5) ju4Var).e;
        qq5 qq5Var = (qq5) gh5Var.W;
        rq5 rq5Var = (rq5) gh5Var.Y;
        if (qq5Var == qq5.V) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            rq5Var.d().n(motionEventObtain);
            motionEventObtain.recycle();
            gh5Var.W = qq5.U;
            rq5Var.d = false;
            gh5Var.X = null;
        }
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        return ((k64) ju4Var).e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, ao4.V, bo4.V, 1), jn1.b(0, i, 0, 0, 13)).b();
    }

    public final String toString() {
        return this.i0.toString();
    }

    @Override // defpackage.ki5
    public final Object v0(Object obj) {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        return (nk) ju4Var;
    }

    @Override // defpackage.kj2
    public final void w0() {
        df9.h(this);
    }

    @Override // defpackage.oq5
    public final void y0() {
        ju4 ju4Var = this.i0;
        ju4Var.getClass();
        ((rq5) ju4Var).e.getClass();
    }

    @Override // defpackage.ke3
    public final void z(z35 z35Var) {
        this.i0.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.a64, defpackage.zn4
    public final void c(long j) {
    }

    @Override // defpackage.a64
    public final void s(c64 c64Var) {
    }
}
