package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class me6 extends q4 implements z83 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me6(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.b0 = i3;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.b0;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.U;
        switch (i) {
            case 0:
                ((ty4) obj2).c((ne6) obj);
                return mm7Var;
            default:
                Object objC = ((ll5) obj2).c((rp1) obj);
                return objC == hr1.U ? objC : mm7Var;
        }
    }
}
