package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jf implements nm5 {
    public cb4 a;
    public dz6 b;
    public jb4 c;
    public dq6 d;

    @Override // defpackage.nm5
    public final void a() {
        j(null);
    }

    @Override // defpackage.nm5
    public final void b(ac7 ac7Var, qt3 qt3Var, u45 u45Var, bq1 bq1Var) {
        j(new i4(ac7Var, this, qt3Var, u45Var, bq1Var, 3));
    }

    @Override // defpackage.nm5
    public final void c(ac7 ac7Var, ac7 ac7Var2) {
        jb4 jb4Var = this.c;
        if (jb4Var != null) {
            boolean z = (ad7.b(jb4Var.h.b, ac7Var2.b) && oz3.d(jb4Var.h.c, ac7Var2.c)) ? false : true;
            jb4Var.h = ac7Var2;
            int size = jb4Var.j.size();
            for (int i = 0; i < size; i++) {
                v16 v16Var = (v16) ((WeakReference) jb4Var.j.get(i)).get();
                if (v16Var != null) {
                    v16Var.g = ac7Var2;
                }
            }
            db4 db4Var = jb4Var.m;
            synchronized (db4Var.c) {
                db4Var.j = null;
                db4Var.l = null;
                db4Var.k = null;
                db4Var.m = null;
                db4Var.n = null;
            }
            if (oz3.d(ac7Var, ac7Var2)) {
                if (z) {
                    fw3 fw3Var = jb4Var.b;
                    int iF = ad7.f(ac7Var2.b);
                    int iE = ad7.e(ac7Var2.b);
                    ad7 ad7Var = jb4Var.h.c;
                    int iF2 = ad7Var != null ? ad7.f(ad7Var.a) : -1;
                    ad7 ad7Var2 = jb4Var.h.c;
                    fw3Var.m().updateSelection((View) fw3Var.V, iF, iE, iF2, ad7Var2 != null ? ad7.e(ad7Var2.a) : -1);
                    return;
                }
                return;
            }
            if (ac7Var != null && (!oz3.d(ac7Var.a.V, ac7Var2.a.V) || (ad7.b(ac7Var.b, ac7Var2.b) && !oz3.d(ac7Var.c, ac7Var2.c)))) {
                fw3 fw3Var2 = jb4Var.b;
                fw3Var2.m().restartInput((View) fw3Var2.V);
                return;
            }
            int size2 = jb4Var.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                v16 v16Var2 = (v16) ((WeakReference) jb4Var.j.get(i2)).get();
                if (v16Var2 != null) {
                    ac7 ac7Var3 = jb4Var.h;
                    fw3 fw3Var3 = jb4Var.b;
                    if (v16Var2.k) {
                        v16Var2.g = ac7Var3;
                        if (v16Var2.i) {
                            fw3Var3.m().updateExtractedText((View) fw3Var3.V, v16Var2.h, jv9.a(ac7Var3));
                        }
                        ad7 ad7Var3 = ac7Var3.c;
                        long j = ac7Var3.b;
                        int iF3 = ad7Var3 != null ? ad7.f(ad7Var3.a) : -1;
                        ad7 ad7Var4 = ac7Var3.c;
                        fw3Var3.m().updateSelection((View) fw3Var3.V, ad7.f(j), ad7.e(j), iF3, ad7Var4 != null ? ad7.e(ad7Var4.a) : -1);
                    }
                }
            }
        }
    }

    @Override // defpackage.nm5
    public final void d() {
        bx6 bx6Var;
        cb4 cb4Var = this.a;
        if (cb4Var == null || (bx6Var = (bx6) d39.b(cb4Var, ol1.q)) == null) {
            return;
        }
        ((sb2) bx6Var).b();
    }

    @Override // defpackage.nm5
    public final void e(ac7 ac7Var, s95 s95Var, sc7 sc7Var, ng ngVar, x16 x16Var, x16 x16Var2) {
        jb4 jb4Var = this.c;
        if (jb4Var != null) {
            db4 db4Var = jb4Var.m;
            synchronized (db4Var.c) {
                try {
                    db4Var.j = ac7Var;
                    db4Var.l = s95Var;
                    db4Var.k = sc7Var;
                    db4Var.m = x16Var;
                    db4Var.n = x16Var2;
                    if (db4Var.e || db4Var.d) {
                        db4Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.nm5
    public final void f() {
        bx6 bx6Var;
        cb4 cb4Var = this.a;
        if (cb4Var == null || (bx6Var = (bx6) d39.b(cb4Var, ol1.q)) == null) {
            return;
        }
        ((sb2) bx6Var).a();
    }

    @Override // defpackage.nm5
    public final void g() throws Throwable {
        dz6 dz6Var = this.b;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.b = null;
        ly4 ly4VarI = i();
        if (ly4VarI != null) {
            ((dq6) ly4VarI).q();
        }
    }

    @Override // defpackage.nm5
    public final void h(x16 x16Var) {
        Rect rect;
        jb4 jb4Var = this.c;
        if (jb4Var != null) {
            jb4Var.l = new Rect(ln4.i(x16Var.a), ln4.i(x16Var.b), ln4.i(x16Var.c), ln4.i(x16Var.d));
            if (!jb4Var.j.isEmpty() || (rect = jb4Var.l) == null) {
                return;
            }
            jb4Var.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final ly4 i() {
        dq6 dq6Var = this.d;
        if (dq6Var != null) {
            return dq6Var;
        }
        if (!f37.a) {
            return null;
        }
        dq6 dq6VarB = es9.b(0, 2, f90.W);
        this.d = dq6VarB;
        return dq6VarB;
    }

    public final void j(i4 i4Var) {
        cb4 cb4Var = this.a;
        if (cb4Var == null) {
            return;
        }
        dz6 dz6VarE = null;
        hf hfVar = new hf(i4Var, this, cb4Var, dz6VarE, 0);
        if (cb4Var.h0) {
            dz6VarE = t7a.e(cb4Var.L0(), null, jr1.X, new hn3(cb4Var, hfVar, dz6VarE, 2), 1);
        }
        this.b = dz6VarE;
    }

    public final void k(cb4 cb4Var) {
        cb4 cb4Var2 = this.a;
        if (!(cb4Var2 == cb4Var)) {
            yv3.c("Expected textInputModifierNode to be " + cb4Var + " but was " + cb4Var2);
        }
        this.a = null;
    }
}
