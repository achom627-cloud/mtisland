package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b74 implements un4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ z83 d;
    public final /* synthetic */ c74 e;
    public final /* synthetic */ i74 f;
    public final /* synthetic */ z83 g;

    public b74(int i, int i2, Map map, z83 z83Var, c74 c74Var, i74 i74Var, z83 z83Var2) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = z83Var;
        this.e = c74Var;
        this.f = i74Var;
        this.g = z83Var2;
    }

    @Override // defpackage.un4
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.un4
    public final int b() {
        return this.b;
    }

    @Override // defpackage.un4
    public final int c() {
        return this.a;
    }

    @Override // defpackage.un4
    public final void d() {
        aw3 aw3Var;
        u64 u64Var = this.f.U;
        boolean zV = this.e.v();
        z83 z83Var = this.g;
        if (!zV || (aw3Var = ((bw3) u64Var.z0.d).X0) == null) {
            z83Var.n(((bw3) u64Var.z0.d).j0);
        } else {
            z83Var.n(aw3Var.j0);
        }
    }

    @Override // defpackage.un4
    public final z83 f() {
        return this.d;
    }
}
