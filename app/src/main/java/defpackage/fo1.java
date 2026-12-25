package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fo1 implements xj2, dj5, w00, e44 {
    public final ts8 a;
    public final RectF b;
    public final o95 c;
    public final Matrix d;
    public final Path e;
    public final RectF f;
    public final String g;
    public final boolean h;
    public final ArrayList i;
    public final ti4 j;
    public ArrayList k;
    public final ph7 l;

    public fo1(ti4 ti4Var, a10 a10Var, String str, boolean z, ArrayList arrayList, sj sjVar) {
        this.a = new ts8(6, (byte) 0);
        this.b = new RectF();
        this.c = new o95();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = ti4Var;
        this.h = z;
        this.i = arrayList;
        if (sjVar != null) {
            ph7 ph7Var = new ph7(sjVar);
            this.l = ph7Var;
            ph7Var.a(a10Var);
            ph7Var.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wn1 wn1Var = (wn1) arrayList.get(size);
            if (wn1Var instanceof yg3) {
                arrayList2.add((yg3) wn1Var);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((yg3) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }

    @Override // defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        ph7 ph7Var = this.l;
        if (ph7Var != null) {
            matrix2.preConcat(ph7Var.e());
        }
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wn1 wn1Var = (wn1) arrayList.get(size);
            if (wn1Var instanceof xj2) {
                ((xj2) wn1Var).a(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    @Override // defpackage.w00
    public final void b() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            wn1 wn1Var = (wn1) arrayList.get(size2);
            wn1Var.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(wn1Var);
        }
    }

    public final List d() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.i;
                if (i >= arrayList.size()) {
                    break;
                }
                wn1 wn1Var = (wn1) arrayList.get(i);
                if (wn1Var instanceof dj5) {
                    this.k.add((dj5) wn1Var);
                }
                i++;
            }
        }
        return this.k;
    }

    @Override // defpackage.dj5
    public final Path e() {
        Matrix matrix = this.d;
        matrix.reset();
        ph7 ph7Var = this.l;
        if (ph7Var != null) {
            matrix.set(ph7Var.e());
        }
        Path path = this.e;
        path.reset();
        if (!this.h) {
            ArrayList arrayList = this.i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                wn1 wn1Var = (wn1) arrayList.get(size);
                if (wn1Var instanceof dj5) {
                    path.addPath(((dj5) wn1Var).e(), matrix);
                }
            }
        }
        return path;
    }

    @Override // defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        ph7 ph7Var = this.l;
        if (ph7Var != null) {
            ph7Var.c(p00Var, obj);
        }
    }

    @Override // defpackage.xj2
    public final void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        if (this.h) {
            return;
        }
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        ph7 ph7Var = this.l;
        if (ph7Var != null) {
            matrix2.preConcat(ph7Var.e());
            z00 z00Var = ph7Var.p;
            i = (int) (((((z00Var == null ? 100 : ((Integer) z00Var.e()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        ti4 ti4Var = this.j;
        boolean z = (ti4Var.h0 && i() && i != 255) || (gk2Var != null && ti4Var.i0 && i());
        int i2 = z ? 255 : i;
        o95 o95Var = this.c;
        if (z) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix, true);
            ts8 ts8Var = this.a;
            ts8Var.b = i;
            if (gk2Var != null) {
                if (Color.alpha(gk2Var.d) > 0) {
                    ts8Var.c = gk2Var;
                } else {
                    ts8Var.c = null;
                }
                gk2Var = null;
            } else {
                ts8Var.c = null;
            }
            canvas = o95Var.e(canvas, rectF, ts8Var);
        } else if (gk2Var != null) {
            gk2 gk2Var2 = new gk2(gk2Var);
            gk2Var2.b(i2);
            gk2Var = gk2Var2;
        }
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof xj2) {
                ((xj2) obj).g(canvas, matrix2, i2, gk2Var);
            }
        }
        if (z) {
            o95Var.c();
        }
    }

    @Override // defpackage.wn1
    public final String getName() {
        throw null;
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        String str = this.g;
        if (!d44Var.c(str, i) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            d44 d44Var3 = new d44(d44Var2);
            d44Var3.a.add(str);
            if (d44Var.a(str, i)) {
                d44 d44Var4 = new d44(d44Var3);
                d44Var4.b = this;
                arrayList.add(d44Var4);
            }
            d44Var2 = d44Var3;
        }
        if (!d44Var.d(str, i)) {
            return;
        }
        int iB = d44Var.b(str, i) + i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                return;
            }
            wn1 wn1Var = (wn1) arrayList2.get(i2);
            if (wn1Var instanceof e44) {
                ((e44) wn1Var).h(d44Var, iB, arrayList, d44Var2);
            }
            i2++;
        }
    }

    public final boolean i() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i) instanceof xj2) && (i2 = i2 + 1) >= 2) {
                return true;
            }
            i++;
        }
    }

    public fo1(ti4 ti4Var, a10 a10Var, ap6 ap6Var, ji4 ji4Var) {
        sj sjVar;
        String str = ap6Var.a;
        boolean z = ap6Var.c;
        List list = ap6Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            wn1 wn1VarA = ((lo1) list.get(i2)).a(ti4Var, ji4Var, a10Var);
            if (wn1VarA != null) {
                arrayList.add(wn1VarA);
            }
        }
        while (true) {
            if (i >= list.size()) {
                sjVar = null;
                break;
            }
            lo1 lo1Var = (lo1) list.get(i);
            if (lo1Var instanceof sj) {
                sjVar = (sj) lo1Var;
                break;
            }
            i++;
        }
        this(ti4Var, a10Var, str, z, arrayList, sjVar);
    }
}
