package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m85 extends cu7 {
    public final sy1 b;
    public final d12 c;
    public final s62 d;
    public final b52 e;
    public final MIRepository f;
    public final ir6 g;
    public final dq6 h;
    public final e06 i;
    public final ji5 j;
    public final vx3 k;
    public final ji5 l;
    public final gi5 m;
    public final gi5 n;
    public final ji5 o;
    public final g06 p;
    public final g06 q;
    public final g06 r;
    public final x72 s;
    public final g06 t;
    public final g06 u;

    /* JADX WARN: Multi-variable type inference failed */
    public m85(sy1 sy1Var, g32 g32Var, d12 d12Var, s62 s62Var, b52 b52Var, MIRepository mIRepository, es esVar, ir6 ir6Var) {
        sy1Var.getClass();
        g32Var.getClass();
        d12Var.getClass();
        s62Var.getClass();
        b52Var.getClass();
        mIRepository.getClass();
        esVar.getClass();
        ir6Var.getClass();
        this.b = sy1Var;
        this.c = d12Var;
        this.d = s62Var;
        this.e = b52Var;
        this.f = mIRepository;
        this.g = ir6Var;
        rp1 rp1Var = null;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.h = dq6VarB;
        this.i = pz9.a(dq6VarB);
        ji5 ji5VarK = a5a.k(0);
        this.j = ji5VarK;
        this.k = ji5VarK instanceof vx3 ? (vx3) ji5VarK : new zl7(ji5VarK);
        Boolean bool = Boolean.FALSE;
        this.l = a5a.k(bool);
        this.m = new gi5(0);
        this.n = new gi5(0);
        this.o = a5a.k(null);
        ov1 ov1Var = d12Var.a;
        this.p = pz9.s(pz9.i(new vz1(ov1Var.v(), d12Var, 2)), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), null);
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        t13 t13VarN = pz9.n(t13VarD, o92.W);
        zd1 zd1VarB = lv9.b(this);
        k6a k6aVar = jq6.a;
        this.q = pz9.s(t13VarN, zd1VarB, k6aVar, null);
        this.r = pz9.s(sy1Var.d(), lv9.b(this), k6aVar, null);
        this.s = new x72(esVar.e, mIRepository.o().a(), new n5(3, 7, rp1Var), 2);
        this.t = pz9.s(pz9.i(new vz1(ov1Var.v(), d12Var, 0)), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), bool);
        this.u = ir6Var.c;
    }

    public final void e(jl7 jl7Var) {
        xq7.I(this, new hn3(this, jl7Var, null, 19));
    }

    public final boolean f() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }
}
