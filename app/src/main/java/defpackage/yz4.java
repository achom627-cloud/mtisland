package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yz4 {
    public final fa6 a;
    public final tz6 b;
    public final tz6 c;
    public boolean d;
    public final g06 e;
    public final g06 f;
    public final s15 g;
    public final /* synthetic */ q05 h;

    public yz4(q05 q05Var, s15 s15Var) {
        s15Var.getClass();
        this.h = q05Var;
        this.a = new fa6(24);
        tz6 tz6VarA = ws9.a(kr2.U);
        this.b = tz6VarA;
        tz6 tz6VarA2 = ws9.a(qr2.U);
        this.c = tz6VarA2;
        this.e = pz9.b(tz6VarA);
        this.f = pz9.b(tz6VarA2);
        this.g = s15Var;
    }

    public final void a(uz4 uz4Var) {
        uz4Var.getClass();
        synchronized (this.a) {
            tz6 tz6Var = this.b;
            ArrayList arrayListV = df1.V((Collection) tz6Var.getValue(), uz4Var);
            tz6Var.getClass();
            tz6Var.l(null, arrayListV);
        }
    }

    public final uz4 b(j05 j05Var, Bundle bundle) {
        b05 b05Var = this.h.b;
        b05Var.getClass();
        return lo8.b(b05Var.a.c, j05Var, bundle, b05Var.j(), b05Var.o);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    public final void c(uz4 uz4Var) {
        c05 c05Var;
        iu7 iu7Var;
        uz4Var.getClass();
        b05 b05Var = this.h.b;
        tz6 tz6Var = b05Var.h;
        String str = uz4Var.Z;
        LinkedHashMap linkedHashMap = b05Var.w;
        boolean zD = oz3.d(linkedHashMap.get(uz4Var), Boolean.TRUE);
        tz6 tz6Var2 = this.c;
        tz6Var2.l(null, wm6.c((Set) tz6Var2.getValue(), uz4Var));
        linkedHashMap.remove(uz4Var);
        rs rsVar = b05Var.f;
        if (rsVar.contains(uz4Var)) {
            if (this.d) {
                return;
            }
            b05Var.v();
            tz6 tz6Var3 = b05Var.g;
            ArrayList arrayList = new ArrayList(rsVar);
            tz6Var3.getClass();
            tz6Var3.l(null, arrayList);
            ArrayList arrayListS = b05Var.s();
            tz6Var.getClass();
            tz6Var.l(null, arrayListS);
            return;
        }
        b05Var.u(uz4Var);
        if (uz4Var.b0.j.h.compareTo(sb4.W) >= 0) {
            uz4Var.d(sb4.U);
        }
        if (!rsVar.isEmpty()) {
            Iterator it = rsVar.iterator();
            while (it.hasNext()) {
                if (oz3.d(((uz4) it.next()).Z, str)) {
                }
            }
            if (!zD) {
                str.getClass();
                iu7Var = (iu7) c05Var.b.remove(str);
                if (iu7Var != null) {
                    iu7Var.a();
                }
            }
        } else if (!zD && (c05Var = b05Var.o) != null) {
            str.getClass();
            iu7Var = (iu7) c05Var.b.remove(str);
            if (iu7Var != null) {
                iu7Var.a();
            }
        }
        b05Var.v();
        ArrayList arrayListS2 = b05Var.s();
        tz6Var.getClass();
        tz6Var.l(null, arrayListS2);
    }

    public final void d(uz4 uz4Var, boolean z) {
        uz4Var.getClass();
        b05 b05Var = this.h.b;
        zy2 zy2Var = new zy2(this, uz4Var, z);
        b05Var.getClass();
        s15 s15VarB = b05Var.s.b(uz4Var.V.U);
        b05Var.w.put(uz4Var, Boolean.valueOf(z));
        if (!s15VarB.equals(this.g)) {
            Object obj = b05Var.t.get(s15VarB);
            obj.getClass();
            ((yz4) obj).d(uz4Var, z);
            return;
        }
        qp2 qp2Var = b05Var.v;
        if (qp2Var != null) {
            qp2Var.n(uz4Var);
            zy2Var.c();
            return;
        }
        rs rsVar = b05Var.f;
        int iIndexOf = rsVar.indexOf(uz4Var);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + uz4Var + " as it was not found on the current back stack");
            return;
        }
        int i = iIndexOf + 1;
        if (i != rsVar.W) {
            b05Var.o(((uz4) rsVar.get(i)).V.V.a, true, false);
        }
        b05.r(b05Var, uz4Var);
        zy2Var.c();
        b05Var.b.c();
        b05Var.b();
    }

    public final void e(uz4 uz4Var, boolean z) {
        Object objPrevious;
        uz4Var.getClass();
        tz6 tz6Var = this.c;
        Iterable iterable = (Iterable) tz6Var.getValue();
        boolean z2 = iterable instanceof Collection;
        g06 g06Var = this.e;
        if (!z2 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((uz4) it.next()) == uz4Var) {
                    Iterable iterable2 = (Iterable) g06Var.U.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((uz4) it2.next()) == uz4Var) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        tz6Var.l(null, wm6.f((Set) tz6Var.getValue(), uz4Var));
        rz6 rz6Var = g06Var.U;
        rz6 rz6Var2 = g06Var.U;
        List list = (List) rz6Var.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            uz4 uz4Var2 = (uz4) objPrevious;
            if (!oz3.d(uz4Var2, uz4Var) && ((List) rz6Var2.getValue()).lastIndexOf(uz4Var2) < ((List) rz6Var2.getValue()).lastIndexOf(uz4Var)) {
                break;
            }
        }
        uz4 uz4Var3 = (uz4) objPrevious;
        if (uz4Var3 != null) {
            tz6Var.l(null, wm6.f((Set) tz6Var.getValue(), uz4Var3));
        }
        d(uz4Var, z);
    }

    public final void f(uz4 uz4Var) {
        uz4Var.getClass();
        b05 b05Var = this.h.b;
        b05Var.getClass();
        s15 s15VarB = b05Var.s.b(uz4Var.V.U);
        if (!s15VarB.equals(this.g)) {
            Object obj = b05Var.t.get(s15VarB);
            if (obj != null) {
                ((yz4) obj).f(uz4Var);
                return;
            } else {
                e83.f(kq5.q(new StringBuilder("NavigatorBackStack for "), uz4Var.V.U, " should already be created"));
                return;
            }
        }
        z83 z83Var = b05Var.u;
        if (z83Var != null) {
            z83Var.n(uz4Var);
            a(uz4Var);
        } else {
            Log.i("NavController", "Ignoring add of destination " + uz4Var.V + " outside of the call to navigate(). ");
        }
    }

    public final void g(uz4 uz4Var) {
        uz4Var.getClass();
        tz6 tz6Var = this.c;
        Iterable iterable = (Iterable) tz6Var.getValue();
        boolean z = iterable instanceof Collection;
        g06 g06Var = this.e;
        if (!z || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((uz4) it.next()) == uz4Var) {
                    Iterable iterable2 = (Iterable) g06Var.U.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((uz4) it2.next()) == uz4Var) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        uz4 uz4Var2 = (uz4) df1.Q((List) g06Var.U.getValue());
        if (uz4Var2 != null) {
            LinkedHashSet linkedHashSetF = wm6.f((Set) tz6Var.getValue(), uz4Var2);
            tz6Var.getClass();
            tz6Var.l(null, linkedHashSetF);
        }
        LinkedHashSet linkedHashSetF2 = wm6.f((Set) tz6Var.getValue(), uz4Var);
        tz6Var.getClass();
        tz6Var.l(null, linkedHashSetF2);
        f(uz4Var);
    }
}
