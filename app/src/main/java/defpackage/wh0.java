package defpackage;

import android.os.Build;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wh0 {
    public final boolean a;
    public final ko6 b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    public wh0(boolean z, ko6 ko6Var, int i, boolean z2, int i2) {
        boolean z3;
        z = (i2 & 2) != 0 ? true : z;
        ko6Var = (i2 & 4) != 0 ? new ko6(0, xh0.U) : ko6Var;
        i = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            Map map = dg0.c;
            String str = Build.HARDWARE;
            if (!oz3.d(str, "samsungexynos7870") && (!y27.n(str, "qcom", true) || Build.VERSION.SDK_INT > 31)) {
                Map map2 = dg0.d;
                String str2 = Build.BRAND;
                str2.getClass();
                Locale locale = Locale.ROOT;
                String lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                Set set = (Set) map2.get(lowerCase);
                if (set != null) {
                    String str3 = Build.MODEL;
                    str3.getClass();
                    String lowerCase2 = str3.toLowerCase(locale);
                    lowerCase2.getClass();
                    z3 = set.contains(lowerCase2) ? true : z3;
                }
                z3 = false;
            }
        }
        z2 = (i2 & 64) != 0 ? false : z2;
        boolean z4 = (i2 & 128) == 0;
        this.a = z;
        this.b = ko6Var;
        this.c = i;
        this.d = z3;
        this.e = z2;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh0)) {
            return false;
        }
        wh0 wh0Var = (wh0) obj;
        return this.a == wh0Var.a && oz3.d(this.b, wh0Var.b) && this.c == wh0Var.c && this.d == wh0Var.d && this.e == wh0Var.e && this.f == wh0Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + kq5.g(kq5.g(hi0.x(this.c, (this.b.hashCode() + kq5.g(Boolean.hashCode(false) * 31, 31, this.a)) * 961, 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "Flags(configureBlankSessionOnStop=false, abortCapturesOnStop=" + this.a + ", awaitRepeatingRequestBeforeCapture=" + this.b + ", awaitRepeatingRequestOnDisconnect=null, finalizeSessionOnCloseBehavior=" + ((Object) ("FinalizeSessionOnCloseBehavior(value=" + this.c + ')')) + ", closeCaptureSessionOnDisconnect=" + this.d + ", closeCameraDeviceOnClose=" + this.e + ", enableRestartDelays=" + this.f + ')';
    }
}
