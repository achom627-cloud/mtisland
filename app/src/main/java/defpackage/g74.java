package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g74 implements l37 {
    public final mx4 a;
    public final /* synthetic */ i74 b;
    public final /* synthetic */ Object c;

    public g74(i74 i74Var, Object obj) {
        this.b = i74Var;
        this.c = obj;
        int[] iArr = sx3.a;
        this.a = new mx4();
    }

    @Override // defpackage.l37
    public final void a() {
        i74.a(this.b, this.c);
    }

    @Override // defpackage.l37
    public final void b(hc hcVar) {
        gb gbVar;
        u64 u64Var = (u64) this.b.d0.g(this.c);
        ku4 ku4Var = (u64Var == null || (gbVar = u64Var.z0) == null) ? null : (ku4) gbVar.g;
        if (ku4Var == null || !ku4Var.h0) {
            return;
        }
        i18.h(ku4Var, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", hcVar);
    }

    @Override // defpackage.l37
    public final int c() {
        u64 u64Var = (u64) this.b.d0.g(this.c);
        if (u64Var != null) {
            return ((ty4) ((wx4) u64Var.n()).V).W;
        }
        return 0;
    }

    @Override // defpackage.l37
    public final void d(int i, long j) {
        i74 i74Var = this.b;
        u64 u64Var = (u64) i74Var.d0.g(this.c);
        if (u64Var == null || !u64Var.I()) {
            return;
        }
        int i2 = ((ty4) ((wx4) u64Var.n()).V).W;
        if (i < 0 || i >= i2) {
            vv3.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (u64Var.J()) {
            vv3.a("Pre-measure called on node that is not placed");
        }
        u64 u64Var2 = i74Var.U;
        u64Var2.k0 = true;
        ((uc) x64.a(u64Var)).s((u64) ((wx4) u64Var.n()).get(i), j);
        u64Var2.k0 = false;
        this.a.a(i);
    }
}
