package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r5 extends cu7 {
    public final MIRepository b;
    public final sd6 c;
    public final dk5 d;
    public t04 e;
    public final tz6 f;
    public final g06 g;
    public final x72 h;
    public final long i;
    public final long j;
    public boolean k;

    public r5(es esVar, dk5 dk5Var, ra6 ra6Var, sd6 sd6Var, MIRepository mIRepository) {
        ra6Var.getClass();
        esVar.getClass();
        mIRepository.getClass();
        sd6Var.getClass();
        dk5Var.getClass();
        this.b = mIRepository;
        this.c = sd6Var;
        this.d = dk5Var;
        tz6 tz6VarA = ws9.a(new l5());
        this.f = tz6VarA;
        g06 g06VarB = pz9.b(tz6VarA);
        this.g = g06VarB;
        this.h = new x72(esVar.e, g06VarB, new n5(3, 0, (rp1) null), 2);
        Object objA = ra6Var.a("card_id_argument");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        this.i = ((Number) objA).longValue();
        Object objA2 = ra6Var.a("shortcut_id_argument");
        if (objA2 != null) {
            this.j = ((Number) objA2).longValue();
        } else {
            ev2.r("Required value was null.");
            throw null;
        }
    }
}
