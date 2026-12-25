package defpackage;

import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class li8 extends de8 {
    public static final boolean a;

    static {
        boolean z = false;
        try {
            Class.forName("android.app.Application", false, li8.class.getClassLoader());
            z = true;
        } catch (Exception unused) {
        }
        a = z;
    }

    @Override // defpackage.xd8
    public final ce8 a(URI uri, g84 g84Var) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        c89.n(path, "targetPath");
        c89.i(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        String strSubstring = path.substring(1);
        uri.getAuthority();
        return new ki8(strSubstring, g84Var, dj8.l, new lv8(), a);
    }

    @Override // defpackage.xd8
    public final ce8 b(ze8 ze8Var, g84 g84Var) {
        String string = null;
        if (!"dns".equals(ze8Var.a)) {
            return null;
        }
        js8 js8Var = new js8(1);
        ze8.c(ze8Var.e, js8Var);
        js8Var.c = true;
        jx8 jx8VarR = nw8.r(js8Var.b, js8Var.a);
        c89.i(true ^ jx8VarR.isEmpty(), "expected 1 path segment in target %s but found %s", ze8Var, jx8VarR);
        String str = (String) jx8VarR.get(0);
        if (ze8Var.c != null) {
            StringBuilder sb = new StringBuilder();
            ze8Var.d(sb);
            string = sb.toString();
        }
        ze8.f(string);
        return new ki8(str, g84Var, dj8.l, new lv8(), a);
    }

    @Override // defpackage.xd8
    public final String c() {
        return "dns";
    }

    @Override // defpackage.de8
    public final int d() {
        return 5;
    }

    @Override // defpackage.de8
    public final Collection e() {
        return Collections.singleton(InetSocketAddress.class);
    }
}
