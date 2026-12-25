package defpackage;

import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ul8 extends yc8 {
    public static final boolean b;

    static {
        Logger logger = dj8.a;
        b = sb8.a("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", true);
    }

    @Override // defpackage.lc8
    public final wc8 a(nc8 nc8Var) {
        return b ? new ql8(nc8Var) : new tl8(nc8Var);
    }

    @Override // defpackage.yc8
    public final String b() {
        return "pick_first";
    }

    @Override // defpackage.yc8
    public final wd8 c(Map map) {
        try {
            Boolean boolM = s69.m("shuffleAddressList", map);
            return new wd8(b ? new ml8(boolM) : new rl8(boolM));
        } catch (RuntimeException e) {
            return new wd8(pe8.n.d(e).e("Failed parsing configuration for pick_first"));
        }
    }
}
