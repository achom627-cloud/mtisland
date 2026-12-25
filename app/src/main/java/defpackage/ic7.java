package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ic7 implements nm5 {
    public final View a;
    public final ic1 b;
    public final ic c;
    public boolean d;
    public z83 e;
    public z83 f;
    public ac7 g;
    public qt3 h;
    public final ArrayList i;
    public final m74 j;
    public Rect k;
    public final ss1 l;
    public final ty4 m;
    public cx6 n;

    public ic7(View view, uc ucVar, ic icVar) {
        ic1 ic1Var = new ic1(view);
        this.a = view;
        this.b = ic1Var;
        this.c = icVar;
        this.e = new an3(29);
        this.f = new ib4(0);
        this.g = new ac7("", ad7.b, 4);
        this.h = qt3.g;
        this.i = new ArrayList();
        this.j = u8a.d(ya4.V, new gc7(0, this));
        this.l = new ss1(ucVar, ic1Var);
        this.m = new ty4(new hc7[16]);
    }

    @Override // defpackage.nm5
    public final void a() {
        i(hc7.U);
    }

    @Override // defpackage.nm5
    public final void b(ac7 ac7Var, qt3 qt3Var, u45 u45Var, bq1 bq1Var) {
        this.d = true;
        this.g = ac7Var;
        this.h = qt3Var;
        this.e = u45Var;
        this.f = bq1Var;
        i(hc7.U);
    }

    @Override // defpackage.nm5
    public final void c(ac7 ac7Var, ac7 ac7Var2) {
        boolean z = (ad7.b(this.g.b, ac7Var2.b) && oz3.d(this.g.c, ac7Var2.c)) ? false : true;
        this.g = ac7Var2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            u16 u16Var = (u16) ((WeakReference) this.i.get(i)).get();
            if (u16Var != null) {
                u16Var.d = ac7Var2;
            }
        }
        ss1 ss1Var = this.l;
        synchronized (ss1Var.c) {
            ss1Var.j = null;
            ss1Var.l = null;
            ss1Var.k = null;
            ss1Var.m = mg.c0;
            ss1Var.n = null;
            ss1Var.o = null;
        }
        if (oz3.d(ac7Var, ac7Var2)) {
            if (z) {
                ic1 ic1Var = this.b;
                int iF = ad7.f(ac7Var2.b);
                int iE = ad7.e(ac7Var2.b);
                ad7 ad7Var = this.g.c;
                int iF2 = ad7Var != null ? ad7.f(ad7Var.a) : -1;
                ad7 ad7Var2 = this.g.c;
                ((InputMethodManager) ((m74) ic1Var.W).getValue()).updateSelection((View) ic1Var.V, iF, iE, iF2, ad7Var2 != null ? ad7.e(ad7Var2.a) : -1);
                return;
            }
            return;
        }
        if (ac7Var != null && (!oz3.d(ac7Var.a.V, ac7Var2.a.V) || (ad7.b(ac7Var.b, ac7Var2.b) && !oz3.d(ac7Var.c, ac7Var2.c)))) {
            ic1 ic1Var2 = this.b;
            ((InputMethodManager) ((m74) ic1Var2.W).getValue()).restartInput((View) ic1Var2.V);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            u16 u16Var2 = (u16) ((WeakReference) this.i.get(i2)).get();
            if (u16Var2 != null) {
                ac7 ac7Var3 = this.g;
                ic1 ic1Var3 = this.b;
                if (u16Var2.h) {
                    u16Var2.d = ac7Var3;
                    if (u16Var2.f) {
                        ((InputMethodManager) ((m74) ic1Var3.W).getValue()).updateExtractedText((View) ic1Var3.V, u16Var2.e, z5a.e(ac7Var3));
                    }
                    ad7 ad7Var3 = ac7Var3.c;
                    long j = ac7Var3.b;
                    int iF3 = ad7Var3 != null ? ad7.f(ad7Var3.a) : -1;
                    ad7 ad7Var4 = ac7Var3.c;
                    ((InputMethodManager) ((m74) ic1Var3.W).getValue()).updateSelection((View) ic1Var3.V, ad7.f(j), ad7.e(j), iF3, ad7Var4 != null ? ad7.e(ad7Var4.a) : -1);
                }
            }
        }
    }

    @Override // defpackage.nm5
    public final void d() {
        i(hc7.W);
    }

    @Override // defpackage.nm5
    public final void e(ac7 ac7Var, s95 s95Var, sc7 sc7Var, ng ngVar, x16 x16Var, x16 x16Var2) {
        ss1 ss1Var = this.l;
        synchronized (ss1Var.c) {
            try {
                ss1Var.j = ac7Var;
                ss1Var.l = s95Var;
                ss1Var.k = sc7Var;
                ss1Var.m = ngVar;
                ss1Var.n = x16Var;
                ss1Var.o = x16Var2;
                if (ss1Var.e || ss1Var.d) {
                    ss1Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nm5
    public final void f() {
        i(hc7.X);
    }

    @Override // defpackage.nm5
    public final void g() {
        this.d = false;
        this.e = new an3(29);
        this.f = new ib4(0);
        this.k = null;
        i(hc7.V);
    }

    @Override // defpackage.nm5
    public final void h(x16 x16Var) {
        Rect rect;
        this.k = new Rect(ln4.i(x16Var.a), ln4.i(x16Var.b), ln4.i(x16Var.c), ln4.i(x16Var.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(hc7 hc7Var) {
        this.m.c(hc7Var);
        if (this.n == null) {
            cx6 cx6Var = new cx6(4, this);
            this.c.execute(cx6Var);
            this.n = cx6Var;
        }
    }
}
