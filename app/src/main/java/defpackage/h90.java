package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h90 extends y93 implements o93 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h90(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.b0 = i4;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.b0;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                z83 z83Var = ((o90) obj4).V;
                z83Var.getClass();
                l79.b(z83Var, obj2, (xq1) obj3);
                break;
            default:
                Object obj5 = ((c91) obj2).a;
                z83 z83Var2 = ((o90) obj4).V;
                z83Var2.getClass();
                Object objB = c91.b(obj5);
                objB.getClass();
                l79.b(z83Var2, objB, (xq1) obj3);
                break;
        }
        return mm7Var;
    }
}
