package defpackage;

import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ee8 extends xd8 {
    public final /* synthetic */ he8 a;

    @Override // defpackage.xd8
    public final ce8 a(URI uri, g84 g84Var) {
        de8 de8VarA = this.a.a(uri.getScheme());
        if (de8VarA == null) {
            return null;
        }
        return de8VarA.a(uri, g84Var);
    }
}
