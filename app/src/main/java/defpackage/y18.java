package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y18 extends f28 {
    public final m28 e;
    public final p87 f;
    public final /* synthetic */ z18 g;

    public y18(z18 z18Var, p87 p87Var) {
        Objects.requireNonNull(z18Var);
        this.g = z18Var;
        attachInterface(this, "com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.e = new m28("OnRequestIntegrityTokenCallback");
        this.f = p87Var;
    }
}
