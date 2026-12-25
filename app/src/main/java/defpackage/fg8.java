package defpackage;

import android.content.Intent;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fg8 extends de8 {
    @Override // defpackage.xd8
    public final ce8 a(URI uri, g84 g84Var) {
        if (!Objects.equals(uri.getScheme(), "intent")) {
            return null;
        }
        try {
            return new eg8(Intent.parseUri(uri.toString(), 1), g84Var);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.xd8
    public final ce8 b(ze8 ze8Var, g84 g84Var) {
        if (!Objects.equals(ze8Var.a, "intent")) {
            return null;
        }
        try {
            return new eg8(Intent.parseUri(ze8Var.toString(), 1), g84Var);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.xd8
    public final String c() {
        return "intent";
    }

    @Override // defpackage.de8
    public final int d() {
        return 3;
    }

    @Override // defpackage.de8
    public final Collection e() {
        int i = xw8.a0;
        return new cy8(bf8.class);
    }
}
