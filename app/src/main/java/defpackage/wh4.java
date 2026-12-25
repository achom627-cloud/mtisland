package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wh4 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ zh4 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh4(zh4 zh4Var, int i, int i2) {
        super(1);
        this.V = i2;
        this.W = zh4Var;
        this.X = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        int i2 = this.X;
        zh4 zh4Var = this.W;
        switch (i) {
            case 0:
                break;
        }
        return Boolean.valueOf(zh4.b(zh4Var, i2, ((Number) obj).longValue()));
    }
}
