package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ne7 extends cu7 {
    public final fh1 b;
    public final MIRepository c;
    public final dq6 d;
    public final e06 e;
    public final long f;
    public final hf1 g;
    public final tz6 h;
    public final g06 i;
    public ie7 j;

    public ne7(ra6 ra6Var, fh1 fh1Var, MIRepository mIRepository) {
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
        hf1 hf1VarD = jLongValue >= 1000000 ? pg1Var.d(Long.valueOf(jLongValue)) : hf1.a(pg1Var.d(Long.valueOf(jLongValue2)), -1L, 0, 0, 0, null, null, null, 126);
        this.g = hf1VarD;
        Boolean bool = (Boolean) ra6Var.a("is_night_argument");
        tz6 tz6VarA = ws9.a(new me7(hf1VarD, bool != null ? bool.booleanValue() : false, jLongValue >= 1000000, false));
        this.h = tz6VarA;
        this.i = pz9.b(tz6VarA);
    }

    public final void e() {
        tz6 tz6Var;
        Object value;
        me7 me7Var;
        do {
            tz6Var = this.h;
            value = tz6Var.getValue();
            me7Var = (me7) value;
        } while (!tz6Var.j(value, me7.a(me7Var, null, false, !me7Var.a.equals(this.g), 7)));
    }
}
