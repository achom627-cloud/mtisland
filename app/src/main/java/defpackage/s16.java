package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s16 extends dl1 {
    public final fi a;
    public final uu4 b;
    public final Object c;
    public t04 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public iy4 h;
    public final ty4 i;
    public final ArrayList j;
    public final ArrayList k;
    public final hy4 l;
    public final ds1 m;
    public final hy4 n;
    public final hy4 o;
    public ArrayList p;
    public iy4 q;
    public wl0 r;
    public final tz6 s;
    public boolean t;
    public final tz6 u;
    public final uu4 v;
    public final v04 w;
    public final xq1 x;
    public final wd1 y;
    public static final tz6 z = ws9.a(al5.X);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public s16(xq1 xq1Var) {
        fi fiVar = new fi(new n16(this, 0));
        this.a = fiVar;
        this.b = new uu4(new n16(this, 1));
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new iy4();
        this.i = new ty4(new il1[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new hy4();
        this.m = new ds1(22);
        this.n = new hy4();
        this.o = new hy4();
        this.s = ws9.a(null);
        this.u = ws9.a(p16.W);
        this.v = new uu4(11);
        v04 v04Var = new v04((t04) xq1Var.Q(m7a.d0));
        v04Var.b0(new wv5(8, this));
        this.w = v04Var;
        this.x = xq1Var.F(fiVar).F(v04Var);
        this.y = new wd1(22);
    }

    public static final void G(ArrayList arrayList, s16 s16Var, il1 il1Var) {
        arrayList.clear();
        synchronized (s16Var.c) {
            Iterator it = s16Var.k.iterator();
            if (it.hasNext()) {
                ((ov4) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void w(my4 my4Var) {
        try {
            if (my4Var.w() instanceof ew6) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            my4Var.c();
        } catch (Throwable th) {
            my4Var.c();
            throw th;
        }
    }

    public final boolean A() {
        return this.i.W != 0 || z() || B() || this.l.j();
    }

    public final boolean B() {
        return !this.t && (((mu) ((kf1) this.b.W).X).get() & 134217727) > 0;
    }

    public final boolean C() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.h.h() || this.i.W != 0 || z() || B();
        }
        return z2;
    }

    public final List D() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? kr2.U : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }

    public final void E() {
        ul0 ul0VarY;
        synchronized (this.c) {
            ul0VarY = y();
            if (((p16) this.u.getValue()).compareTo(p16.V) <= 0) {
                throw dv9.b("Recomposer shutdown; frame clock awaiter will never resume", this.e);
            }
        }
        if (ul0VarY != null) {
            ((wl0) ul0VarY).j(mm7.a);
        }
    }

    public final void F(il1 il1Var) {
        synchronized (this.c) {
            ArrayList arrayList = this.k;
            if (arrayList.size() > 0) {
                ((ov4) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    public final List H(List list, iy4 iy4Var) {
        my4 my4VarC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            ((ov4) obj).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            il1 il1Var = (il1) entry.getKey();
            List list2 = (List) entry.getValue();
            if (il1Var.p0.F) {
                al1.a("Check failed");
            }
            wv5 wv5Var = new wv5(9, il1Var);
            qp5 qp5Var = new qp5(5, il1Var, iy4Var);
            dw6 dw6VarJ = iw6.j();
            my4 my4Var = dw6VarJ instanceof my4 ? (my4) dw6VarJ : null;
            if (my4Var == null || (my4VarC = my4Var.C(wv5Var, qp5Var)) == null) {
                ev2.r("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                dw6 dw6VarJ2 = my4VarC.j();
                try {
                    synchronized (this.c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ov4 ov4Var = (ov4) list2.get(i2);
                                hy4 hy4Var = this.l;
                                ov4Var.getClass();
                                Object objA = fw4.a(hy4Var);
                                arrayList.add(new ch5(ov4Var, objA));
                            }
                            int size3 = arrayList.size();
                            for (int i3 = 0; i3 < size3; i3++) {
                                ch5 ch5Var = (ch5) arrayList.get(i3);
                                if (ch5Var.V == null) {
                                    ds1 ds1Var = this.m;
                                    ((ov4) ch5Var.U).getClass();
                                    if (((hy4) ds1Var.V).b(null)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i4 = 0; i4 < size4; i4++) {
                                            ch5 ch5Var2 = (ch5) arrayList.get(i4);
                                            if (ch5Var2.V == null) {
                                                ds1 ds1Var2 = this.m;
                                                ((ov4) ch5Var2.U).getClass();
                                                hy4 hy4Var2 = (hy4) ds1Var2.V;
                                                if (hy4Var2.i()) {
                                                    ((hy4) ds1Var2.W).a();
                                                }
                                            }
                                            arrayList3.add(ch5Var2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((ch5) arrayList.get(i5)).V != null) {
                            int size6 = arrayList.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((ch5) arrayList.get(i6)).V == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        ch5 ch5Var3 = (ch5) arrayList.get(i7);
                                        if (ch5Var3.V == null) {
                                        }
                                    }
                                    synchronized (this.c) {
                                        df1.w(this.k, arrayList4);
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList.get(i8);
                                        if (((ch5) obj2).V != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    il1Var.r(arrayList);
                    dw6.q(dw6VarJ2);
                    w(my4VarC);
                } catch (Throwable th2) {
                    dw6.q(dw6VarJ2);
                    throw th2;
                }
            } catch (Throwable th3) {
                w(my4VarC);
                throw th3;
            }
        }
        return df1.m0(map.keySet());
    }

    public final il1 I(il1 il1Var, iy4 iy4Var) {
        my4 my4VarC;
        if (il1Var.p0.F || il1Var.q0 == 3) {
            return null;
        }
        iy4 iy4Var2 = this.q;
        if (iy4Var2 == null || !iy4Var2.c(il1Var)) {
            wv5 wv5Var = new wv5(9, il1Var);
            int i = 5;
            qp5 qp5Var = new qp5(i, il1Var, iy4Var);
            dw6 dw6VarJ = iw6.j();
            my4 my4Var = dw6VarJ instanceof my4 ? (my4) dw6VarJ : null;
            if (my4Var == null || (my4VarC = my4Var.C(wv5Var, qp5Var)) == null) {
                ev2.r("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    dw6 dw6VarJ2 = my4VarC.j();
                    if (iy4Var != null) {
                        try {
                            if (iy4Var.h()) {
                                ga5 ga5Var = new ga5(i, iy4Var, il1Var);
                                ra3 ra3Var = il1Var.p0;
                                if (ra3Var.F) {
                                    al1.a("Preparing a composition while composing is not supported");
                                }
                                ra3Var.F = true;
                                try {
                                    ga5Var.c();
                                    ra3Var.F = false;
                                } catch (Throwable th) {
                                    ra3Var.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            dw6.q(dw6VarJ2);
                            throw th2;
                        }
                    }
                    boolean zW = il1Var.w();
                    dw6.q(dw6VarJ2);
                    w(my4VarC);
                    if (zW) {
                        return il1Var;
                    }
                } catch (Throwable th3) {
                    w(my4VarC);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final void J(Throwable th, il1 il1Var) throws Throwable {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof jk1)) {
            synchronized (this.c) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                o16 o16Var = (o16) this.s.getValue();
                if (o16Var != null) {
                    throw o16Var.a;
                }
                tz6 tz6Var = this.s;
                o16 o16Var2 = new o16(th);
                tz6Var.getClass();
                tz6Var.l(null, o16Var2);
            }
            throw th;
        }
        synchronized (this.c) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.j.clear();
                this.i.j();
                this.h = new iy4();
                this.k.clear();
                this.l.a();
                this.n.a();
                tz6 tz6Var2 = this.s;
                o16 o16Var3 = new o16(th);
                tz6Var2.getClass();
                tz6Var2.l(null, o16Var3);
                if (il1Var != null) {
                    L(il1Var);
                }
                if (y() != null) {
                    al1.a("expected to go to inactive state due to composition error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean K() {
        boolean zA;
        synchronized (this.c) {
            if (this.h.g()) {
                return A();
            }
            List listD = D();
            tb6 tb6Var = new tb6(this.h);
            this.h = new iy4();
            try {
                int size = listD.size();
                for (int i = 0; i < size; i++) {
                    ((il1) listD.get(i)).x(tb6Var);
                    if (((p16) this.u.getValue()).compareTo(p16.V) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zA = A();
                }
                return zA;
            } catch (Throwable th) {
                synchronized (this.c) {
                    iy4 iy4Var = this.h;
                    iy4Var.getClass();
                    Iterator<E> it = tb6Var.iterator();
                    while (it.hasNext()) {
                        iy4Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void L(il1 il1Var) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(il1Var)) {
            arrayList.add(il1Var);
        }
        if (this.f.remove(il1Var)) {
            this.g = null;
        }
    }

    public final Object M(e67 e67Var) throws Throwable {
        r16 r16Var = new r16(this, null);
        xq1 xq1Var = e67Var.V;
        xq1Var.getClass();
        Object objG = t7a.g(this.a, new gf(this, r16Var, op8.b(xq1Var), null, 14), e67Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objG != hr1Var) {
            objG = mm7Var;
        }
        return objG == hr1Var ? objG : mm7Var;
    }

    @Override // defpackage.dl1
    public final void a(il1 il1Var, n93 n93Var) throws Throwable {
        p16 p16Var;
        boolean zContains;
        my4 my4VarC;
        boolean z2 = il1Var.p0.F;
        synchronized (this.c) {
            p16 p16Var2 = (p16) this.u.getValue();
            p16Var = p16.V;
            zContains = p16Var2.compareTo(p16Var) > 0 ? true ^ D().contains(il1Var) : true;
        }
        try {
            wv5 wv5Var = new wv5(9, il1Var);
            qp5 qp5Var = new qp5(5, il1Var, null);
            dw6 dw6VarJ = iw6.j();
            my4 my4Var = dw6VarJ instanceof my4 ? (my4) dw6VarJ : null;
            if (my4Var == null || (my4VarC = my4Var.C(wv5Var, qp5Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                dw6 dw6VarJ2 = my4VarC.j();
                try {
                    il1Var.j(n93Var);
                    dw6.q(dw6VarJ2);
                    w(my4VarC);
                    synchronized (this.c) {
                        if (((p16) this.u.getValue()).compareTo(p16Var) > 0 && !D().contains(il1Var)) {
                            this.f.add(il1Var);
                            this.g = null;
                        }
                    }
                    if (!z2) {
                        iw6.j().m();
                    }
                    try {
                        F(il1Var);
                        try {
                            il1Var.d();
                            il1Var.f();
                            if (z2) {
                                return;
                            }
                            iw6.j().m();
                        } catch (Throwable th) {
                            J(th, null);
                        }
                    } catch (Throwable th2) {
                        J(th2, il1Var);
                    }
                } catch (Throwable th3) {
                    dw6.q(dw6VarJ2);
                    throw th3;
                }
            } catch (Throwable th4) {
                w(my4VarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.c) {
                }
            }
            J(th5, il1Var);
        }
    }

    @Override // defpackage.dl1
    public final iy4 b(il1 il1Var, xr6 xr6Var, n93 n93Var) {
        uu4 uu4Var = this.v;
        try {
            xr6 xr6Var2 = il1Var.j0;
            il1Var.j0 = xr6Var;
            try {
                a(il1Var, n93Var);
                iy4 iy4Var = (iy4) uu4Var.A();
                if (iy4Var == null) {
                    iy4Var = sb6.a;
                    iy4Var.getClass();
                }
                il1Var.j0 = xr6Var2;
                uu4Var.U(null);
                return iy4Var;
            } catch (Throwable th) {
                il1Var.j0 = xr6Var2;
                throw th;
            }
        } catch (Throwable th2) {
            uu4Var.U(null);
            throw th2;
        }
    }

    @Override // defpackage.dl1
    public final boolean d() {
        return ((Boolean) A.get()).booleanValue();
    }

    @Override // defpackage.dl1
    public final boolean e() {
        return false;
    }

    @Override // defpackage.dl1
    public final boolean f() {
        return false;
    }

    @Override // defpackage.dl1
    public final long g() {
        return 1000L;
    }

    @Override // defpackage.dl1
    public final cl1 h() {
        return null;
    }

    @Override // defpackage.dl1
    public final xq1 j() {
        return this.x;
    }

    @Override // defpackage.dl1
    public final boolean k() {
        return false;
    }

    @Override // defpackage.dl1
    public final void l(il1 il1Var) {
        ul0 ul0VarY;
        synchronized (this.c) {
            if (this.i.k(il1Var)) {
                ul0VarY = null;
            } else {
                this.i.c(il1Var);
                ul0VarY = y();
            }
        }
        if (ul0VarY != null) {
            ((wl0) ul0VarY).j(mm7.a);
        }
    }

    @Override // defpackage.dl1
    public final nv4 m(ov4 ov4Var) {
        nv4 nv4Var;
        synchronized (this.c) {
            nv4Var = (nv4) this.n.k(ov4Var);
        }
        return nv4Var;
    }

    @Override // defpackage.dl1
    public final iy4 n(il1 il1Var, xr6 xr6Var, iy4 iy4Var) {
        uu4 uu4Var = this.v;
        try {
            K();
            il1Var.x(new tb6(iy4Var));
            xr6 xr6Var2 = il1Var.j0;
            il1Var.j0 = xr6Var;
            try {
                il1 il1VarI = I(il1Var, null);
                if (il1VarI != null) {
                    F(il1Var);
                    il1VarI.d();
                    il1VarI.f();
                }
                iy4 iy4Var2 = (iy4) uu4Var.A();
                if (iy4Var2 == null) {
                    iy4Var2 = sb6.a;
                    iy4Var2.getClass();
                }
                il1Var.j0 = xr6Var2;
                uu4Var.U(null);
                return iy4Var2;
            } catch (Throwable th) {
                il1Var.j0 = xr6Var2;
                throw th;
            }
        } catch (Throwable th2) {
            uu4Var.U(null);
            throw th2;
        }
    }

    @Override // defpackage.dl1
    public final void q(m16 m16Var) {
        uu4 uu4Var = this.v;
        iy4 iy4Var = (iy4) uu4Var.A();
        if (iy4Var == null) {
            iy4 iy4Var2 = sb6.a;
            iy4Var = new iy4();
            uu4Var.U(iy4Var);
        }
        iy4Var.a(m16Var);
    }

    @Override // defpackage.dl1
    public final void r(il1 il1Var) {
        synchronized (this.c) {
            try {
                iy4 iy4Var = this.q;
                if (iy4Var == null) {
                    iy4 iy4Var2 = sb6.a;
                    iy4Var = new iy4();
                    this.q = iy4Var;
                }
                iy4Var.a(il1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dl1
    public final xl0 s(nz2 nz2Var) {
        uu4 uu4Var = this.b;
        kf1 kf1Var = (kf1) uu4Var.W;
        p35 p35Var = new p35();
        p35Var.a = nz2Var;
        return kf1Var.u(p35Var, (zy2) uu4Var.X);
    }

    @Override // defpackage.dl1
    public final void v(il1 il1Var) {
        synchronized (this.c) {
            if (this.f.remove(il1Var)) {
                this.g = null;
            }
            this.i.m(il1Var);
            this.j.remove(il1Var);
        }
    }

    public final void x() {
        synchronized (this.c) {
            if (((p16) this.u.getValue()).compareTo(p16.Y) >= 0) {
                tz6 tz6Var = this.u;
                p16 p16Var = p16.V;
                tz6Var.getClass();
                tz6Var.l(null, p16Var);
            }
        }
        this.w.m(null);
    }

    public final ul0 y() {
        tz6 tz6Var = this.u;
        int iCompareTo = ((p16) tz6Var.getValue()).compareTo(p16.V);
        tz6 tz6Var2 = this.s;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        ty4 ty4Var = this.i;
        if (iCompareTo > 0) {
            Object value = tz6Var2.getValue();
            p16 p16Var = p16.Z;
            p16 p16Var2 = p16.W;
            if (value == null) {
                if (this.d == null) {
                    this.h = new iy4();
                    ty4Var.j();
                    if (z() || B()) {
                        p16Var2 = p16.X;
                    }
                } else {
                    p16Var2 = (ty4Var.W != 0 || this.h.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || z() || B() || this.l.j()) ? p16Var : p16.Y;
                }
            }
            tz6Var.getClass();
            tz6Var.l(null, p16Var2);
            if (p16Var2 != p16Var) {
                return null;
            }
            wl0 wl0Var = this.r;
            this.r = null;
            return wl0Var;
        }
        List listD = D();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = kr2.U;
        this.h = new iy4();
        ty4Var.j();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        wl0 wl0Var2 = this.r;
        if (wl0Var2 != null) {
            wl0Var2.a(null);
        }
        this.r = null;
        tz6Var2.k(null);
        return null;
    }

    public final boolean z() {
        return !this.t && (((mu) ((kf1) this.a.W).X).get() & 134217727) > 0;
    }

    @Override // defpackage.dl1
    public final void o(Set set) {
    }
}
