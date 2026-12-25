package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qs3 implements v63 {
    public final /* synthetic */ int U;
    public final /* synthetic */ us3 V;

    public /* synthetic */ qs3(us3 us3Var, us3 us3Var2, int i) {
        this.U = i;
        this.V = us3Var2;
    }

    @Override // defpackage.v63
    public final void a(w63 w63Var) throws Exception {
        int i = this.U;
        us3 us3Var = this.V;
        switch (i) {
            case 0:
                int i2 = ImageProcessingUtil.a;
                if (us3Var != null) {
                    us3Var.close();
                }
                break;
            default:
                int i3 = ImageProcessingUtil.a;
                us3Var.close();
                break;
        }
    }
}
