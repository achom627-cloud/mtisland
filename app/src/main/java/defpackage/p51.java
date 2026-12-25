package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class p51 extends cu7 {
    public final es b;
    public final fh1 c;
    public final g06 d;
    public final g06 e;
    public final g06 f;
    public final dq6 g;
    public final e06 h;
    public final g06 i;
    public final g06 j;
    public final tz6 k;
    public final g06 l;

    public p51(es esVar, MIRepository mIRepository, fh1 fh1Var, dk5 dk5Var, h72 h72Var, g32 g32Var) {
        esVar.getClass();
        mIRepository.getClass();
        fh1Var.getClass();
        dk5Var.getClass();
        h72Var.getClass();
        g32Var.getClass();
        this.b = esVar;
        this.c = fh1Var;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        t13 t13VarN = pz9.n(t13VarD, o92Var);
        zd1 zd1VarB = lv9.b(this);
        lz6 lz6VarA = jq6.a();
        Boolean bool = Boolean.FALSE;
        this.d = pz9.s(t13VarN, zd1VarB, lz6VarA, bool);
        int i = 0;
        this.e = pz9.s(new g51(h72Var.d(j21.V), i), lv9.b(this), jq6.a(), bool);
        su0 su0VarD = h72Var.d(j21.W);
        int i2 = 1;
        this.f = pz9.s(new g51(su0VarD, i2), lv9.b(this), jq6.a(), bool);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.g = dq6VarB;
        this.h = pz9.a(dq6VarB);
        lc0 lc0VarA = l69.a(e69.h(o92Var, e7a.a()));
        t41 t41VarM = mIRepository.m();
        m51 m51Var = new m51(f0a.a(t41VarM.a, true, new String[]{"Shortcut", "carditem"}, new b41(t41VarM, i2)), this, i);
        m7a m7aVar = jq6.b;
        this.i = pz9.s(m51Var, lc0VarA, m7aVar, null);
        this.j = pz9.s(new m51(mIRepository.m().Z(), this, i2), lc0VarA, m7aVar, kr2.U);
        tz6 tz6VarA = ws9.a(new mk4(false, false));
        this.k = tz6VarA;
        this.l = pz9.b(tz6VarA);
    }

    public final void e() {
        int i = 1;
        rp1 rp1Var = null;
        if (!((Boolean) this.d.U.getValue()).booleanValue()) {
            List list = (List) this.i.U.getValue();
            int size = list != null ? list.size() : 0;
            float f = gn1.a;
            if (size >= 2) {
                xq7.I(this, new d51(this, rp1Var, i));
                return;
            }
        }
        tz6 tz6Var = this.k;
        tz6Var.l(null, mk4.a((mk4) tz6Var.getValue(), true, 126));
    }
}
