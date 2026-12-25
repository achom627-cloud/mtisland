package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yz6 extends h0 implements Iterator, h34 {
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz6(vw6 vw6Var, Iterator it, int i) {
        super(vw6Var, it);
        this.a0 = i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a0) {
            case 0:
                a();
                if (((Map.Entry) this.Y) != null) {
                    return new x51(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = (Map.Entry) this.Z;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = (Map.Entry) this.Z;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }
}
