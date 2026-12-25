package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ho3 extends kl5 {
    public static final nn1 g = new nn1("Before", 3);
    public static final nn1 h = new nn1("State", 3);
    public static final nn1 i = new nn1("After", 3);
    public static final nn1 j = new nn1("Before", 3);
    public static final nn1 k = new nn1("State", 3);
    public static final nn1 l = new nn1("Transform", 3);
    public static final nn1 m = new nn1("Render", 3);
    public static final nn1 n = new nn1("Send", 3);
    public static final nn1 o = new nn1("Receive", 3);
    public static final nn1 p = new nn1("Parse", 3);
    public static final nn1 q = new nn1("Transform", 3);
    public static final nn1 r = new nn1("State", 3);
    public static final nn1 s = new nn1("After", 3);
    public static final nn1 t = new nn1("Before", 3);
    public static final nn1 u = new nn1("State", 3);
    public static final nn1 v = new nn1("Monitoring", 3);
    public static final nn1 w = new nn1("Engine", 3);
    public static final nn1 x = new nn1("Receive", 3);
    public final /* synthetic */ int e;
    public final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho3(int i2) {
        super(g, h, i);
        this.e = i2;
        switch (i2) {
            case 1:
                super(j, k, l, m, n);
                this.f = true;
                break;
            case 2:
                super(o, p, q, r, s);
                this.f = true;
                break;
            case 3:
                super(t, u, v, w, x);
                this.f = true;
                break;
            default:
                this.f = true;
                break;
        }
    }

    @Override // defpackage.kl5
    public final boolean d() {
        switch (this.e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f;
    }
}
