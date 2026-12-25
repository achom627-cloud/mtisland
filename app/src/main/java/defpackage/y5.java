package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cl4 V;

    public /* synthetic */ y5(cl4 cl4Var, int i) {
        this.U = i;
        this.V = cl4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        cl4 cl4Var = this.V;
        switch (i) {
            case 0:
                cl4Var.d("android.permission.CAMERA", null);
                break;
            case 1:
                cl4Var.d("android.permission.READ_CONTACTS", null);
                break;
            case 2:
                cl4Var.d("android.permission.CAMERA", null);
                break;
            default:
                try {
                    cl4Var.d(new String[]{"application/json", "application/octet-stream", "text/plain"}, null);
                } catch (Throwable unused) {
                }
                break;
        }
        return mm7Var;
    }
}
