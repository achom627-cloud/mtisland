package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j58 extends q28 implements p68 {
    public final boolean i() {
        Parcel parcelB = b(d(), 7);
        int i = rq8.a;
        boolean z = parcelB.readInt() != 0;
        parcelB.recycle();
        return z;
    }
}
