package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k81 extends cu7 {
    public final MIRepository b;
    public final b52 c;
    public final s62 d;
    public final sy1 e;
    public final dq6 f;
    public final e06 g;
    public final tz6 h;
    public final rz6 i;
    public final g06 j;
    public final g06 k;
    public final g06 l;
    public boolean m;

    public k81(fh1 fh1Var, MIRepository mIRepository, b52 b52Var, s62 s62Var, sy1 sy1Var) {
        fh1Var.getClass();
        mIRepository.getClass();
        b52Var.getClass();
        s62Var.getClass();
        sy1Var.getClass();
        this.b = mIRepository;
        this.c = b52Var;
        this.d = s62Var;
        this.e = sy1Var;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.f = dq6VarB;
        this.g = pz9.a(dq6VarB);
        Boolean bool = Boolean.FALSE;
        tz6 tz6VarA = ws9.a(bool);
        this.h = tz6VarA;
        lz6 lz6Var = new lz6(5000L, Long.MAX_VALUE);
        this.i = fh1Var.k;
        this.j = pz9.b(tz6VarA);
        this.k = pz9.s(new x72(b52Var.d(), tz6VarA, new dw0(3, 1, null), 2), lv9.b(this), lz6Var, null);
        this.l = pz9.s(new vv1(sy1Var.a.v(), sy1Var, 17), lv9.b(this), lz6Var, bool);
    }

    public final void e(lp0 lp0Var) {
        gp0 gp0Var = new gp0(0L, false, 0.0f, false, false, false, 262143);
        int iOrdinal = lp0Var.ordinal();
        boolean z = true;
        if (iOrdinal == 0) {
            i(new eh(lp0Var, gp0Var.a, z));
            return;
        }
        long j = 7;
        if (iOrdinal == 1) {
            i(new eh(lp0Var, j, z));
        } else if (iOrdinal == 2) {
            i(new eh(lp0Var, j, z));
        } else {
            ev2.m();
        }
    }

    public final void f() {
        xq7.I(this, new c6(this, false, null, 6));
        i(new i81(new gp0(0L, false, 0.0f, false, false, false, 262143), 2));
    }

    public final void g() {
        i(new i81(new gp0(0L, false, 0.0f, false, false, false, 262143), 1));
    }

    public final void h() {
        i(new i81(new gp0(0L, false, 0.0f, false, false, false, 262143), 0));
    }

    public final void i(z83 z83Var) {
        xq7.I(this, new m10(this, ((Boolean) this.h.getValue()).booleanValue(), z83Var, (rp1) null, 4));
    }
}
