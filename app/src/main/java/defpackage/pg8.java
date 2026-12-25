package defpackage;

import android.os.Parcel;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pg8 implements Closeable {
    public Parcel U;

    public static pg8 g() {
        Parcel parcelObtain = Parcel.obtain();
        pg8 pg8Var = new pg8();
        pg8Var.U = parcelObtain;
        return pg8Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Parcel parcel = this.U;
        if (parcel != null) {
            parcel.recycle();
            this.U = null;
        }
    }

    public final Parcel h() {
        c89.k("get() after close()/release()", this.U != null);
        return this.U;
    }
}
