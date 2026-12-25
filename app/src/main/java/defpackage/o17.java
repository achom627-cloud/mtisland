package defpackage;

import android.util.Size;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o17 extends zm4 {
    public static boolean J() {
        return xc2.a().b(PixelJpegRSupportedQuirk.class) != null;
    }

    @Override // defpackage.zm4
    public final long A(int i, Size size) {
        size.getClass();
        if (i == 4101 && J()) {
            return 0L;
        }
        return super.A(i, size);
    }

    @Override // defpackage.zm4
    public final Size[] B(int i) {
        if (i == 4101 && J()) {
            return null;
        }
        return super.B(i);
    }

    @Override // defpackage.zm4
    public final Integer[] z() {
        Integer[] numArrZ = super.z();
        if (!J()) {
            return numArrZ;
        }
        if (numArrZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : numArrZ) {
            if (num.intValue() != 4101) {
                arrayList.add(num);
            }
        }
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }
}
