package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nr extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ oy4 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nr(oy4 oy4Var, oy4 oy4Var2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = oy4Var;
        this.a0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((nr) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((nr) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        oy4 oy4Var = this.a0;
        oy4 oy4Var2 = this.Z;
        switch (i) {
            case 0:
                return new nr(oy4Var2, oy4Var, rp1Var, 0);
            default:
                return new nr(oy4Var2, oy4Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.a0;
        oy4 oy4Var2 = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                Object value = oy4Var2.getValue();
                s86 s86Var = or.a;
                if (!oz3.d(value, ((ac7) oy4Var.getValue()).a.V)) {
                    String str = (String) oy4Var2.getValue();
                    int length = ((String) oy4Var2.getValue()).length();
                    oy4Var.setValue(new ac7(str, faa.a(length, length), 4));
                }
                break;
            default:
                fy9.e(obj);
                s86 s86Var2 = lk4.a;
                if (!((Boolean) oy4Var2.getValue()).booleanValue()) {
                    oy4Var.setValue(null);
                }
                break;
        }
        return mm7Var;
    }
}
