package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class to7 {
    public qp7 e;
    public final qp7 f;
    public HashSet g;
    public qp7 h;
    public gx i;
    public qp7 j;
    public Rect k;
    public oi0 m;
    public oi0 n;
    public jm6 o;
    public jm6 p;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public final Object c = new Object();
    public int d = 2;
    public Matrix l = new Matrix();

    public to7(qp7 qp7Var) {
        new b66(this);
        this.o = jm6.a();
        this.p = jm6.a();
        this.f = qp7Var;
        this.h = qp7Var;
    }

    public void A(Matrix matrix) {
        this.l = new Matrix(matrix);
    }

    public void B(Rect rect) {
        this.k = rect;
    }

    public final void C(oi0 oi0Var) {
        z();
        synchronized (this.b) {
            try {
                oi0 oi0Var2 = this.m;
                if (oi0Var == oi0Var2) {
                    this.a.remove(oi0Var2);
                    this.m = null;
                }
                oi0 oi0Var3 = this.n;
                if (oi0Var == oi0Var3) {
                    this.a.remove(oi0Var3);
                    this.n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.c) {
        }
        this.i = null;
        this.k = null;
        this.h = this.f;
        this.e = null;
        this.j = null;
    }

    public final void D(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.o = (jm6) list.get(0);
        if (list.size() > 1) {
            this.p = (jm6) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (db2 db2Var : ((jm6) it.next()).b()) {
                if (db2Var.j == null) {
                    db2Var.j = getClass();
                }
            }
        }
    }

    public final void E(gx gxVar, gx gxVar2) {
        this.i = y(gxVar, gxVar2);
    }

    public final void a(fm6 fm6Var, gx gxVar) {
        Range range = gx.h;
        if (!range.equals(gxVar.e)) {
            Range range2 = gxVar.e;
            p01 p01Var = fm6Var.b;
            p01Var.getClass();
            ((zx4) p01Var.d).r(q01.f, range2);
            return;
        }
        synchronized (this.b) {
            try {
                oi0 oi0Var = this.m;
                oi0Var.getClass();
                ArrayList arrayListC = oi0Var.m().t().c(AeFpsRangeQuirk.class);
                boolean z = true;
                if (arrayListC.size() > 1) {
                    z = false;
                }
                bj9.b("There should not have more than one AeFpsRangeQuirk.", z);
                if (!arrayListC.isEmpty()) {
                    Range range3 = (Range) ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) arrayListC.get(0))).a.getValue();
                    if (range3 != null) {
                        range = range3;
                    }
                    p01 p01Var2 = fm6Var.b;
                    p01Var2.getClass();
                    ((zx4) p01Var2.d).r(q01.f, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(oi0 oi0Var, oi0 oi0Var2, qp7 qp7Var, qp7 qp7Var2) {
        synchronized (this.b) {
            this.m = oi0Var;
            this.n = oi0Var2;
            this.a.add(oi0Var);
            if (oi0Var2 != null) {
                this.a.add(oi0Var2);
            }
        }
        this.e = qp7Var;
        this.j = qp7Var2;
        this.h = o(oi0Var.m(), this.e, this.j);
        synchronized (this.c) {
        }
        s();
    }

    public final Size c() {
        gx gxVar = this.i;
        if (gxVar != null) {
            return gxVar.a;
        }
        return null;
    }

    public final oi0 d() {
        oi0 oi0Var;
        synchronized (this.b) {
            oi0Var = this.m;
        }
        return oi0Var;
    }

    public final gh0 e() {
        synchronized (this.b) {
            try {
                oi0 oi0Var = this.m;
                if (oi0Var == null) {
                    return gh0.a;
                }
                return oi0Var.o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String f() {
        oi0 oi0VarD = d();
        bj9.e(oi0VarD, "No camera attached to use case: " + this);
        return oi0VarD.m().i();
    }

    public abstract qp7 g(boolean z, tp7 tp7Var);

    public final String h() {
        String str = (String) this.h.c(m87.y, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int i(oi0 oi0Var, boolean z) {
        int iK = oi0Var.m().k(((os3) this.h).z(0));
        return (oi0Var.k() || !z) ? iK : uh7.i(-iK);
    }

    public final oi0 j() {
        oi0 oi0Var;
        synchronized (this.b) {
            oi0Var = this.n;
        }
        return oi0Var;
    }

    public Set k() {
        return Collections.EMPTY_SET;
    }

    public abstract pp7 l(zl1 zl1Var);

    public boolean m() {
        return this instanceof rr3;
    }

    public final boolean n(oi0 oi0Var) {
        int iIntValue = ((Integer) ((os3) this.h).c(os3.q, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return oi0Var.h();
        }
        throw new AssertionError(kq5.n("Unknown mirrorMode: ", iIntValue));
    }

    public final qp7 o(mi0 mi0Var, qp7 qp7Var, qp7 qp7Var2) {
        zx4 zx4VarE;
        if (qp7Var2 != null) {
            zx4VarE = zx4.g(qp7Var2);
            zx4VarE.u(m87.y);
        } else {
            zx4VarE = zx4.e();
        }
        TreeMap treeMap = zx4VarE.U;
        fw fwVar = os3.n;
        qp7 qp7Var3 = this.f;
        if (qp7Var3.a(fwVar) || qp7Var3.a(os3.r)) {
            fw fwVar2 = os3.v;
            if (treeMap.containsKey(fwVar2)) {
                zx4VarE.u(fwVar2);
            }
        }
        fw fwVar3 = os3.v;
        if (qp7Var3.a(fwVar3)) {
            fw fwVar4 = os3.t;
            if (treeMap.containsKey(fwVar4) && ((e56) qp7Var3.h(fwVar3)).b != null) {
                zx4VarE.u(fwVar4);
            }
        }
        Iterator it = qp7Var3.f().iterator();
        while (it.hasNext()) {
            zl1.x(zx4VarE, zx4VarE, qp7Var3, (fw) it.next());
        }
        if (qp7Var != null) {
            for (fw fwVar5 : qp7Var.f()) {
                if (!fwVar5.a.equals(m87.y.a)) {
                    zl1.x(zx4VarE, zx4VarE, qp7Var, fwVar5);
                }
            }
        }
        if (treeMap.containsKey(os3.r)) {
            fw fwVar6 = os3.n;
            if (treeMap.containsKey(fwVar6)) {
                zx4VarE.u(fwVar6);
            }
        }
        fw fwVar7 = os3.v;
        if (treeMap.containsKey(fwVar7)) {
            ((e56) zx4VarE.h(fwVar7)).getClass();
        }
        cba.b("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.g + ", this = " + this);
        HashSet<jh3> hashSet = this.g;
        if (hashSet != null) {
            int i = xl2.a;
            Range range = gx.h;
            lt7 lt7Var = mt7.a;
            ul2 ul2Var = ul2.d;
            for (jh3 jh3Var : hashSet) {
                if (jh3Var instanceof xl2) {
                    ul2Var = null;
                } else if (jh3Var instanceof b73) {
                    range = new Range(0, 0);
                } else if (jh3Var instanceof mt7) {
                    lt7Var = null;
                }
            }
            if ((this instanceof zs5) || bg8.d(this)) {
                zx4VarE.r(ks3.m, ul2Var);
            }
            zx4VarE.r(qp7.I, range);
            int iOrdinal = lt7Var.ordinal();
            if (iOrdinal == 0) {
                zx4VarE.r(qp7.O, 0);
                zx4VarE.r(qp7.P, 0);
            } else if (iOrdinal == 1) {
                zx4VarE.r(qp7.O, 1);
                zx4VarE.r(qp7.P, 1);
            } else if (iOrdinal == 2) {
                zx4VarE.r(qp7.O, 0);
                zx4VarE.r(qp7.P, 2);
            } else if (iOrdinal == 3) {
                zx4VarE.r(qp7.O, 2);
                zx4VarE.r(qp7.P, 0);
            }
        }
        return u(mi0Var, l(zx4VarE));
    }

    public final void p() {
        this.d = 1;
        r();
    }

    public final void q() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((so7) it.next()).e(this);
        }
    }

    public final void r() {
        int iD = uq1.D(this.d);
        HashSet hashSet = this.a;
        if (iD == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((so7) it.next()).n(this);
            }
        } else {
            if (iD != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((so7) it2.next()).p(this);
            }
        }
    }

    public qp7 u(mi0 mi0Var, pp7 pp7Var) {
        return pp7Var.l();
    }

    public gx x(zl1 zl1Var) {
        gx gxVar = this.i;
        if (gxVar == null) {
            b66.o("Attempt to update the implementation options for a use case without attached stream specifications.");
            return null;
        }
        uw uwVarB = gxVar.b();
        uwVarB.g = zl1Var;
        return uwVarB.a();
    }

    public abstract gx y(gx gxVar, gx gxVar2);

    public abstract void z();

    public void s() {
    }

    public void t() {
    }

    public void v() {
    }

    public void w() {
    }
}
