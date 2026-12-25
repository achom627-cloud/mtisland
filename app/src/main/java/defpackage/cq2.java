package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cq2 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public cq2(Context context) {
        boolean zD = g58.d(context.getTheme(), R.attr.elevationOverlayEnabled, false);
        int iG = k58.g(context, R.attr.elevationOverlayColor);
        int iG2 = k58.g(context, R.attr.elevationOverlayAccentColor);
        int iG3 = k58.g(context, R.attr.colorSurface);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zD;
        this.b = iG;
        this.c = iG2;
        this.d = iG3;
        this.e = f2;
    }
}
