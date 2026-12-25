package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ky0 extends y93 implements x83 {
    public final /* synthetic */ f26 b0;
    public final /* synthetic */ z83 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky0(f26 f26Var, z83 z83Var) {
        super(0, nz3.class, "tick", "invokeSuspend$tick(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/functions/Function1;)V", 0);
        this.b0 = f26Var;
        this.c0 = z83Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        f26 f26Var = this.b0;
        if (!f26Var.U) {
            f26Var.U = true;
            z83 z83Var = this.c0;
            if (z83Var != null) {
                z83Var.n(et7.Y);
            }
        }
        return mm7.a;
    }
}
