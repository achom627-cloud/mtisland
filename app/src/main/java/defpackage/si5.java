package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class si5 implements sz5, dr5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dr5
    public final Object b(String str, z83 z83Var, sp1 sp1Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((vi5) obj).b(str, z83Var, sp1Var);
            default:
                return ((kr5) obj).b(str, z83Var, sp1Var);
        }
    }

    @Override // defpackage.sz5
    public final l96 c() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((vi5) obj).b;
            default:
                return ((kr5) obj).b;
        }
    }
}
