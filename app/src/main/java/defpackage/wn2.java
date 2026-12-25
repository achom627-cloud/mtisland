package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wn2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ eo2 V;

    public /* synthetic */ wn2(eo2 eo2Var, int i) {
        this.U = i;
        this.V = eo2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        eo2 eo2Var = this.V;
        switch (i) {
            case 0:
                xq7.I(eo2Var, new jn2(eo2Var, new tl7(R.string.edit_capsule_toast_applied_preset), (rp1) null, 4));
                xq7.I(eo2Var, new co2(eo2Var, null, 4));
                break;
            case 1:
                xq7.I(eo2Var, new co2(eo2Var, null, 3));
                break;
            case 2:
                xq7.I(eo2Var, new do2(eo2Var, null, 1));
                break;
            case 3:
                xq7.I(eo2Var, new co2(eo2Var, null, 2));
                break;
            case 4:
                xq7.I(eo2Var, new do2(eo2Var, null, 0));
                break;
            default:
                xq7.I(eo2Var, new co2(eo2Var, null, 0));
                break;
        }
        return mm7Var;
    }
}
