package defpackage;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qj8 extends qa8 {
    public ic8 a;

    @Override // defpackage.qa8
    public final void a(String str, int i) {
        ic8 ic8Var = this.a;
        Level levelC = gh8.c(2);
        if (hh8.c.isLoggable(levelC)) {
            hh8.b(ic8Var, levelC, str);
        }
    }

    @Override // defpackage.qa8
    public final void b(int i, String str, Object... objArr) {
        ic8 ic8Var = this.a;
        Level levelC = gh8.c(2);
        if (hh8.c.isLoggable(levelC)) {
            hh8.b(ic8Var, levelC, MessageFormat.format(str, objArr));
        }
    }
}
