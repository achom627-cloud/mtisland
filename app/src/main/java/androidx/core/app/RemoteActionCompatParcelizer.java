package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.vs7;
import defpackage.ws7;
import defpackage.xs7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(vs7 vs7Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        xs7 xs7VarH = remoteActionCompat.a;
        boolean z = true;
        if (vs7Var.e(1)) {
            xs7VarH = vs7Var.h();
        }
        remoteActionCompat.a = (IconCompat) xs7VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (vs7Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ws7) vs7Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (vs7Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ws7) vs7Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) vs7Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (vs7Var.e(5)) {
            z2 = ((ws7) vs7Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!vs7Var.e(6)) {
            z = z3;
        } else if (((ws7) vs7Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, vs7 vs7Var) {
        vs7Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        vs7Var.i(1);
        vs7Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        vs7Var.i(2);
        Parcel parcel = ((ws7) vs7Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        vs7Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        vs7Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        vs7Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        vs7Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
