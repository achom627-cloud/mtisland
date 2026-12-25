package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl0 implements fg0 {
    public final t4 U;
    public final t4 V;
    public final tp7 W;
    public final ji0 X;
    public final lh0 a0;
    public final ah0 d0;
    public to7 h0;
    public y17 i0;
    public final fw3 j0;
    public final fw3 k0;
    public final e26 m0;
    public final ArrayList Y = new ArrayList();
    public final ArrayList Z = new ArrayList();
    public List b0 = Collections.EMPTY_LIST;
    public Range c0 = gx.h;
    public final Object e0 = new Object();
    public boolean f0 = true;
    public zl1 g0 = null;
    public final e26 l0 = new e26(9);

    public gl0(oi0 oi0Var, oi0 oi0Var2, s4 s4Var, s4 s4Var2, fw3 fw3Var, fw3 fw3Var2, lh0 lh0Var, e26 e26Var, tp7 tp7Var) {
        this.d0 = s4Var.W;
        this.U = new t4(oi0Var, s4Var);
        if (oi0Var2 == null || s4Var2 == null) {
            this.V = null;
        } else {
            this.V = new t4(oi0Var2, s4Var2);
        }
        this.j0 = fw3Var;
        this.k0 = fw3Var2;
        this.a0 = lh0Var;
        this.W = tp7Var;
        this.X = z9a.c(s4Var, s4Var2);
        this.m0 = e26Var;
    }

    public static void D(HashMap map) {
        HashSet hashSet;
        for (Map.Entry entry : map.entrySet()) {
            to7 to7Var = (to7) entry.getKey();
            Set set = (Set) entry.getValue();
            if (set != null) {
                to7Var.getClass();
                hashSet = new HashSet(set);
            } else {
                hashSet = null;
            }
            to7Var.g = hashSet;
        }
    }

    public static ArrayList E(List list, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((to7) obj).getClass();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw uq1.h(it);
            }
        }
        return arrayList2;
    }

    public static HashMap p(LinkedHashSet linkedHashSet, i86 i86Var) {
        HashMap map = new HashMap();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            to7 to7Var = (to7) it.next();
            map.put(to7Var, to7Var.g);
            HashSet hashSet = null;
            LinkedHashSet linkedHashSet2 = i86Var != null ? (LinkedHashSet) i86Var.V : null;
            if (linkedHashSet2 != null) {
                hashSet = new HashSet(linkedHashSet2);
            }
            to7Var.g = hashSet;
        }
        return map;
    }

    public static Matrix u(Rect rect, Size size) {
        bj9.b("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static es3 v() {
        e11 e11Var = new e11(1);
        fw fwVar = m87.y;
        zx4 zx4Var = e11Var.V;
        zx4Var.r(fwVar, "ImageCapture-Extra");
        Integer num = (Integer) zx4Var.c(fs3.X, null);
        if (num != null) {
            zx4Var.r(ks3.k, num);
        } else {
            bs3 bs3Var = es3.z;
            fw fwVar2 = fs3.Y;
            if (Objects.equals(zx4Var.c(fwVar2, null), 2)) {
                zx4Var.r(ks3.k, 32);
            } else if (Objects.equals(zx4Var.c(fwVar2, null), 3)) {
                zx4Var.r(ks3.k, 32);
                zx4Var.r(ks3.l, 256);
            } else if (Objects.equals(zx4Var.c(fwVar2, null), 1)) {
                zx4Var.r(ks3.k, 4101);
                zx4Var.r(ks3.m, ul2.c);
            } else {
                zx4Var.r(ks3.k, 256);
            }
        }
        fs3 fs3Var = new fs3(td5.d(zx4Var));
        os3.y(fs3Var);
        es3 es3Var = new es3(fs3Var);
        Size size = (Size) zx4Var.c(os3.r, null);
        if (size != null) {
            new Rational(size.getWidth(), size.getHeight());
        }
        bj9.e((Executor) zx4Var.c(i04.x, faa.f()), "The IO executor can't be null");
        fw fwVar3 = fs3.W;
        if (zx4Var.U.containsKey(fwVar3)) {
            Integer num2 = (Integer) zx4Var.h(fwVar3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                e83.y(num2, "The flash mode is not allowed to set: ");
                return null;
            }
            if (num2.intValue() == 3 && zx4Var.c(fs3.c0, null) == null) {
                ev2.o("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                return null;
            }
        }
        return es3Var;
    }

    public static HashMap y(ArrayList arrayList, tp7 tp7Var, tp7 tp7Var2, Range range) {
        qp7 qp7VarG;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            to7 to7Var = (to7) obj;
            if (to7Var instanceof y17) {
                y17 y17Var = (y17) to7Var;
                kt5 kt5Var = new kt5(td5.d(new e11(2).V));
                os3.y(kt5Var);
                zs5 zs5Var = new zs5(kt5Var);
                zs5Var.r = zs5.y;
                qp7 qp7VarG2 = zs5Var.g(false, tp7Var);
                if (qp7VarG2 == null) {
                    qp7VarG = null;
                } else {
                    zx4 zx4VarG = zx4.g(qp7VarG2);
                    zx4VarG.u(m87.z);
                    qp7VarG = ((e11) y17Var.l(zx4VarG)).l();
                }
            } else {
                qp7VarG = to7Var.g(false, tp7Var);
            }
            qp7 qp7VarG3 = to7Var.g(true, tp7Var2);
            zx4 zx4VarG2 = qp7VarG3 != null ? zx4.g(qp7VarG3) : zx4.e();
            zx4VarG2.r(qp7.H, 0);
            if (!gx.h.equals(range)) {
                zx4VarG2.q(qp7.I, yl1.V, range);
                zx4VarG2.r(qp7.J, Boolean.TRUE);
            }
            qp7 qp7VarL = to7Var.l(zx4VarG2).l();
            cl0 cl0Var = new cl0();
            cl0Var.a = qp7VarG;
            cl0Var.b = qp7VarL;
            map.put(to7Var, cl0Var);
        }
        return map;
    }

    public final List A() {
        ArrayList arrayList;
        synchronized (this.e0) {
            arrayList = new ArrayList(this.Y);
        }
        return arrayList;
    }

    public final void B() {
        synchronized (this.e0) {
            this.d0.o();
        }
    }

    public final void C(ArrayList arrayList) {
        synchronized (this.e0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((to7) obj).g = null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.Y);
            linkedHashSet.removeAll(arrayList);
            n(t(linkedHashSet, this.V != null));
        }
    }

    @Override // defpackage.fg0
    public final mi0 b() {
        throw null;
    }

    public final void e(Collection collection, i86 i86Var) {
        cba.b("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + i86Var);
        synchronized (this.e0) {
            try {
                t4 t4Var = this.U;
                ah0 ah0Var = this.d0;
                t4Var.s(ah0Var);
                t4 t4Var2 = this.V;
                if (t4Var2 != null) {
                    t4Var2.s(ah0Var);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.Y);
                linkedHashSet.addAll(collection);
                HashMap mapP = p(linkedHashSet, i86Var);
                try {
                    n(t(linkedHashSet, this.V != null));
                } catch (IllegalArgumentException e) {
                    D(mapP);
                    throw new al0(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(bd0 bd0Var) {
        int i;
        Map map = bd0Var.i.a;
        ArrayList arrayList = bd0Var.b;
        synchronized (this.e0) {
            try {
                int size = arrayList.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    to7 to7Var = (to7) obj;
                    Rect rectW = this.U.V.U.w();
                    gx gxVar = (gx) map.get(to7Var);
                    gxVar.getClass();
                    to7Var.A(u(rectW, gxVar.a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List list = this.b0;
        ArrayList arrayList2 = bd0Var.b;
        LinkedHashSet linkedHashSet = bd0Var.a;
        ArrayList arrayListE = E(list, arrayList2);
        ArrayList arrayList3 = new ArrayList(linkedHashSet);
        arrayList3.removeAll(arrayList2);
        ArrayList arrayListE2 = E(arrayListE, arrayList3);
        if (!arrayListE2.isEmpty()) {
            cba.g("CameraUseCaseAdapter", "Unused effects: " + arrayListE2);
        }
        ArrayList arrayList4 = bd0Var.e;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            ((to7) obj2).C(this.U);
        }
        this.U.i(bd0Var.e);
        if (this.V != null) {
            ArrayList arrayList5 = bd0Var.e;
            int size3 = arrayList5.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                t4 t4Var = this.V;
                Objects.requireNonNull(t4Var);
                ((to7) obj3).C(t4Var);
            }
            t4 t4Var2 = this.V;
            Objects.requireNonNull(t4Var2);
            t4Var2.i(bd0Var.e);
        }
        if (bd0Var.e.isEmpty()) {
            ArrayList arrayList6 = bd0Var.d;
            int size4 = arrayList6.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj4 = arrayList6.get(i5);
                i5++;
                to7 to7Var2 = (to7) obj4;
                Map map2 = bd0Var.i.a;
                if (map2.containsKey(to7Var2)) {
                    gx gxVar2 = (gx) map2.get(to7Var2);
                    Objects.requireNonNull(gxVar2);
                    zl1 zl1Var = gxVar2.f;
                    if (zl1Var != null) {
                        jm6 jm6Var = to7Var2.o;
                        td5 td5Var = jm6Var.g.b;
                        Objects.requireNonNull(zl1Var);
                        if (zl1Var.f().size() == jm6Var.g.b.f().size()) {
                            Iterator it = zl1Var.f().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    fw fwVar = (fw) it.next();
                                    if (!td5Var.U.containsKey(fwVar) || !Objects.equals(td5Var.h(fwVar), zl1Var.h(fwVar))) {
                                    }
                                }
                            }
                        }
                        to7Var2.i = to7Var2.x(zl1Var);
                        if (this.f0) {
                            this.U.r(to7Var2);
                            t4 t4Var3 = this.V;
                            if (t4Var3 != null) {
                                t4Var3.r(to7Var2);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList7 = bd0Var.c;
        int size5 = arrayList7.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj5 = arrayList7.get(i6);
            i6++;
            to7 to7Var3 = (to7) obj5;
            cl0 cl0Var = (cl0) bd0Var.h.get(to7Var3);
            Objects.requireNonNull(cl0Var);
            t4 t4Var4 = this.V;
            t4 t4Var5 = this.U;
            qp7 qp7Var = cl0Var.a;
            if (t4Var4 != null) {
                to7Var3.b(t4Var5, t4Var4, qp7Var, cl0Var.b);
                gx gxVar3 = (gx) bd0Var.i.a.get(to7Var3);
                gxVar3.getClass();
                a27 a27Var = bd0Var.j;
                a27Var.getClass();
                to7Var3.E(gxVar3, (gx) a27Var.a.get(to7Var3));
            } else {
                to7Var3.b(t4Var5, null, qp7Var, cl0Var.b);
                gx gxVar4 = (gx) bd0Var.i.a.get(to7Var3);
                gxVar4.getClass();
                to7Var3.E(gxVar4, null);
            }
        }
        if (this.f0) {
            this.U.g(bd0Var.c);
            t4 t4Var6 = this.V;
            if (t4Var6 != null) {
                t4Var6.g(bd0Var.c);
            }
        }
        ArrayList arrayList8 = bd0Var.c;
        int size6 = arrayList8.size();
        while (i < size6) {
            Object obj6 = arrayList8.get(i);
            i++;
            ((to7) obj6).r();
        }
        this.Y.clear();
        this.Y.addAll(bd0Var.a);
        this.Z.clear();
        this.Z.addAll(bd0Var.b);
        this.h0 = bd0Var.g;
        this.i0 = bd0Var.f;
    }

    public final void r() {
        synchronized (this.e0) {
            try {
                if (!this.f0) {
                    if (!this.Z.isEmpty()) {
                        this.U.s(this.d0);
                        t4 t4Var = this.V;
                        if (t4Var != null) {
                            t4Var.s(this.d0);
                        }
                    }
                    this.U.g(this.Z);
                    t4 t4Var2 = this.V;
                    if (t4Var2 != null) {
                        t4Var2.g(this.Z);
                    }
                    synchronized (this.e0) {
                        try {
                            zl1 zl1Var = this.g0;
                            if (zl1Var != null) {
                                this.U.W.d(zl1Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ArrayList arrayList = this.Z;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((to7) obj).r();
                    }
                    this.f0 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:184:0x02da  */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015d, code lost:
    
        if (r3 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0163, code lost:
    
        return t(r25, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.bd0 t(java.util.LinkedHashSet r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl0.t(java.util.LinkedHashSet, boolean):bd0");
    }

    public final void w() {
        synchronized (this.e0) {
            try {
                if (this.f0) {
                    this.U.i(new ArrayList(this.Z));
                    t4 t4Var = this.V;
                    if (t4Var != null) {
                        t4Var.i(new ArrayList(this.Z));
                    }
                    synchronized (this.e0) {
                        r4 r4Var = this.U.W;
                        this.g0 = r4Var.b.c();
                        r4Var.e();
                    }
                    this.f0 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int x() {
        int i;
        synchronized (this.e0) {
            try {
                lh0 lh0Var = this.a0;
                synchronized (lh0Var.b) {
                    i = lh0Var.e;
                }
                return i == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet z(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.e0) {
            Iterator it = this.b0.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            i = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            to7 to7Var = (to7) it2.next();
            bj9.b("Only support one level of sharing for now.", !(to7Var instanceof y17));
            Iterator it3 = to7Var.k().iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Integer) it3.next()).intValue();
                if ((i & iIntValue) == iIntValue) {
                    hashSet.add(to7Var);
                    break;
                }
            }
        }
        return hashSet;
    }
}
