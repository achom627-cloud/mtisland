package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class av0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13[] V;

    public /* synthetic */ av0(t13[] t13VarArr, int i) {
        this.U = i;
        this.V = t13VarArr;
    }

    @Override // defpackage.x83
    public final Object c() {
        switch (this.U) {
            case 0:
                return new ch5[this.V.length];
            case 1:
                return new List[this.V.length];
            default:
                return new ch5[this.V.length];
        }
    }
}
