package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n68 {
    public static final f59 a;
    public static final g77 b;

    static {
        Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
        creator.getClass();
        a = c99.c("ParcelFileDescriptor", creator);
        g77 g77Var = new g77(px.i0);
        b = g77Var;
        creator.getClass();
        c99.c("AsrNamEncodingCachePfd", creator);
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }
}
