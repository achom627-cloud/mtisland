package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v24 implements ll6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterator b;

    public /* synthetic */ v24(Iterator it, int i) {
        this.a = i;
        this.b = it;
    }

    @Override // defpackage.ll6
    public final Iterator iterator() {
        int i = this.a;
        return this.b;
    }
}
