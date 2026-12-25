package defpackage;

import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tk8 extends de8 {
    public final bf8 a;
    public final String b;
    public final Set c = Collections.singleton(bf8.class);

    public tk8(bf8 bf8Var, String str) {
        this.a = bf8Var;
        this.b = str;
    }

    @Override // defpackage.xd8
    public final ce8 a(URI uri, g84 g84Var) {
        return new sk8(this);
    }

    @Override // defpackage.xd8
    public final String c() {
        return "directaddress";
    }

    @Override // defpackage.de8
    public final int d() {
        return 5;
    }

    @Override // defpackage.de8
    public final Collection e() {
        return this.c;
    }
}
