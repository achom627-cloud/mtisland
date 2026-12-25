package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;

    public /* synthetic */ so0(int i, boolean z) {
        this.U = i;
        this.V = z;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        boolean z = this.V;
        switch (i) {
            case 0:
                return a5a.k(Boolean.valueOf(z));
            default:
                return Boolean.valueOf(z);
        }
    }
}
