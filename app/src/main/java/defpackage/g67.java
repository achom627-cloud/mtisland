package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g67 implements PointerInputEventHandler, w93 {
    public final /* synthetic */ n93 a;

    public g67(n93 n93Var) {
        this.a = n93Var;
    }

    @Override // defpackage.w93
    public final j93 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PointerInputEventHandler) || !(obj instanceof w93)) {
            return false;
        }
        return oz3.d(this.a, ((w93) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final /* synthetic */ Object invoke(pq5 pq5Var, rp1 rp1Var) {
        return this.a.k(pq5Var, rp1Var);
    }
}
