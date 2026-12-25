package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uo6 implements dj5, w00, f44 {
    public final String b;
    public final boolean c;
    public final ti4 d;
    public final cp6 e;
    public boolean f;
    public final Path a = new Path();
    public final oj g = new oj(1);

    public uo6(ti4 ti4Var, a10 a10Var, lp6 lp6Var) {
        this.b = lp6Var.a;
        this.c = lp6Var.d;
        this.d = ti4Var;
        cp6 cp6Var = new cp6((List) lp6Var.c.b);
        this.e = cp6Var;
        a10Var.d(cp6Var);
        cp6Var.a(this);
    }

    @Override // defpackage.w00
    public final void b() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d A[SYNTHETIC] */
    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i >= arrayList2.size()) {
                this.e.m = arrayList;
                return;
            }
            wn1 wn1Var = (wn1) arrayList2.get(i);
            if (wn1Var instanceof hj7) {
                hj7 hj7Var = (hj7) wn1Var;
                if (hj7Var.c == 1) {
                    this.g.a.add(hj7Var);
                    hj7Var.d(this);
                } else if (!(wn1Var instanceof w86)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    w86 w86Var = (w86) wn1Var;
                    w86Var.b.a(this);
                    arrayList.add(w86Var);
                }
            } else if (!(wn1Var instanceof w86)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                w86 w86Var2 = (w86) wn1Var;
                w86Var2.b.a(this);
                arrayList.add(w86Var2);
            }
            i++;
        }
    }

    @Override // defpackage.dj5
    public final Path e() {
        boolean z = this.f;
        cp6 cp6Var = this.e;
        Path path = this.a;
        if (z && cp6Var.e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) cp6Var.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.a(path);
        this.f = true;
        return path;
    }

    @Override // defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        if (obj == bj4.N) {
            this.e.j(p00Var);
        }
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        et4.g(d44Var, i, arrayList, d44Var2, this);
    }
}
