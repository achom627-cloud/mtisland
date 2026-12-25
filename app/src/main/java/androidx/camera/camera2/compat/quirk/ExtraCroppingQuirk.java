package androidx.camera.camera2.compat.quirk;

import android.util.Range;
import android.util.Size;
import defpackage.ch5;
import defpackage.qw9;
import defpackage.xl4;
import defpackage.y47;
import defpackage.yy5;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraCroppingQuirk implements yy5 {
    public static final LinkedHashMap a;

    static {
        ch5[] ch5VarArr = {new ch5("SM-T580", null), new ch5("SM-J710MN", new Range(21, 26)), new ch5("SM-A320FL", null), new ch5("SM-G570M", null), new ch5("SM-G610F", null), new ch5("SM-G610M", new Range(21, 26))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(xl4.d(6));
        xl4.g(linkedHashMap, ch5VarArr);
        a = linkedHashMap;
    }

    public static Size b(y47 y47Var) {
        if (!qw9.b()) {
            return null;
        }
        int iOrdinal = y47Var.ordinal();
        if (iOrdinal == 0) {
            return new Size(1920, 1080);
        }
        if (iOrdinal == 1) {
            return new Size(1280, 720);
        }
        if (iOrdinal != 2) {
            return null;
        }
        return new Size(3264, 1836);
    }
}
