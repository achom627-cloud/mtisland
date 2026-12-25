package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tl6 implements rl6, xc0 {
    public final String a;
    public final c2a b;
    public final int c;
    public final HashSet d;
    public final String[] e;
    public final rl6[] f;
    public final List[] g;
    public final boolean[] h;
    public final Map i;
    public final rl6[] j;
    public final g77 k;

    public tl6(String str, c2a c2aVar, int i, List list, qb1 qb1Var) {
        this.a = str;
        this.b = c2aVar;
        this.c = i;
        ArrayList arrayList = qb1Var.b;
        arrayList.getClass();
        HashSet hashSet = new HashSet(xl4.d(ye1.r(arrayList, 12)));
        df1.j0(arrayList, hashSet);
        this.d = hashSet;
        int i2 = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.e = strArr;
        this.f = hg9.b(qb1Var.d);
        this.g = (List[]) qb1Var.e.toArray(new List[0]);
        ArrayList arrayList2 = qb1Var.f;
        arrayList2.getClass();
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            zArr[i3] = ((Boolean) it.next()).booleanValue();
            i3++;
        }
        this.h = zArr;
        strArr.getClass();
        mu3 mu3Var = new mu3(i2, new o8(5, strArr));
        ArrayList arrayList3 = new ArrayList(ye1.r(mu3Var, 10));
        Iterator it2 = mu3Var.iterator();
        while (true) {
            ek2 ek2Var = (ek2) it2;
            if (!ek2Var.V.hasNext()) {
                this.i = xl4.i(arrayList3);
                this.j = hg9.b(list);
                this.k = new g77(new fa5(17, this));
                return;
            }
            lu3 lu3Var = (lu3) ek2Var.next();
            arrayList3.add(new ch5(lu3Var.b, Integer.valueOf(lu3Var.a)));
        }
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        Integer num = (Integer) this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.rl6
    public final String b() {
        return this.a;
    }

    @Override // defpackage.rl6
    public final c2a c() {
        return this.b;
    }

    @Override // defpackage.rl6
    public final int d() {
        return this.c;
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        return this.e[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tl6) {
            rl6 rl6Var = (rl6) obj;
            if (this.a.equals(rl6Var.b()) && Arrays.equals(this.j, ((tl6) obj).j)) {
                int iD = rl6Var.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        rl6[] rl6VarArr = this.f;
                        if (oz3.d(rl6VarArr[i2].b(), rl6Var.j(i2).b()) && oz3.d(rl6VarArr[i2].c(), rl6Var.j(i2).c())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xc0
    public final Set g() {
        return this.d;
    }

    @Override // defpackage.rl6
    public final List getAnnotations() {
        return kr2.U;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        return this.g[i];
    }

    @Override // defpackage.rl6
    public final rl6 j(int i) {
        return this.f[i];
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        return this.h[i];
    }

    public final String toString() {
        return qf9.c(this);
    }
}
