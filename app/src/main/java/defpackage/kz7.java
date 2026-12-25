package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz7 implements jz7 {
    public final ec2 b;

    public kz7() {
        this.b = Build.VERSION.SDK_INT >= 34 ? lo8.X : z09.W;
        qz8.d(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
