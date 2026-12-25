package defpackage;

import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yl5 implements ni3 {
    public final View a;

    public yl5(View view) {
        this.a = view;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0055  */
    public final void a(int i) {
        int i2 = 0;
        int i3 = 16;
        if (i != 16) {
            if (i == 6) {
                i3 = 6;
            } else {
                i3 = 13;
                if (i != 13) {
                    i3 = 23;
                    if (i != 23) {
                        i3 = 3;
                        if (i != 3) {
                            if (i == 0) {
                                i3 = 0;
                            } else {
                                i3 = 17;
                                if (i != 17) {
                                    i3 = 27;
                                    if (i != 27) {
                                        i3 = 26;
                                        if (i != 26) {
                                            i3 = 9;
                                            if (i != 9) {
                                                i3 = 22;
                                                if (i != 22) {
                                                    i3 = 21;
                                                    if (i != 21) {
                                                        i3 = 1;
                                                        if (i != 1) {
                                                            i3 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        WeakHashMap weakHashMap = vt7.a;
        if (i3 == -1) {
            i2 = -1;
        } else if (Build.VERSION.SDK_INT < 34) {
            switch (i3) {
                case 21:
                case 23:
                case 26:
                    i2 = 6;
                    break;
                case 22:
                case 24:
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    i2 = 4;
                    break;
                case 25:
                    break;
                default:
                    i2 = i3;
                    break;
            }
        } else {
            i2 = i3;
        }
        if (i2 == -1) {
            return;
        }
        this.a.performHapticFeedback(i2);
    }
}
