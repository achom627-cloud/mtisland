package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wg6 extends cu7 {
    public final MIRepository b;
    public t04 c;
    public final long d;
    public final tz6 e;
    public final g06 f;
    public final su0 g;

    public wg6(ra6 ra6Var, MIRepository mIRepository, sd6 sd6Var, es esVar) {
        ra6Var.getClass();
        mIRepository.getClass();
        sd6Var.getClass();
        esVar.getClass();
        this.b = mIRepository;
        Object objA = ra6Var.a("card_id_argument");
        rp1 rp1Var = null;
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        long jLongValue = ((Number) objA).longValue();
        this.d = jLongValue;
        s33 s33VarA = mIRepository.q().a(jLongValue);
        tz6 tz6VarA = ws9.a(new vg6(false, ""));
        this.e = tz6VarA;
        g06 g06VarB = pz9.b(tz6VarA);
        this.f = g06VarB;
        this.g = pz9.g(esVar.e, s33VarA, g06VarB, new vu0(4, 3, rp1Var));
    }
}
