package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e70 extends k05 {
    public final /* synthetic */ int f;
    public final ij1 g;
    public final s15 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e70(s15 s15Var, String str, ij1 ij1Var, int i) {
        super(s15Var, str);
        this.f = i;
        this.h = s15Var;
        this.g = ij1Var;
    }

    @Override // defpackage.k05
    public j05 a() {
        switch (this.f) {
            case 1:
                return (dk1) super.a();
            default:
                return super.a();
        }
    }

    @Override // defpackage.k05
    public final j05 b() {
        switch (this.f) {
            case 0:
                return new a70((d70) this.h, this.g);
            default:
                return new dk1((ek1) this.h, this.g);
        }
    }
}
