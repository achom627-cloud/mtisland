package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ck extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck(int i, Object obj) {
        super(1);
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                return Boolean.valueOf(oz3.d(obj, obj2));
            default:
                ((xi4) obj).getClass();
                return obj2;
        }
    }
}
