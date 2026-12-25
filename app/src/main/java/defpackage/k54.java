package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k54 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    public /* synthetic */ k54(String str, int i) {
        this.U = i;
        this.V = str;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        String str = this.V;
        switch (i) {
            case 0:
                return gg4.b(str);
            case 1:
                return a5a.k(str);
            default:
                return new h05(str);
        }
    }
}
