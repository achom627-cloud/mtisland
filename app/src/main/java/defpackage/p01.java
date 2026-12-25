package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p01 {
    public final /* synthetic */ int a;
    public Object b;
    public int c;
    public Object d;
    public Object e;
    public Object f;

    public p01(Class cls, Class[] clsArr) {
        this.a = 1;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.d = new HashSet();
        this.c = 0;
        this.f = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            ti9.c(cls2, "Null interface");
        }
        Collections.addAll((HashSet) this.b, clsArr);
    }

    public void a() {
        List<nf0> listM0;
        synchronized (((ArrayList) this.e)) {
            listM0 = df1.m0((ArrayList) this.e);
            ((ArrayList) this.e).clear();
        }
        for (nf0 nf0Var : listM0) {
            Trace.beginSection("InvokeInternalListeners");
            int size = nf0Var.d.size();
            for (int i = 0; i < size; i++) {
                z46 z46Var = (z46) nf0Var.d.get(i);
                int size2 = nf0Var.e.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((k46) nf0Var.e.get(i2)).R(z46Var.g());
                }
            }
            Trace.endSection();
            Trace.beginSection("InvokeRequestListeners");
            int size3 = nf0Var.d.size();
            for (int i3 = 0; i3 < size3; i3++) {
                z46 z46Var2 = (z46) nf0Var.d.get(i3);
                int size4 = z46Var2.g().d.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((k46) z46Var2.g().d.get(i4)).R(z46Var2.g());
                }
            }
            Trace.endSection();
        }
        pf0 pf0Var = (pf0) this.b;
        synchronized (pf0Var.j) {
            Log.d("CXCP", pf0Var + "#abortCaptures");
            pf0Var.a.e0();
        }
    }

    public void b(hc2 hc2Var) {
        if (((HashSet) this.b).contains(hc2Var.a)) {
            ev2.o("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            ((HashSet) this.d).add(hc2Var);
        }
    }

    public void c(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            d((qg0) it.next());
        }
    }

    public void d(qg0 qg0Var) {
        ArrayList arrayList = (ArrayList) this.e;
        if (arrayList.contains(qg0Var)) {
            return;
        }
        arrayList.add(qg0Var);
    }

    public void e(zl1 zl1Var) {
        for (fw fwVar : zl1Var.f()) {
            ((zx4) this.d).c(fwVar, null);
            ((zx4) this.d).q(fwVar, zl1Var.b(fwVar), zl1Var.h(fwVar));
        }
    }

    public q01 f() {
        ArrayList arrayList = new ArrayList((HashSet) this.b);
        td5 td5VarD = td5.d((zx4) this.d);
        int i = this.c;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.e);
        ry4 ry4Var = (ry4) this.f;
        u77 u77Var = u77.b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : ry4Var.a.keySet()) {
            arrayMap.put(str, ry4Var.a.get(str));
        }
        return new q01(arrayList, td5VarD, i, arrayList2, new u77(arrayMap));
    }

    public ki1 g() {
        if (((zi1) this.e) != null) {
            return new ki1(new HashSet((HashSet) this.b), new HashSet((HashSet) this.d), this.c, (zi1) this.e, (HashSet) this.f);
        }
        ev2.r("Missing required property: factory.");
        return null;
    }

    public j05 h(int i) {
        return j(i, (m05) this.b, null, false);
    }

    public j05 i(String str, boolean z) {
        Object next;
        m05 m05Var;
        j05 j05Var;
        str.getClass();
        hy6 hy6Var = (hy6) this.d;
        hy6Var.getClass();
        Iterator it = ((hn1) nl6.b(new i0(3, hy6Var))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            j05Var = (j05) next;
            if (y27.n((String) j05Var.V.e, str, false)) {
                break;
            }
        } while (j05Var.V.e(str) == null);
        j05 j05Var2 = (j05) next;
        if (j05Var2 != null) {
            return j05Var2;
        }
        if (!z || (m05Var = ((m05) this.b).W) == null) {
            return null;
        }
        p01 p01Var = m05Var.Z;
        p01Var.getClass();
        if (r27.G(str)) {
            return null;
        }
        return p01Var.i(str, true);
    }

    public j05 j(int i, j05 j05Var, j05 j05Var2, boolean z) {
        m05 m05Var = (m05) this.b;
        hy6 hy6Var = (hy6) this.d;
        j05 j05VarJ = (j05) hy6Var.b(i);
        if (j05Var2 != null) {
            if (oz3.d(j05VarJ, j05Var2) && oz3.d(j05VarJ.W, j05Var2.W)) {
                return j05VarJ;
            }
            j05VarJ = null;
        } else if (j05VarJ != null) {
            return j05VarJ;
        }
        if (z) {
            Iterator it = ((hn1) nl6.b(new i0(3, hy6Var))).iterator();
            do {
                if (!it.hasNext()) {
                    j05VarJ = null;
                    break;
                }
                j05 j05Var3 = (j05) it.next();
                j05VarJ = (!(j05Var3 instanceof m05) || j05Var3.equals(j05Var)) ? null : ((m05) j05Var3).Z.j(i, m05Var, j05Var2, true);
            } while (j05VarJ == null);
        }
        if (j05VarJ != null) {
            return j05VarJ;
        }
        m05 m05Var2 = m05Var.W;
        if (m05Var2 == null || m05Var2.equals(j05Var)) {
            return null;
        }
        m05 m05Var3 = m05Var.W;
        m05Var3.getClass();
        return m05Var3.Z.j(i, m05Var, j05Var2, z);
    }

    public i05 k(i05 i05Var, uu4 uu4Var, boolean z, j05 j05Var) {
        i05 i05VarH;
        m05 m05Var = (m05) this.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = m05Var.iterator();
        while (true) {
            o05 o05Var = (o05) it;
            i05VarH = null;
            if (!o05Var.hasNext()) {
                break;
            }
            j05 j05Var2 = (j05) o05Var.next();
            i05VarH = oz3.d(j05Var2, j05Var) ? null : j05Var2.e(uu4Var);
            if (i05VarH != null) {
                arrayList.add(i05VarH);
            }
        }
        i05 i05Var2 = (i05) df1.R(arrayList);
        m05 m05Var2 = m05Var.W;
        if (m05Var2 != null && z && !m05Var2.equals(j05Var)) {
            i05VarH = m05Var2.h(uu4Var, m05Var);
        }
        return (i05) df1.R(bt.w(new i05[]{i05Var, i05Var2, i05VarH}));
    }

    public mm7 l() {
        Log.d("CXCP", "Closing " + this);
        boolean zA = ((ju) this.d).a();
        mm7 mm7Var = mm7.a;
        if (zA) {
            ((pf0) this.b).c();
        }
        return mm7Var;
    }

    public void m() {
        pf0 pf0Var = (pf0) this.b;
        synchronized (pf0Var.j) {
            Log.d("CXCP", pf0Var + "#stopRepeating");
            pf0Var.a.C();
        }
    }

    public boolean n(boolean z, List list, Map map, Map map2, Map map3, List list2) throws Throwable {
        Throwable th;
        boolean z2;
        boolean z3;
        map.getClass();
        map2.getClass();
        map3.getClass();
        list2.getClass();
        if (((ju) this.d).b()) {
            Log.w("CXCP", "Failed to submit " + list + ": " + this + " is closed.");
            return false;
        }
        try {
            Trace.beginSection("CXCP#buildCaptureSequence");
            nf0 nf0VarB = ((pf0) this.b).b(z, list, map, map2, map3, (o83) this.f, list2);
            Trace.endSection();
            if (nf0VarB == null) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((m46) it.next()).getClass();
                    }
                }
                Log.w("CXCP", "Failed to submit " + list + ": " + this + " failed to build CaptureSequence.");
                return false;
            }
            if (((ju) this.d).b()) {
                Log.w("CXCP", "Failed to submit " + list + ": " + this + " is closed.");
                return false;
            }
            if (!nf0VarB.b) {
                synchronized (((ArrayList) this.e)) {
                    ((ArrayList) this.e).add(nf0VarB);
                }
            }
            try {
                Log.d("CXCP", this + " submitting " + nf0VarB);
                Trace.beginSection("InvokeInternalListeners");
                int size = nf0VarB.d.size();
                for (int i = 0; i < size; i++) {
                    z46 z46Var = (z46) nf0VarB.d.get(i);
                    int size2 = nf0VarB.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((k46) nf0VarB.e.get(i2)).v(z46Var);
                    }
                }
                Trace.endSection();
                Trace.beginSection("InvokeRequestListeners");
                int size3 = nf0VarB.d.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    z46 z46Var2 = (z46) nf0VarB.d.get(i3);
                    int size4 = z46Var2.g().d.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        ((k46) z46Var2.g().d.get(i4)).v(z46Var2);
                    }
                }
                Trace.endSection();
                synchronized (nf0VarB) {
                    if (!((ju) this.d).b()) {
                        try {
                            Trace.beginSection("CXCP#submit(CaptureSequence)");
                            Integer numD = ((pf0) this.b).d(nf0VarB);
                            int iIntValue = numD != null ? numD.intValue() : -1;
                            nf0VarB.m = Integer.valueOf(iIntValue);
                            Trace.endSection();
                            if (iIntValue != -1) {
                                Trace.beginSection("InvokeInternalListeners");
                                int size5 = nf0VarB.d.size();
                                for (int i5 = 0; i5 < size5; i5++) {
                                    z46 z46Var3 = (z46) nf0VarB.d.get(i5);
                                    int size6 = nf0VarB.e.size();
                                    for (int i6 = 0; i6 < size6; i6++) {
                                        ((k46) nf0VarB.e.get(i6)).z(z46Var3);
                                    }
                                }
                                Trace.endSection();
                                Trace.beginSection("InvokeRequestListeners");
                                int size7 = nf0VarB.d.size();
                                for (int i7 = 0; i7 < size7; i7++) {
                                    z46 z46Var4 = (z46) nf0VarB.d.get(i7);
                                    int size8 = z46Var4.g().d.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        ((k46) z46Var4.g().d.get(i8)).z(z46Var4);
                                    }
                                }
                                Trace.endSection();
                                z3 = true;
                                try {
                                    Log.d("CXCP", this + " submitted " + nf0VarB);
                                } catch (CameraAccessException unused) {
                                } catch (Throwable th2) {
                                    z2 = true;
                                    th = th2;
                                    if (z2 || nf0VarB.b) {
                                        throw th;
                                    }
                                    synchronized (((ArrayList) this.e)) {
                                        ((ArrayList) this.e).remove(nf0VarB);
                                    }
                                    Trace.beginSection("InvokeInternalListeners");
                                    int size9 = nf0VarB.d.size();
                                    for (int i9 = 0; i9 < size9; i9++) {
                                        z46 z46Var5 = (z46) nf0VarB.d.get(i9);
                                        int size10 = nf0VarB.e.size();
                                        for (int i10 = 0; i10 < size10; i10++) {
                                            ((k46) nf0VarB.e.get(i10)).R(z46Var5.g());
                                        }
                                    }
                                    Trace.endSection();
                                    Trace.beginSection("InvokeRequestListeners");
                                    int size11 = nf0VarB.d.size();
                                    for (int i11 = 0; i11 < size11; i11++) {
                                        z46 z46Var6 = (z46) nf0VarB.d.get(i11);
                                        int size12 = z46Var6.g().d.size();
                                        for (int i12 = 0; i12 < size12; i12++) {
                                            ((k46) z46Var6.g().d.get(i12)).R(z46Var6.g());
                                        }
                                    }
                                    Trace.endSection();
                                    throw th;
                                }
                            } else {
                                Log.w("CXCP", "Failed to submit " + nf0VarB + ": " + this + " received -1 from submit.");
                                z3 = false;
                            }
                            if (z3 || nf0VarB.b) {
                                return z3;
                            }
                            synchronized (((ArrayList) this.e)) {
                                ((ArrayList) this.e).remove(nf0VarB);
                            }
                            Trace.beginSection("InvokeInternalListeners");
                            int size13 = nf0VarB.d.size();
                            for (int i13 = 0; i13 < size13; i13++) {
                                z46 z46Var7 = (z46) nf0VarB.d.get(i13);
                                int size14 = nf0VarB.e.size();
                                for (int i14 = 0; i14 < size14; i14++) {
                                    ((k46) nf0VarB.e.get(i14)).R(z46Var7.g());
                                }
                            }
                            Trace.endSection();
                            Trace.beginSection("InvokeRequestListeners");
                            int size15 = nf0VarB.d.size();
                            for (int i15 = 0; i15 < size15; i15++) {
                                z46 z46Var8 = (z46) nf0VarB.d.get(i15);
                                int size16 = z46Var8.g().d.size();
                                for (int i16 = 0; i16 < size16; i16++) {
                                    ((k46) z46Var8.g().d.get(i16)).R(z46Var8.g());
                                }
                            }
                            Trace.endSection();
                            return z3;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    Log.w("CXCP", "Failed to submit " + nf0VarB + ": " + this + " is closed.");
                    if (!nf0VarB.b) {
                        synchronized (((ArrayList) this.e)) {
                            ((ArrayList) this.e).remove(nf0VarB);
                        }
                        Trace.beginSection("InvokeInternalListeners");
                        int size17 = nf0VarB.d.size();
                        for (int i17 = 0; i17 < size17; i17++) {
                            z46 z46Var9 = (z46) nf0VarB.d.get(i17);
                            int size18 = nf0VarB.e.size();
                            for (int i18 = 0; i18 < size18; i18++) {
                                ((k46) nf0VarB.e.get(i18)).R(z46Var9.g());
                            }
                        }
                        Trace.endSection();
                        Trace.beginSection("InvokeRequestListeners");
                        int size19 = nf0VarB.d.size();
                        for (int i19 = 0; i19 < size19; i19++) {
                            z46 z46Var10 = (z46) nf0VarB.d.get(i19);
                            int size20 = z46Var10.g().d.size();
                            for (int i20 = 0; i20 < size20; i20++) {
                                ((k46) z46Var10.g().d.get(i20)).R(z46Var10.g());
                            }
                        }
                        Trace.endSection();
                        return false;
                    }
                    return false;
                }
            } catch (CameraAccessException unused2) {
                if (!nf0VarB.b) {
                    synchronized (((ArrayList) this.e)) {
                        ((ArrayList) this.e).remove(nf0VarB);
                        Trace.beginSection("InvokeInternalListeners");
                        int size21 = nf0VarB.d.size();
                        for (int i21 = 0; i21 < size21; i21++) {
                            z46 z46Var11 = (z46) nf0VarB.d.get(i21);
                            int size22 = nf0VarB.e.size();
                            for (int i22 = 0; i22 < size22; i22++) {
                                ((k46) nf0VarB.e.get(i22)).R(z46Var11.g());
                            }
                        }
                        Trace.endSection();
                        Trace.beginSection("InvokeRequestListeners");
                        int size23 = nf0VarB.d.size();
                        for (int i23 = 0; i23 < size23; i23++) {
                            z46 z46Var12 = (z46) nf0VarB.d.get(i23);
                            int size24 = z46Var12.g().d.size();
                            for (int i24 = 0; i24 < size24; i24++) {
                                ((k46) z46Var12.g().d.get(i24)).R(z46Var12.g());
                            }
                        }
                        Trace.endSection();
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z2 = false;
            }
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "GraphRequestProcessor-" + this.c;
            case 3:
            default:
                return super.toString();
            case 4:
                StringBuilder sb = new StringBuilder(200);
                sb.append("<<\n mode: ");
                sb.append((gu4) this.b);
                sb.append("\n ecLevel: ");
                sb.append((rt2) this.d);
                sb.append("\n version: ");
                sb.append((us7) this.e);
                sb.append("\n maskPattern: ");
                sb.append(this.c);
                if (((lb0) this.f) == null) {
                    sb.append("\n matrix: null\n");
                } else {
                    sb.append("\n matrix:\n");
                    sb.append((lb0) this.f);
                }
                sb.append(">>\n");
                return sb.toString();
        }
    }

    public p01(pf0 pf0Var) {
        this.a = 2;
        this.b = pf0Var;
        lu luVar = hg3.a;
        luVar.getClass();
        this.c = lu.b.incrementAndGet(luVar);
        this.d = f4a.a(false);
        this.e = new ArrayList();
        this.f = new o83(this);
    }

    public p01(m05 m05Var) {
        this.a = 3;
        this.b = m05Var;
        this.d = new hy6(0);
    }

    public p01(int i) {
        this.a = i;
        switch (i) {
            case 4:
                break;
            default:
                this.b = new HashSet();
                this.d = zx4.e();
                this.c = -1;
                this.e = new ArrayList();
                this.f = ry4.a();
                break;
        }
    }
}
