package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u10 extends cu7 {
    public final es b;
    public final s62 c;
    public final b52 d;
    public final MIRepository e;
    public t04 f;
    public final tz6 g;
    public final g06 h;
    public final g06 i;
    public final tz6 j;
    public final tz6 k;
    public final g06 l;
    public final dq6 m;
    public final e06 n;
    public final g06 o;
    public final g06 p;
    public final dq6 q;
    public final e06 r;
    public rg1 s;
    public long t;
    public nr6 u;
    public long v;
    public long w;
    public final j21 x;
    public final oo5 y;
    public final to5 z;

    public u10(es esVar, fh1 fh1Var, g32 g32Var, b52 b52Var, s62 s62Var, h72 h72Var, ra6 ra6Var, MIRepository mIRepository) {
        ra6Var.getClass();
        esVar.getClass();
        g32Var.getClass();
        h72Var.getClass();
        s62Var.getClass();
        b52Var.getClass();
        mIRepository.getClass();
        fh1Var.getClass();
        this.b = esVar;
        this.c = s62Var;
        this.d = b52Var;
        this.e = mIRepository;
        tz6 tz6VarA = ws9.a(0);
        this.g = tz6VarA;
        this.h = pz9.b(tz6VarA);
        this.i = pz9.s(f0a.a(mIRepository.m().a, false, new String[]{"carditem"}, new c60(20)), lv9.b(this), jq6.a, 0);
        tz6 tz6VarA2 = ws9.a(new y31(new k21(0, x31.X, null, null, null, null, null, -5, -1, -1, 32767), 2));
        this.j = tz6VarA2;
        tz6 tz6VarA3 = ws9.a(new n31(false, false, false, false, false, false, 0, 0, null));
        this.k = tz6VarA3;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        this.l = pz9.s(pz9.n(t13VarD, o92.W), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), Boolean.FALSE);
        dq6 dq6VarB = es9.b(1, 1, f90.V);
        this.m = dq6VarB;
        this.n = pz9.a(dq6VarB);
        this.o = pz9.b(tz6VarA3);
        this.p = pz9.b(tz6VarA2);
        dq6 dq6VarB2 = es9.b(0, 7, null);
        this.q = dq6VarB2;
        this.r = pz9.a(dq6VarB2);
        this.s = rg1.U;
        this.t = -1L;
        this.u = nr6.U;
        Object objA = ra6Var.a("card_id_argument");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        this.w = ((Number) objA).longValue();
        Integer num = (Integer) ra6Var.a("gesture_type_argument");
        j21 j21Var = (j21) df1.I(num != null ? num.intValue() : 3, j21.b0);
        this.x = j21Var == null ? j21.X : j21Var;
        this.y = new oo5();
        this.z = new to5();
    }

    @Override // defpackage.cu7
    public void d() {
        t04 t04Var = this.f;
        if (t04Var != null) {
            t04Var.m(null);
        }
    }

    public final void e() {
        tz6 tz6Var;
        Object value;
        n31 n31Var;
        do {
            tz6Var = this.k;
            value = tz6Var.getValue();
            n31Var = (n31) value;
        } while (!tz6Var.j(value, n31.a(n31Var, !n31Var.b, false, false, 0, 0, null, 32765)));
    }

    public final void f(rg1 rg1Var, long j, boolean z) {
        xq7.I(this, new k10(rg1Var, this, j, z, null));
    }

    public final void g(rg1 rg1Var, long j) {
        this.t = j;
        this.s = rg1Var;
        h();
    }

    public final void h() {
        xq7.I(this, new l10(this.s, this, this.t, (rp1) null));
    }

    public final void i(rg1 rg1Var, long j) {
        this.t = j;
        this.s = rg1Var;
        n(false, null);
    }

    public final void j() {
        xq7.I(this, new qi(this, !((y31) this.p.U.getValue()).a.K, this.w, null, 1));
    }

    public final void k() {
        t04 t04Var = this.f;
        rp1 rp1Var = null;
        if (t04Var != null) {
            t04Var.m(null);
        }
        this.f = xq7.I(this, new p5(this, rp1Var, 22));
    }

    public abstract x31 l();

    public final void m() {
        tz6 tz6Var;
        Object value;
        do {
            tz6Var = this.k;
            value = tz6Var.getValue();
        } while (!tz6Var.j(value, n31.a((n31) value, false, false, false, 0, 0, null, 32639)));
    }

    public final void n(boolean z, rg1 rg1Var) {
        xq7.I(this, new m10(this, z, rg1Var, (rp1) null, 0));
    }

    public final void p(boolean z) {
        while (true) {
            tz6 tz6Var = this.k;
            Object value = tz6Var.getValue();
            boolean z2 = z;
            if (tz6Var.j(value, n31.a((n31) value, z2, false, false, 0, 0, null, 32765))) {
                return;
            } else {
                z = z2;
            }
        }
    }

    public final void q() {
        xq7.I(this, new j10(this, null, 6));
    }

    public final void r() {
        xq7.I(this, new j10(this, null, 7));
    }

    public final void t(er3 er3Var) {
        er3Var.getClass();
        xq7.I(this, new p10(this, er3Var, null, 0));
    }

    public final void u(er3 er3Var) {
        er3Var.getClass();
        xq7.I(this, new p10(this, er3Var, null, 1));
    }

    public final void v(int i) {
        xq7.I(this, new j10(this, i, null, 10));
    }

    public final void w(boolean z) {
        xq7.I(this, new c6(this, z, null, 2));
    }

    public void s(boolean z, boolean z2) {
    }
}
