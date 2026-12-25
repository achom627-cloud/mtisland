package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class av2 extends cu7 {
    public final s62 b;
    public final b52 c;
    public final MIRepository d;
    public final es e;
    public final v22 f;
    public final g06 g;
    public final g06 h;
    public final rv2 i;
    public final g06 j;
    public final g06 k;
    public final g06 l;
    public final dq6 m;
    public final e06 n;
    public final tz6 o;
    public final g06 p;

    public av2(ra6 ra6Var, g32 g32Var, s62 s62Var, b52 b52Var, MIRepository mIRepository, es esVar, be6 be6Var, sy1 sy1Var, v22 v22Var) {
        ra6Var.getClass();
        g32Var.getClass();
        s62Var.getClass();
        b52Var.getClass();
        mIRepository.getClass();
        esVar.getClass();
        be6Var.getClass();
        sy1Var.getClass();
        v22Var.getClass();
        this.b = s62Var;
        this.c = b52Var;
        this.d = mIRepository;
        this.e = esVar;
        this.f = v22Var;
        this.g = pz9.s(pz9.i(new h12(v22Var.a.v(), v22Var, 5)), lv9.b(this), jq6.a(), Boolean.TRUE);
        this.h = pz9.s(pz9.g(be6Var.i, be6Var.h, sy1Var.c(), new zo0(4, 1, null)), lv9.b(this), jq6.a(), null);
        Integer num = (Integer) ra6Var.a("notification_type_arg");
        Object obj = rv2.D0.get(num != null ? num.intValue() : 0);
        if (obj == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        rv2 rv2Var = (rv2) obj;
        this.i = rv2Var;
        t13 t13VarD = g32Var.d();
        zd1 zd1VarB = lv9.b(this);
        lz6 lz6VarA = jq6.a();
        Boolean bool = Boolean.FALSE;
        this.j = pz9.s(t13VarD, zd1VarB, lz6VarA, bool);
        pz9.s(s62Var.d(), lv9.b(this), jq6.a, 0);
        this.k = pz9.s(s62Var.e(rv2Var), lv9.b(this), jq6.a(), bool);
        this.l = pz9.s(pz9.i(new q52(s62Var.a.v(), rv2Var, 0)), lv9.b(this), jq6.a(), null);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.m = dq6VarB;
        this.n = pz9.a(dq6VarB);
        tz6 tz6VarA = ws9.a(new ru2(15));
        this.o = tz6VarA;
        this.p = pz9.b(tz6VarA);
    }

    public final void e() {
        Object value;
        tz6 tz6Var = this.o;
        boolean z = ((ru2) tz6Var.getValue()).a;
        do {
            value = tz6Var.getValue();
        } while (!tz6Var.j(value, ru2.a((ru2) value, !z, 0, 0, null, 14)));
    }
}
