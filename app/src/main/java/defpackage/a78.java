package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a78 extends y68 {
    @Override // defpackage.y68
    public final void b() {
        super.b();
        f78 f78Var = this.V;
        if (((b78) f78Var).zzb != v68.c) {
            b78 b78Var = (b78) f78Var;
            b78Var.zzb = b78Var.zzb.clone();
        }
    }

    @Override // defpackage.y68
    public final f78 c() {
        boolean zJ = ((b78) this.V).j();
        f78 f78Var = this.V;
        if (!zJ) {
            return (b78) f78Var;
        }
        ((b78) f78Var).zzb.a();
        return (b78) super.c();
    }

    @Override // defpackage.y68
    public final h68 e() {
        boolean zJ = ((b78) this.V).j();
        f78 f78Var = this.V;
        if (!zJ) {
            return (b78) f78Var;
        }
        ((b78) f78Var).zzb.a();
        return (b78) super.c();
    }
}
