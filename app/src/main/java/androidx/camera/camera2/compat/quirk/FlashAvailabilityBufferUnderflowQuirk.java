package androidx.camera.camera2.compat.quirk;

import defpackage.bt;
import defpackage.j03;
import defpackage.yy5;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class FlashAvailabilityBufferUnderflowQuirk implements yy5 {
    public static final Set a;

    static {
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = "sprd".toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = "lemp".toLowerCase(locale);
        lowerCase2.getClass();
        j03 j03Var = new j03(lowerCase, lowerCase2);
        locale.getClass();
        String lowerCase3 = "sprd".toLowerCase(locale);
        lowerCase3.getClass();
        String lowerCase4 = "DM20C".toLowerCase(locale);
        lowerCase4.getClass();
        a = bt.K(new j03[]{j03Var, new j03(lowerCase3, lowerCase4)});
    }
}
