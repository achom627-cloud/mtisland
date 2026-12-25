package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sl2 extends cu7 {
    public final MIRepository b;
    public final sy1 c;
    public final g06 d;
    public final dq6 e;
    public final e06 f;
    public final g06 g;
    public final g06 h;
    public final g06 i;
    public final g06 j;
    public final tz6 k;
    public final tz6 l;

    public sl2(es esVar, MIRepository mIRepository, sy1 sy1Var, g32 g32Var) {
        esVar.getClass();
        mIRepository.getClass();
        sy1Var.getClass();
        g32Var.getClass();
        this.b = mIRepository;
        this.c = sy1Var;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        this.d = pz9.s(pz9.n(t13VarD, o92.W), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), null);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.e = dq6VarB;
        this.f = pz9.a(dq6VarB);
        t13 t13VarD2 = sy1Var.d();
        zd1 zd1VarB = lv9.b(this);
        k6a k6aVar = jq6.a;
        this.g = pz9.s(t13VarD2, zd1VarB, k6aVar, null);
        g06 g06VarS = pz9.s(pz9.i(new x72(esVar.l, mIRepository.m().Z(), new lu0(3, 1, null), 2)), lv9.b(this), k6aVar, kr2.U);
        this.h = g06VarS;
        this.i = pz9.s(f0a.a(mIRepository.m().a, false, new String[]{"carditem"}, new c60(20)), lv9.b(this), k6aVar, 0);
        this.j = pz9.s(new ww0(g06VarS, 4), lv9.b(this), jq6.b, Boolean.TRUE);
        this.k = ws9.a(Boolean.FALSE);
        this.l = ws9.a(null);
    }
}
