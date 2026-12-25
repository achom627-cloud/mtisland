package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zb5 extends cu7 {
    public final fh1 b;
    public final MIRepository c;
    public final dq6 d;
    public final e06 e;
    public final long f;
    public final gf1 g;
    public final tz6 h;
    public final g06 i;

    public zb5(ra6 ra6Var, fh1 fh1Var, MIRepository mIRepository) {
        ra6Var.getClass();
        fh1Var.getClass();
        mIRepository.getClass();
        this.b = fh1Var;
        this.c = mIRepository;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.d = dq6VarB;
        this.e = pz9.a(dq6VarB);
        Long l = (Long) ra6Var.a("selected_color_id_argument");
        long jLongValue = l != null ? l.longValue() : -1L;
        this.f = jLongValue;
        Long l2 = (Long) ra6Var.a("base_color_id_argument");
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        pg1 pg1Var = (pg1) fh1Var.k.getValue();
        gf1 gf1VarF = jLongValue >= 1000000 ? pg1Var.f(Long.valueOf(jLongValue)) : gf1.a(pg1Var.f(Long.valueOf(jLongValue2)), -1L, 0, null, 6);
        this.g = gf1VarF;
        Boolean bool = (Boolean) ra6Var.a("is_night_argument");
        tz6 tz6VarA = ws9.a(new yb5(gf1VarF, bool != null ? bool.booleanValue() : false, jLongValue >= 1000000, false));
        this.h = tz6VarA;
        this.i = pz9.b(tz6VarA);
    }

    public final void e() {
        tz6 tz6Var;
        Object value;
        yb5 yb5Var;
        do {
            tz6Var = this.h;
            value = tz6Var.getValue();
            yb5Var = (yb5) value;
        } while (!tz6Var.j(value, yb5.a(yb5Var, null, false, !yb5Var.a.equals(this.g), 7)));
    }
}
