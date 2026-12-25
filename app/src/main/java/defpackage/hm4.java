package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hm4 {
    public final Matcher a;
    public final CharSequence b;
    public final gm4 c;
    public fm4 d;

    public hm4(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new gm4(0, this);
    }

    public final List a() {
        if (this.d == null) {
            this.d = new fm4(this);
        }
        fm4 fm4Var = this.d;
        fm4Var.getClass();
        return fm4Var;
    }

    public final ox3 b() {
        Matcher matcher = this.a;
        return xu9.i(matcher.start(), matcher.end());
    }

    public final hm4 c() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return hw9.a(matcher2, iEnd, charSequence);
    }
}
