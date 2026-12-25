package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik2 extends p00 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik2(int i, Object obj) {
        super(4);
        this.c = i;
        this.d = obj;
    }

    @Override // defpackage.p00
    public final Object x(xi4 xi4Var) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                Float f = (Float) ((p00) obj).x(xi4Var);
                if (f == null) {
                    return null;
                }
                return Float.valueOf(f.floatValue() * 2.55f);
            default:
                return ((ck) obj).W;
        }
    }
}
