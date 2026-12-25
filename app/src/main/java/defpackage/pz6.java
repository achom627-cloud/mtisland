package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pz6 implements wo7, wp7 {
    public final bj0 a;
    public final mv b;
    public final cq7 c;
    public final Object d;
    public bp7 e;
    public final ArrayList f;
    public long g;
    public int h;
    public int i;
    public boolean j;
    public Integer k;

    public pz6(bj0 bj0Var, mv mvVar, cq7 cq7Var) {
        bj0Var.getClass();
        cq7Var.getClass();
        this.a = bj0Var;
        this.b = mvVar;
        this.c = cq7Var;
        this.d = new Object();
        this.f = new ArrayList();
        this.h = 2;
        this.i = 1;
    }

    @Override // defpackage.wp7
    public final void a(LinkedHashSet linkedHashSet) {
        t7a.e(this.c.e, null, null, new un6((rp1) null, df1.r0(linkedHashSet), this, 3), 3);
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.e = bp7Var;
        f();
    }

    public final void c(Exception exc) {
        List listM0;
        synchronized (this.d) {
            listM0 = df1.m0(this.f);
            this.f.clear();
        }
        Iterator it = listM0.iterator();
        while (it.hasNext()) {
            ((ei1) it.next()).y0(exc);
        }
    }

    public final int d(int i, boolean z, Integer num) {
        int iD;
        if (num != null) {
            iD = num.intValue();
        } else if (i != 0) {
            iD = i != 1 ? 1 : 3;
        } else {
            iD = this.b.d();
        }
        if (z) {
            vi0 vi0Var = this.a.b;
            vi0Var.getClass();
            if (baa.g(vi0Var, 5) == 5) {
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "State3AControl.invalidate: trying external flash AE mode.");
                }
                iD = 5;
            }
        }
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "State3AControl.getFinalPreferredAeMode: preferAeMode = " + iD);
        }
        return iD;
    }

    public final int e() {
        int iG;
        synchronized (this.d) {
            iG = baa.g(this.a.b, d(this.h, this.j, this.k));
        }
        return iG;
    }

    public final ei1 f() {
        ei1 ei1Var = new ei1();
        i26 i26Var = new i26();
        synchronized (this.d) {
            this.f.add(ei1Var);
            long j = this.g + 1;
            this.g = j;
            i26Var.U = j;
        }
        t7a.e(this.c.e, null, null, new un6((rp1) null, this, i26Var, 4), 3);
        return ei1Var;
    }

    @Override // defpackage.wo7
    public final void reset() {
        synchronized (this.d) {
            this.j = false;
            this.k = null;
            this.h = 2;
            this.i = 1;
        }
        f();
    }
}
