package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps2 extends t54 implements x83 {
    public static final ps2 W;
    public static final ps2 X;
    public final /* synthetic */ int V;

    static {
        int i = 0;
        W = new ps2(i, 0);
        X = new ps2(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ps2(int i, int i2) {
        super(i);
        this.V = i2;
    }

    @Override // defpackage.x83
    public final /* bridge */ /* synthetic */ Object c() {
        switch (this.V) {
            case 0:
                return Boolean.TRUE;
            default:
                return Float.valueOf(0.0f);
        }
    }
}
