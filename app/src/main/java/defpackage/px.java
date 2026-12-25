package defpackage;

import android.content.AttributionSource;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class px implements x83 {
    public static final px V = new px(0);
    public static final px W = new px(1);
    public static final px X = new px(2);
    public static final px Y = new px(3);
    public static final px Z = new px(4);
    public static final px a0 = new px(5);
    public static final px b0 = new px(6);
    public static final px c0 = new px(7);
    public static final px d0 = new px(8);
    public static final px e0 = new px(9);
    public static final px f0 = new px(10);
    public static final px g0 = new px(11);
    public static final px h0 = new px(12);
    public static final /* synthetic */ px i0 = new px(13);
    public final /* synthetic */ int U;

    public /* synthetic */ px(int i) {
        this.U = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return new ef1(hw4.b(1308617531));
            case 1:
                return Boolean.FALSE;
            case 2:
            case 3:
                return mm7Var;
            case 4:
                return new ef1(ef1.b);
            case 5:
                return new ef1(ef1.b);
            case 6:
                return null;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return mm7Var;
            default:
                f59 f59Var = n68.a;
                Parcelable.Creator creator = AttributionSource.CREATOR;
                creator.getClass();
                return c99.c("AttributionSource", creator);
        }
    }
}
