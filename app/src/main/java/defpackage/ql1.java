package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ql1 extends dx5 {
    public final /* synthetic */ int b = 1;
    public final Object c;

    public ql1(z83 z83Var) {
        super(new gg1(26));
        this.c = new rl1(z83Var);
    }

    @Override // defpackage.dx5
    public final gx5 a(Object obj) {
        switch (this.b) {
            case 0:
                return new gx5(this, obj, obj == null, null, null, true);
            default:
                return new gx5(this, obj, obj == null, (pw6) this.c, null, true);
        }
    }

    @Override // defpackage.dx5
    public hr7 b() {
        switch (this.b) {
            case 0:
                return (rl1) this.c;
            default:
                return super.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql1(x83 x83Var) {
        super(x83Var);
        z09 z09Var = z09.b0;
        this.c = z09Var;
    }
}
