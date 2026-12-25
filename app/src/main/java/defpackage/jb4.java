package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.LocaleList;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jb4 {
    public final View a;
    public final fw3 b;
    public hb4 e;
    public rb7 f;
    public yt7 g;
    public Rect l;
    public final db4 m;
    public z83 c = new an3(29);
    public z83 d = new ib4(0);
    public ac7 h = new ac7("", ad7.b, 4);
    public qt3 i = qt3.g;
    public final ArrayList j = new ArrayList();
    public final m74 k = u8a.d(ya4.V, new nz2(17, this));

    public jb4(View view, ff ffVar, fw3 fw3Var) {
        this.a = view;
        this.b = fw3Var;
        this.m = new db4(ffVar, fw3Var);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5 A[PHI: r15
      0x00a5: PHI (r15v5 int) = (r15v0 int), (r15v4 int) binds: [B:36:0x00a3, B:48:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    public final v16 a(EditorInfo editorInfo) {
        int i;
        int i2;
        ac7 ac7Var = this.h;
        String str = ac7Var.a.V;
        long j = ac7Var.b;
        qt3 qt3Var = this.i;
        int i3 = qt3Var.e;
        int i4 = qt3Var.d;
        boolean z = qt3Var.a;
        int i5 = 3;
        if (i3 == 1) {
            i = z ? 6 : 0;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                ev2.r("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        kf4 kf4Var = qt3Var.f;
        if (oz3.d(kf4Var, kf4.W)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(ye1.r(kf4Var, 10));
            Iterator it = kf4Var.U.iterator();
            while (it.hasNext()) {
                arrayList.add(((jf4) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = i5;
        } else {
            i2 = 17;
            if (i4 != 5) {
                if (i4 == 6) {
                    i2 = 33;
                } else if (i4 == 7) {
                    i2 = 129;
                } else {
                    i5 = 18;
                    if (i4 == 8) {
                        i2 = i5;
                    } else if (i4 == 9) {
                        i2 = 8194;
                    } else if (i4 == 10) {
                        i2 = 145;
                    } else if (i4 == 11) {
                        i2 = 113;
                    } else if (i4 == 12) {
                        i2 = 97;
                    } else if (i4 == 13) {
                        i2 = 49;
                    } else if (i4 == 14) {
                        i2 = 65;
                    } else if (i4 == 15) {
                        i2 = 81;
                    } else if (i4 == 16) {
                        i2 = 177;
                    } else if (i4 == 17) {
                        i2 = 193;
                    } else if (i4 == 18) {
                        i2 = 4;
                    } else {
                        i2 = 20;
                        if (i4 != 19) {
                            if (i4 == 20) {
                                i2 = 36;
                            } else if (i4 == 21) {
                                i2 = 4098;
                            } else if (i4 == 22) {
                                i2 = 12290;
                            } else if (i4 == 23) {
                                i2 = 8210;
                            } else if (i4 == 24) {
                                i2 = 4114;
                            } else {
                                if (i4 != 25) {
                                    ev2.r("Invalid Keyboard Type");
                                    return null;
                                }
                                i2 = 12306;
                            }
                        }
                    }
                }
            }
        }
        editorInfo.inputType = i2;
        if (!z && (i2 & 15) == 1) {
            editorInfo.inputType = 131072 | i2;
            if (qt3Var.e == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        int i6 = editorInfo.inputType;
        if ((i6 & 15) == 1) {
            int i7 = qt3Var.b;
            if (i7 == 1) {
                editorInfo.inputType = i6 | 4096;
            } else if (i7 == 2) {
                editorInfo.inputType = i6 | 8192;
            } else if (i7 == 3) {
                editorInfo.inputType = i6 | 16384;
            }
            if (qt3Var.c) {
                editorInfo.inputType |= 32768;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                editorInfo.inputType |= 2097152;
            }
        }
        int i8 = ad7.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        editorInfo.setInitialSurroundingSubText(str, 0);
        editorInfo.imeOptions |= 33554432;
        if (!f37.a || i4 == 7 || i4 == 10 || i4 == 8 || i4 == 23 || i4 == 24 || i4 == 25) {
            nr9.a(editorInfo, false);
        } else {
            nr9.a(editorInfo, true);
            editorInfo.setSupportedHandwritingGestures(qz8.l(x3.j(), x3.A(), x3.x(), x3.z(), x3.B(), x3.C(), x3.D()));
            editorInfo.setSupportedHandwritingGesturePreviews(bt.K(new Class[]{x3.j(), x3.A(), x3.x(), x3.z()}));
        }
        eb4 eb4Var = fb4.a;
        if (iq2.d()) {
            iq2.a().i(editorInfo);
        }
        v16 v16Var = new v16(this.h, new o83(this), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(v16Var));
        return v16Var;
    }
}
