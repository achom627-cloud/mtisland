package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hj1 extends q4 implements n93 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.b0 = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.b0;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.U;
        switch (i) {
            case 0:
                ij1 ij1Var = (ij1) obj3;
                ij1Var.a(((Number) obj2).intValue(), (ra3) obj);
                break;
            case 1:
                kf6 kf6Var = (kf6) obj3;
                t7a.e(kf6Var.D0.c(), null, null, new f1(kf6Var, ((ns7) obj).a, null, 2), 3);
                break;
            default:
                kf6 kf6Var2 = (kf6) obj3;
                t7a.e(kf6Var2.D0.c(), null, null, new f1(kf6Var2, ((ns7) obj).a, null, 3), 3);
                break;
        }
        return mm7Var;
    }
}
