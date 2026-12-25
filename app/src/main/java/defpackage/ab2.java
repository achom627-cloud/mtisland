package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ab2 implements gu7 {
    public static final ab2 b = new ab2(0);
    public final /* synthetic */ int a;

    public /* synthetic */ ab2(int i) {
        this.a = i;
    }

    @Override // defpackage.gu7
    public final cu7 a(Class cls) {
        switch (this.a) {
            case 0:
                return b7a.b(cls);
            case 1:
                return new t73(true);
            default:
                return new ue4();
        }
    }
}
