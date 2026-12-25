package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tt3 extends db2 {
    public final /* synthetic */ int n = 0;
    public final Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt3(t57 t57Var, Size size) {
        super(34, size);
        this.o = t57Var;
    }

    @Override // defpackage.db2
    public final le4 f() {
        int i = this.n;
        Object obj = this.o;
        switch (i) {
            case 0:
                return d89.f((Surface) obj);
            default:
                return ((t57) obj).f;
        }
    }

    public tt3(Surface surface, Size size, int i) {
        super(i, size);
        this.o = surface;
    }
}
