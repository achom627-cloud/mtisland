package defpackage;

import android.appwidget.AppWidgetHost;
import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qc3 extends cu7 {
    public final h72 b;
    public final MIRepository c;
    public final tx7 d;
    public final es e;
    public final tz6 f;
    public final g06 g;
    public final j21 h;
    public final g06 i;
    public final g06 j;
    public final dq6 k;
    public final e06 l;
    public final tz6 m;
    public final g06 n;
    public final g06 o;
    public final g06 p;
    public final g06 q;

    public qc3(ra6 ra6Var, sy1 sy1Var, sd6 sd6Var, g32 g32Var, h72 h72Var, sy1 sy1Var2, MIRepository mIRepository, AppWidgetHost appWidgetHost, tx7 tx7Var, es esVar) {
        ra6Var.getClass();
        sy1Var.getClass();
        sd6Var.getClass();
        g32Var.getClass();
        h72Var.getClass();
        sy1Var2.getClass();
        mIRepository.getClass();
        appWidgetHost.getClass();
        tx7Var.getClass();
        esVar.getClass();
        this.b = h72Var;
        this.c = mIRepository;
        this.d = tx7Var;
        this.e = esVar;
        rp1 rp1Var = null;
        tz6 tz6VarA = ws9.a(null);
        this.f = tz6VarA;
        this.g = pz9.b(tz6VarA);
        Object objA = ra6Var.a("gesture_type_argument");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        j21 j21Var = (j21) j21.b0.get(((Number) objA).intValue());
        this.h = j21Var;
        g23 g23Var = new g23(h72Var.d(j21Var), new bb1(this, rp1Var, 13), 3);
        zd1 zd1VarB = lv9.b(this);
        xc3 xc3Var = new xc3(false, null, 0, null, null, null, null, 67108863);
        k6a k6aVar = jq6.a;
        g06 g06VarS = pz9.s(g23Var, zd1VarB, k6aVar, xc3Var);
        this.i = g06VarS;
        this.j = pz9.s(sy1Var2.d(), lv9.b(this), k6aVar, null);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.k = dq6VarB;
        this.l = pz9.a(dq6VarB);
        tz6 tz6VarA2 = ws9.a(new dc3(false));
        this.m = tz6VarA2;
        this.n = pz9.b(tz6VarA2);
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        this.o = pz9.s(pz9.n(t13VarD, o92.W), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), null);
        t41 t41VarM = mIRepository.m();
        t41VarM.getClass();
        this.p = pz9.s(new su0(9, f0a.a(t41VarM.a, true, new String[]{"Shortcut", "carditem"}, new n(26, t41VarM, j21Var)), this), lv9.b(this), jq6.b, null);
        this.q = pz9.s(new su0(10, g06VarS, this), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), null);
    }

    public static final k21 e(qc3 qc3Var, y31 y31Var) {
        Object g66Var;
        try {
            t41 t41VarM = qc3Var.c.m();
            g66Var = (k21) f89.g(t41VarM.a, true, true, new v5(6, y31Var.a.a, t41VarM));
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
        return (k21) g66Var;
    }
}
