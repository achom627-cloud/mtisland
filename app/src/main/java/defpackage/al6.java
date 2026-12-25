package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class al6 {
    public static final Comparator[] a;
    public static final nj6 b;

    static {
        int i = 2;
        Comparator[] comparatorArr = new Comparator[2];
        int i2 = 0;
        while (i2 < 2) {
            comparatorArr[i2] = new g56(i, new g56(1, i2 == 0 ? e53.e : e53.c));
            i2++;
        }
        a = comparatorArr;
        b = new nj6(20);
    }

    public static final void a(sk6 sk6Var, ArrayList arrayList, x xVar, x xVar2, lx4 lx4Var) {
        nk6 nk6Var = sk6Var.d;
        Object objG = nk6Var.U.g(wk6.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) xVar2.n(sk6Var)).booleanValue()) && ((Boolean) xVar.n(sk6Var)).booleanValue()) {
            arrayList.add(sk6Var);
        }
        if (zBooleanValue) {
            lx4Var.i(sk6Var.f, b(sk6Var, xVar, xVar2, sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0)));
            return;
        }
        List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            a((sk6) listI.get(i), arrayList, xVar, xVar2, lx4Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    public static final ArrayList b(sk6 sk6Var, x xVar, x xVar2, List list) {
        int i;
        lx4 lx4Var = kx3.a;
        lx4 lx4Var2 = new lx4();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a((sk6) list.get(i2), arrayList, xVar, xVar2, lx4Var2);
        }
        int i3 = 1;
        char c = sk6Var.c.t0 == d64.V ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                sk6 sk6Var2 = (sk6) arrayList.get(i4);
                if (i4 == 0) {
                    i = i3;
                    arrayList2.add(new ch5(sk6Var2.h(), qz8.m(sk6Var2)));
                    break;
                }
                float f = sk6Var2.h().b;
                float f2 = sk6Var2.h().d;
                int i5 = f >= f2 ? i3 : 0;
                int size3 = arrayList2.size() - i3;
                if (size3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        x16 x16Var = (x16) ((ch5) arrayList2.get(i6)).U;
                        float f3 = x16Var.b;
                        i = i3;
                        float f4 = x16Var.d;
                        int i7 = f3 >= f4 ? i : 0;
                        if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i6, new ch5(new x16(Math.max(x16Var.a, 0.0f), Math.max(x16Var.b, f), Math.min(x16Var.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((ch5) arrayList2.get(i6)).V));
                            ((List) ((ch5) arrayList2.get(i6)).V).add(sk6Var2);
                            break;
                        }
                        if (i6 != size3) {
                            i6++;
                            i3 = i;
                        }
                    }
                } else {
                    i = i3;
                }
                arrayList2.add(new ch5(sk6Var2.h(), qz8.m(sk6Var2)));
                break;
                if (i4 == size2) {
                    break;
                }
                i4++;
                i3 = i;
            }
        }
        bf1.t(arrayList2, e53.f);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i8 = 0; i8 < size4; i8++) {
            ch5 ch5Var = (ch5) arrayList2.get(i8);
            bf1.t((List) ch5Var.V, comparator);
            arrayList3.addAll((Collection) ch5Var.V);
        }
        bf1.t(arrayList3, new qg(7));
        int size5 = 0;
        while (size5 <= arrayList3.size() - 1) {
            List list2 = (List) lx4Var2.b(((sk6) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) xVar2.n(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
