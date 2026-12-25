package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r84 extends sw5 implements o34, x83 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r84(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.b0 = i2;
    }

    @Override // defpackage.ee0
    public final f34 b() {
        m26.a.getClass();
        return this;
    }

    @Override // defpackage.x83
    public final Object c() {
        return j();
    }

    public final Object j() {
        int i = this.b0;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((qz6) obj).getValue();
            case 1:
                return ((qz6) obj).getValue();
            case 2:
                return ((qz6) obj).getValue();
            case 3:
                return obj.getClass().getSimpleName();
            default:
                return ((qz6) obj).getValue();
        }
    }
}
