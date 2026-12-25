package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zo2 extends cu7 {
    public final MIRepository b;
    public final s62 c;
    public final b52 d;
    public final g06 e;
    public final dq6 f;
    public final e06 g;
    public final tz6 h;
    public final g06 i;
    public final tz6 j;
    public final g06 k;
    public final tz6 l;
    public final g06 m;
    public final tz6 n;
    public final g06 o;
    public final g06 p;
    public final tz6 q;
    public final g06 r;

    public zo2(MIRepository mIRepository, s62 s62Var, b52 b52Var, g32 g32Var) {
        mIRepository.getClass();
        s62Var.getClass();
        b52Var.getClass();
        g32Var.getClass();
        this.b = mIRepository;
        this.c = s62Var;
        this.d = b52Var;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        this.e = pz9.s(pz9.n(t13VarD, o92.W), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), Boolean.FALSE);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.f = dq6VarB;
        this.g = pz9.a(dq6VarB);
        tz6 tz6VarA = ws9.a(new ru2(11));
        this.h = tz6VarA;
        this.i = pz9.b(tz6VarA);
        tz6 tz6VarA2 = ws9.a(new k21(0, null, null, null, null, null, null, -1, -1, -1, 32767));
        this.j = tz6VarA2;
        this.k = pz9.b(tz6VarA2);
        xo1 xo1Var = xo1.U;
        tz6 tz6VarA3 = ws9.a(xo1Var);
        this.l = tz6VarA3;
        this.m = pz9.b(tz6VarA3);
        tz6 tz6VarA4 = ws9.a(xo1Var);
        this.n = tz6VarA4;
        this.o = pz9.b(tz6VarA4);
        this.p = pz9.s(new sv0(mIRepository.m().Z(), 1), lv9.b(this), jq6.a, kr2.U);
        tz6 tz6VarA5 = ws9.a(null);
        this.q = tz6VarA5;
        this.r = pz9.b(tz6VarA5);
    }

    public static final Long e(zo2 zo2Var, k21 k21Var, boolean z, xo1 xo1Var) {
        int iOrdinal = xo1Var.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return ym1.n(k21Var, z, false);
        }
        if (iOrdinal == 2) {
            return ym1.n(k21Var, z, true);
        }
        ev2.m();
        return null;
    }

    public final void f() {
        tz6 tz6Var;
        Object value;
        ru2 ru2Var;
        do {
            tz6Var = this.h;
            value = tz6Var.getValue();
            ru2Var = (ru2) value;
        } while (!tz6Var.j(value, ru2.a(ru2Var, !ru2Var.a, 0, 0, null, 14)));
    }
}
