package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.MediaCodec;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.pryshedko.mtisland.R;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ro3 implements eq7, dc1, jb5, n08, cc0, zo1, wq1, lv5, sc1, zi1 {
    public static final b30 V = new b30(-1.0f, -1.0f);
    public static final b30 W = new b30(0.0f, -1.0f);
    public static final b30 X = new b30(1.0f, -1.0f);
    public static final b30 Y = new b30(-1.0f, 0.0f);
    public static final b30 Z = new b30(0.0f, 0.0f);
    public static final b30 a0 = new b30(1.0f, 0.0f);
    public static final b30 b0 = new b30(-1.0f, 1.0f);
    public static final b30 c0 = new b30(0.0f, 1.0f);
    public static final b30 d0 = new b30(1.0f, 1.0f);
    public static final a30 e0 = new a30(-1.0f);
    public static final a30 f0 = new a30(0.0f);
    public static final a30 g0 = new a30(1.0f);
    public static final z20 h0 = new z20(-1.0f);
    public static final z20 i0 = new z20(0.0f);
    public static final z20 j0 = new z20(1.0f);
    public static final nd k0 = new nd(0);
    public static final nd l0 = new nd(1);
    public static final nd m0 = new nd(2);
    public static final ro3 n0 = new ro3(3);
    public static final ro3 o0 = new ro3(5);
    public static final ro3 p0 = new ro3(6);
    public static final b66 q0 = new b66(10);
    public static final b66 r0 = new b66(11);
    public static final b66 s0 = new b66(12);
    public static final b66 t0 = new b66(13);
    public static final b66 u0 = new b66(17);
    public static final b66 v0 = new b66(18);
    public static final /* synthetic */ ro3 w0 = new ro3(9);
    public static final /* synthetic */ ro3 x0 = new ro3(28);
    public static final /* synthetic */ ro3 y0 = new ro3(29);
    public final /* synthetic */ int U;

    public /* synthetic */ ro3(int i) {
        this.U = i;
    }

    public static c40 c(byte[][] bArr, int i) {
        int i2 = i * 2;
        int length = bArr[0].length + i2;
        int length2 = bArr.length + i2;
        c40 c40Var = new c40(length, length2);
        int[] iArr = c40Var.X;
        int length3 = iArr.length;
        for (int i3 = 0; i3 < length3; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (length2 - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    c40Var.b(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return c40Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pf d(Surface surface, Integer num, fa6 fa6Var, te5 te5Var, se5 se5Var, ue5 ue5Var, List list, Size size, boolean z, int i, String str, int i2) {
        Class cls;
        OutputConfiguration outputConfiguration;
        Surface outputConfiguration2 = surface;
        fa6 fa6Var2 = fa6.Z;
        Integer num2 = (i2 & 2) != 0 ? null : num;
        fa6 fa6Var3 = (i2 & 4) != 0 ? fa6Var2 : fa6Var;
        boolean z2 = (i2 & 512) != 0 ? false : z;
        int i3 = (i2 & 1024) != 0 ? -1 : i;
        fa6Var3.getClass();
        if (fa6Var3 == fa6.c0 && Build.VERSION.SDK_INT >= 35) {
            if (num2 == null) {
                ev2.r("Required value was null.");
                return null;
            }
            if (size == null) {
                ev2.r("Required value was null.");
                return null;
            }
            outputConfiguration = zm.g(num2.intValue(), size);
        } else if (fa6Var3 != fa6Var2) {
            if (size == null) {
                ev2.r("Size must defined when creating a deferred OutputConfiguration.");
                return null;
            }
            if (fa6Var3 == fa6.b0) {
                cls = SurfaceTexture.class;
            } else if (fa6Var3 == fa6.a0) {
                cls = SurfaceHolder.class;
            } else if (fa6Var3 != fa6.d0) {
                if (fa6Var3 != fa6.e0) {
                    e83.z(fa6Var3, "Unsupported OutputType: ");
                    return null;
                }
                if (Build.VERSION.SDK_INT < 35) {
                    ev2.r("OutputType.MEDIA_RECORDER requires API 35 or higher.");
                    return null;
                }
                cls = MediaRecorder.class;
            } else {
                if (Build.VERSION.SDK_INT < 35) {
                    ev2.r("OutputType.MEDIA_CODEC requires API 35 or higher.");
                    return null;
                }
                cls = MediaCodec.class;
            }
            outputConfiguration = new OutputConfiguration(size, cls);
        } else {
            if (outputConfiguration2 == 0) {
                ev2.r("non-null surface!");
                return null;
            }
            try {
                outputConfiguration2 = i3 != -1 ? new OutputConfiguration(i3, outputConfiguration2) : new OutputConfiguration(outputConfiguration2);
                outputConfiguration = outputConfiguration2;
            } catch (Throwable th) {
                Log.w("CXCP", "Failed to create an OutputConfiguration for " + outputConfiguration2 + '!', th);
                return null;
            }
        }
        if (z2) {
            outputConfiguration.enableSurfaceSharing();
        }
        if (str != null) {
            outputConfiguration.setPhysicalCameraId(str);
        }
        if (te5Var != null) {
            int i4 = te5Var.a;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 33) {
                outputConfiguration.setMirrorMode(i4);
            } else if (i4 != 0) {
                StringBuilder sbO = hi0.o(i5, "Cannot set mirrorMode to a non-default value on API ", ". This may result in unexpected behavior. Requested ");
                sbO.append((Object) te5.a(i4));
                Log.w("CXCP", sbO.toString());
            }
        }
        if (se5Var != null) {
            long j = se5Var.a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33) {
                outputConfiguration.setDynamicRangeProfile(j);
            } else if (j != 1) {
                StringBuilder sbO2 = hi0.o(i6, "Cannot set dynamicRangeProfile to a non-default value on API ", ". This may result in unexpected behavior. Requested ");
                sbO2.append((Object) se5.a(j));
                Log.w("CXCP", sbO2.toString());
            }
        }
        if (ue5Var != null && Build.VERSION.SDK_INT >= 33) {
            outputConfiguration.setStreamUseCase(ue5Var.a);
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw uq1.h(it);
            }
        }
        outputConfiguration.getMaxSharedSurfaceCount();
        return new pf(outputConfiguration);
    }

    public static eh6 f() {
        return new eh6(R.string.capsule_entry_animation, 0, R.string.capsule_entry_animation, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.capsule_effect_no), 8), new dh6(1, R.drawable.ic_capsule_effect_sprinkles, Integer.valueOf(R.string.capsule_effect_sprinkles), 8), new dh6(2, R.drawable.ic_capsule_effect_radar, Integer.valueOf(R.string.capsule_effect_radar), 8), new dh6(3, R.drawable.ic_capsule_effect_wavy, Integer.valueOf(R.string.capsule_effect_wavy), 8), new dh6(4, R.drawable.ic_capsule_effect_halo, Integer.valueOf(R.string.capsule_effect_halo), 8), new dh6(5, R.drawable.ic_capsule_effect_pixels, Integer.valueOf(R.string.capsule_effect_pixels), 8), new dh6(6, R.drawable.ic_capsule_effect_glyph, Integer.valueOf(R.string.capsule_effect_glyph), 8), new dh6(7, R.drawable.ic_capsule_effect_vice, Integer.valueOf(R.string.capsule_effect_vice), 8), new dh6(8, R.drawable.ic_capsule_effect_gemini, Integer.valueOf(R.string.capsule_effect_gemini), 8), new dh6(9, R.drawable.ic_capsule_effect_halftone, Integer.valueOf(R.string.capsule_effect_halftone), 8), new dh6(10, R.drawable.ic_capsule_effect_outline, Integer.valueOf(R.string.capsule_effect_outline), 8)));
    }

    public static eh6 g(boolean z) {
        return new eh6(z ? R.string.text_effect : R.string.icon_effect, 0, R.string.icon_effect, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.effect_default), 8), new dh6(1, R.drawable.ic_effect2_glass, Integer.valueOf(R.string.effect_glass), 8), new dh6(2, R.drawable.ic_effect2_light_glass, Integer.valueOf(R.string.effect_light_glass), 8), new dh6(3, R.drawable.ic_effect2_color_shift, Integer.valueOf(R.string.effect_color_shift), 8), new dh6(4, R.drawable.ic_effect2_hologram, Integer.valueOf(R.string.effect_hologram), 8), new dh6(5, R.drawable.ic_effect2_sprinkles, Integer.valueOf(R.string.effect_sprinkles), 8), new dh6(6, R.drawable.ic_effect2_dither, Integer.valueOf(R.string.effect_dither), 8), new dh6(7, R.drawable.ic_effect2_pixelate, Integer.valueOf(R.string.effect_pixelate), 8), new dh6(8, R.drawable.ic_effect2_glow, Integer.valueOf(R.string.effect_glow), 8), new dh6(9, R.drawable.ic_effect2_vice, Integer.valueOf(R.string.effect_vice), 8)));
    }

    public static eh6 h(boolean z) {
        List<dh6> listL = qz8.l(new dh6(0, R.drawable.ic_gesture_action, Integer.valueOf(R.string.app_settings_scroll_top_long_press_title), 8), new dh6(24, R.drawable.ic_note_list, Integer.valueOf(R.string.gesture_action_capsule_notes_tile), 8), new dh6(5, R.drawable.ic_screenshot, Integer.valueOf(R.string.add_slider_toggle_screenshot), 8), new dh6(4, R.drawable.ic_android_medium, Integer.valueOf(R.string.launch_application), 8), new dh6(3, R.drawable.ic_flashlight_on, Integer.valueOf(R.string.card_type_flashlight), 8), new dh6(20, R.drawable.ic_cards, Integer.valueOf(R.string.cards_test_title), 8), new dh6(23, R.drawable.ic_multiple_cards, Integer.valueOf(R.string.gesture_action_multiple_cards), 8), new dh6(21, R.drawable.ic_app_search, Integer.valueOf(R.string.gesture_action_app_search), 8), new dh6(16, R.drawable.ic_widget, Integer.valueOf(R.string.action_widget), 8), new dh6(22, R.drawable.ic_make_call, Integer.valueOf(R.string.gesture_make_call), 8), new dh6(13, R.drawable.ic_send_rounded, Integer.valueOf(R.string.app_settings_gesture_broadcast_intent), 8), new dh6(17, R.drawable.ic_qr_code, Integer.valueOf(R.string.gesture_qr_code_title), 8), new dh6(15, R.drawable.ic_player, Integer.valueOf(R.string.gesture_media_action), 8), new dh6(18, R.drawable.ic_accessibility, Integer.valueOf(R.string.gesture_action_accessibility), 8), new dh6(14, R.drawable.ic_chatgpt, Integer.valueOf(R.string.gesture_action_gpt_assistant), 8), new dh6(1, R.drawable.ic_brightness_auto, Integer.valueOf(R.string.add_slider_toggle_type_automatic_brightness), 8), new dh6(2, R.drawable.ic_volume_outline, Integer.valueOf(R.string.add_slider_toggle_type_volume_mode), 8), new dh6(11, R.drawable.ic_lock, Integer.valueOf(R.string.add_slider_toggle_lock_screen), 8), new dh6(19, R.drawable.ic_outlined_settings, Integer.valueOf(R.string.gesture_system_settings), 8));
        if (!z) {
            for (dh6 dh6Var : listL) {
                if (gn1.f.contains(Integer.valueOf(dh6Var.a))) {
                    dh6Var.d = true;
                }
            }
        }
        return new eh6(R.string.press_gesture_type, 0, R.string.press_gesture_type, listL);
    }

    public static eh6 i() {
        int i;
        int i2;
        g77 g77Var = k21.h1;
        int iOrdinal = v90.a().f.ordinal();
        pd4 pd4VarG = qz8.g();
        ft2 ft2Var = cv6.f0;
        ft2Var.getClass();
        int i3 = 0;
        i0 i0Var = new i0(i3, ft2Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                qz8.q();
                throw null;
            }
            cv6 cv6Var = (cv6) next;
            switch (cv6Var.ordinal()) {
                case 0:
                    i = R.drawable.ic_toggle_type_none;
                    break;
                case 1:
                    i = R.drawable.ic_brightness_auto;
                    break;
                case 2:
                    i = R.drawable.ic_volume_outline;
                    break;
                case 3:
                    i = R.drawable.ic_flashlight_on;
                    break;
                case 4:
                    i = R.drawable.ic_screenshot;
                    break;
                case 5:
                    i = R.drawable.ic_wifi;
                    break;
                case 6:
                    i = R.drawable.ic_network;
                    break;
                case 7:
                    i = R.drawable.ic_volume;
                    break;
                case 8:
                    i = R.drawable.ic_lock;
                    break;
                case 9:
                    i = R.drawable.ic_location;
                    break;
                default:
                    ev2.m();
                    return null;
            }
            switch (cv6Var.ordinal()) {
                case 0:
                    i2 = R.string.add_slider_toggle_type_none;
                    break;
                case 1:
                    i2 = R.string.add_slider_toggle_type_automatic_brightness;
                    break;
                case 2:
                    i2 = R.string.add_slider_toggle_type_volume_mode;
                    break;
                case 3:
                    i2 = R.string.card_type_flashlight;
                    break;
                case 4:
                    i2 = R.string.add_slider_toggle_screenshot;
                    break;
                case 5:
                    i2 = R.string.add_slider_toggle_wifi_screen;
                    break;
                case 6:
                    i2 = R.string.add_slider_toggle_internet_screen;
                    break;
                case 7:
                    i2 = R.string.add_slider_toggle_volume_screen;
                    break;
                case 8:
                    i2 = R.string.add_slider_toggle_lock_screen;
                    break;
                case 9:
                    i2 = R.string.location_settings_screen;
                    break;
                default:
                    ev2.m();
                    return null;
            }
            pd4VarG.add(new dh6(i3, i, Integer.valueOf(i2), 8));
            i3 = i4;
        }
        return new eh6(R.string.add_slider_toggle_type, iOrdinal, R.string.add_slider_toggle_type, qz8.f(pd4VarG));
    }

    public static byte[][] k(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    @Override // defpackage.cc0
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.sc1
    public long b() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.zo1
    public long e(long j, long j2) {
        float fA = d59.a(j, j2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        int i = pb6.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.zi1
    public Object j(d66 d66Var) {
        switch (this.U) {
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                vb1 vb1Var = new vb1();
                ReferenceQueue referenceQueue = vb1Var.a;
                Set set = vb1Var.b;
                set.add(new c48(vb1Var, referenceQueue, set));
                Thread thread = new Thread(new ca3(23, referenceQueue, set), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return vb1Var;
            default:
                return new hu4(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:153:0x029f  */
    /* JADX WARN: Code duplicated, block: B:189:0x039e A[LOOP:14: B:188:0x039c->B:189:0x039e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:235:0x0482  */
    @Override // defpackage.n08
    public c40 l(int i, int i2, uz uzVar, String str) throws k30 {
        int i3;
        int i4;
        b40 b40VarE;
        int i5;
        int[] iArr;
        int i6;
        char c;
        char c2;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int[][] iArr2;
        int i11;
        int[][] iArr3;
        int i12;
        int i13;
        int i14;
        int i15;
        byte[] bytes;
        char cA;
        int i16;
        char cA2;
        byte b = 255;
        int[] iArr4 = null;
        switch (this.U) {
            case 11:
                int i17 = 3;
                if (uzVar != uz.U) {
                    e83.y(uzVar, "Can only encode AZTEC, but got ");
                    return null;
                }
                byte[] bytes2 = str.getBytes(StandardCharsets.ISO_8859_1);
                List<nz6> listSingletonList = Collections.singletonList(nz6.f);
                int i18 = 0;
                while (i18 < bytes2.length) {
                    int i19 = i18 + 1;
                    byte b2 = i19 < bytes2.length ? bytes2[i19] : (byte) 0;
                    byte b3 = bytes2[i18];
                    if (b3 != 13) {
                        if (b3 != 44) {
                            if (b3 != 46) {
                                if (b3 == 58 && b2 == 32) {
                                    i6 = 5;
                                } else {
                                    i6 = 0;
                                }
                            } else if (b2 == 32) {
                                i6 = i17;
                            } else {
                                i6 = 0;
                            }
                        } else if (b2 == 32) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                    } else if (b2 == 10) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    if (i6 > 0) {
                        LinkedList linkedList = new LinkedList();
                        for (nz6 nz6Var : listSingletonList) {
                            nz6 nz6VarB = nz6Var.b(i18);
                            linkedList.add(nz6VarB.d(4, i6));
                            if (nz6Var.a != 4) {
                                linkedList.add(nz6VarB.e(4, i6));
                            }
                            if (i6 == i17 || i6 == 4) {
                                linkedList.add(nz6VarB.d(2, 16 - i6).d(2, 1));
                            }
                            if (nz6Var.c > 0) {
                                linkedList.add(nz6Var.a(i18).a(i19));
                            }
                            i17 = 3;
                        }
                        listSingletonList = vj3.a(linkedList);
                        i18 = i19;
                    } else {
                        LinkedList linkedList2 = new LinkedList();
                        for (nz6 nz6Var2 : listSingletonList) {
                            char c3 = (char) (bytes2[i18] & b);
                            int[][] iArr5 = vj3.c;
                            int i20 = nz6Var2.a;
                            boolean z2 = iArr5[i20][c3] > 0;
                            nz6 nz6VarB2 = null;
                            for (int i21 = 0; i21 <= 4; i21++) {
                                int i22 = iArr5[i21][c3];
                                if (i22 > 0) {
                                    if (nz6VarB2 == null) {
                                        nz6VarB2 = nz6Var2.b(i18);
                                    }
                                    if (!z2 || i21 == i20 || i21 == 2) {
                                        linkedList2.add(nz6VarB2.d(i21, i22));
                                    }
                                    if (!z2 && vj3.d[i20][i21] >= 0) {
                                        linkedList2.add(nz6VarB2.e(i21, i22));
                                    }
                                }
                            }
                            if (nz6Var2.c > 0 || iArr5[i20][c3] == 0) {
                                linkedList2.add(nz6Var2.a(i18));
                            }
                            b = 255;
                        }
                        listSingletonList = vj3.a(linkedList2);
                    }
                    i18++;
                    b = 255;
                    i17 = 3;
                }
                nz6 nz6Var3 = (nz6) Collections.min(listSingletonList, new e53(23));
                nz6Var3.getClass();
                ArrayList arrayList = new ArrayList();
                for (cg7 cg7Var = nz6Var3.b(bytes2.length).b; cg7Var != null; cg7Var = cg7Var.a) {
                    arrayList.add(cg7Var);
                }
                b40 b40Var = new b40();
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((cg7) arrayList.get(size)).a(b40Var, bytes2);
                }
                int i23 = b40Var.V;
                int i24 = ((i23 * 33) / 100) + 11;
                int i25 = i23 + i24;
                b40 b40Var2 = null;
                int i26 = 0;
                int i27 = 0;
                while (i27 <= 32) {
                    boolean z3 = i27 <= 3;
                    int i28 = z3 ? i27 + 1 : i27;
                    int i29 = ((i28 * 16) + (z3 ? 88 : 112)) * i28;
                    if (i25 > i29) {
                        i3 = i25;
                    } else {
                        int[] iArr6 = j79.a;
                        if (b40Var2 == null || i26 != iArr6[i28]) {
                            i26 = iArr6[i28];
                            b40Var2 = new b40();
                            int i30 = b40Var.V;
                            int i31 = (1 << i26) - 2;
                            int i32 = 0;
                            while (i32 < i30) {
                                int i33 = 0;
                                int i34 = 0;
                                while (i34 < i26) {
                                    int i35 = i25;
                                    int i36 = i32 + i34;
                                    if (i36 >= i30 || b40Var.d(i36)) {
                                        i33 = (1 << ((i26 - 1) - i34)) | i33;
                                    }
                                    i34++;
                                    i25 = i35;
                                }
                                int i37 = i25;
                                int i38 = i33 & i31;
                                if (i38 == i31) {
                                    b40Var2.b(i38, i26);
                                } else {
                                    if (i38 == 0) {
                                        b40Var2.b(i33 | 1, i26);
                                    } else {
                                        b40Var2.b(i33, i26);
                                    }
                                    i32 += i26;
                                    i25 = i37;
                                }
                                i32--;
                                i32 += i26;
                                i25 = i37;
                            }
                        }
                        i3 = i25;
                        int i39 = i29 - (i29 % i26);
                        if ((!z3 || b40Var2.V <= i26 * 64) && b40Var2.V + i24 <= i39) {
                            b40 b40VarE2 = j79.e(b40Var2, i29, i26);
                            int i40 = b40Var2.V / i26;
                            b40 b40Var3 = new b40();
                            if (z3) {
                                b40Var3.b(i28 - 1, 2);
                                b40Var3.b(i40 - 1, 6);
                                b40VarE = j79.e(b40Var3, 28, 4);
                                i4 = 11;
                            } else {
                                b40Var3.b(i28 - 1, 5);
                                i4 = 11;
                                b40Var3.b(i40 - 1, 11);
                                b40VarE = j79.e(b40Var3, 40, 4);
                            }
                            if (!z3) {
                                i4 = 14;
                            }
                            int i41 = (i28 * 4) + i4;
                            int[] iArr7 = new int[i41];
                            if (z3) {
                                for (int i42 = 0; i42 < i41; i42++) {
                                    iArr7[i42] = i42;
                                }
                                i5 = i41;
                            } else {
                                int i43 = i41 / 2;
                                i5 = (((i43 - 1) / 15) * 2) + i41 + 1;
                                int i44 = i5 / 2;
                                for (int i45 = 0; i45 < i43; i45++) {
                                    int i46 = (i45 / 15) + i45;
                                    iArr7[(i43 - i45) - 1] = (i44 - i46) - 1;
                                    iArr7[i43 + i45] = i46 + i44 + 1;
                                }
                            }
                            c40 c40Var = new c40(i5, i5);
                            int i47 = 0;
                            for (int i48 = 0; i48 < i28; i48++) {
                                int i49 = ((i28 - i48) * 4) + (z3 ? 9 : 12);
                                int i50 = 0;
                                while (i50 < i49) {
                                    int i51 = i50 * 2;
                                    int i52 = i41;
                                    int i53 = 0;
                                    while (i53 < 2) {
                                        if (b40VarE2.d(i47 + i51 + i53)) {
                                            int i54 = i48 * 2;
                                            iArr = iArr7;
                                            c40Var.b(iArr7[i54 + i53], iArr[i54 + i50]);
                                        } else {
                                            iArr = iArr7;
                                        }
                                        if (b40VarE2.d((i49 * 2) + i47 + i51 + i53)) {
                                            int i55 = i48 * 2;
                                            c40Var.b(iArr[i55 + i50], iArr[((i52 - 1) - i55) - i53]);
                                        }
                                        if (b40VarE2.d((i49 * 4) + i47 + i51 + i53)) {
                                            int i56 = (i52 - 1) - (i48 * 2);
                                            c40Var.b(iArr[i56 - i53], iArr[i56 - i50]);
                                        }
                                        if (b40VarE2.d((i49 * 6) + i47 + i51 + i53)) {
                                            int i57 = i48 * 2;
                                            c40Var.b(iArr[((i52 - 1) - i57) - i50], iArr[i57 + i53]);
                                        }
                                        i53++;
                                        iArr7 = iArr;
                                    }
                                    i50++;
                                    i41 = i52;
                                }
                                i47 += i49 * 8;
                            }
                            int i58 = i41;
                            int i59 = i5 / 2;
                            if (z3) {
                                for (int i60 = 0; i60 < 7; i60++) {
                                    int i61 = (i59 - 3) + i60;
                                    if (b40VarE.d(i60)) {
                                        c40Var.b(i61, i59 - 5);
                                    }
                                    if (b40VarE.d(i60 + 7)) {
                                        c40Var.b(i59 + 5, i61);
                                    }
                                    if (b40VarE.d(20 - i60)) {
                                        c40Var.b(i61, i59 + 5);
                                    }
                                    if (b40VarE.d(27 - i60)) {
                                        c40Var.b(i59 - 5, i61);
                                    }
                                }
                            } else {
                                for (int i62 = 0; i62 < 10; i62++) {
                                    int i63 = (i62 / 5) + (i59 - 5) + i62;
                                    if (b40VarE.d(i62)) {
                                        c40Var.b(i63, i59 - 7);
                                    }
                                    if (b40VarE.d(i62 + 10)) {
                                        c40Var.b(i59 + 7, i63);
                                    }
                                    if (b40VarE.d(29 - i62)) {
                                        c40Var.b(i63, i59 + 7);
                                    }
                                    if (b40VarE.d(39 - i62)) {
                                        c40Var.b(i59 - 7, i63);
                                    }
                                }
                            }
                            if (z3) {
                                j79.d(c40Var, i59, 5);
                            } else {
                                j79.d(c40Var, i59, 7);
                                int i64 = 0;
                                int i65 = 0;
                                while (i64 < (i58 / 2) - 1) {
                                    for (int i66 = i59 & 1; i66 < i5; i66 += 2) {
                                        int i67 = i59 - i65;
                                        c40Var.b(i67, i66);
                                        int i68 = i59 + i65;
                                        c40Var.b(i68, i66);
                                        c40Var.b(i66, i67);
                                        c40Var.b(i66, i68);
                                    }
                                    i64 += 15;
                                    i65 += 16;
                                }
                            }
                            int i69 = c40Var.U;
                            int i70 = c40Var.V;
                            int iMax = Math.max(i, i69);
                            int iMax2 = Math.max(i2, i70);
                            int iMin = Math.min(iMax / i69, iMax2 / i70);
                            int i71 = (iMax - (i69 * iMin)) / 2;
                            int i72 = (iMax2 - (i70 * iMin)) / 2;
                            c40 c40Var2 = new c40(iMax, iMax2);
                            int i73 = 0;
                            while (i73 < i70) {
                                int i74 = i71;
                                int i75 = 0;
                                while (i75 < i69) {
                                    if (c40Var.a(i75, i73)) {
                                        c40Var2.c(i74, i72, iMin, iMin);
                                    }
                                    i75++;
                                    i74 += iMin;
                                }
                                i73++;
                                i72 += iMin;
                            }
                            return c40Var2;
                        }
                    }
                    i27++;
                    i25 = i3;
                }
                ev2.o("Data too large for an Aztec code");
                return null;
            default:
                if (uzVar != uz.d0) {
                    e83.y(uzVar, "Can only encode PDF_417, but got ");
                    return null;
                }
                int i76 = 1 << (2 + 1);
                Charset charset = rf5.e;
                if (str.isEmpty()) {
                    throw new k30("Empty message not allowed");
                }
                for (int i77 = 0; i77 < str.length(); i77++) {
                    if (str.charAt(i77) > 255) {
                        throw new k30("Non-encodable character detected: " + str.charAt(i77) + " (Unicode: " + ((int) str.charAt(i77)) + ") at position #" + i77 + " - Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                    }
                }
                StringBuilder sb = new StringBuilder(str.length());
                nn1 nn1Var = new nn1(2);
                nn1Var.V = str;
                int iE = nn1Var.e();
                int iD = uq1.D(1);
                if (iD == 1) {
                    rf5.c(nn1Var, 0, iE, sb, 0);
                } else if (iD == 2) {
                    byte[] bytes3 = nn1Var.toString().getBytes(charset);
                    rf5.a(bytes3, bytes3.length, 1, sb);
                } else if (iD != 3) {
                    int i78 = 0;
                    int i79 = 0;
                    int i80 = 0;
                    while (i78 < iE) {
                        while (i78 < iE && nn1Var.d(i78)) {
                            rf5.d(nn1Var.c(i78), sb);
                            i78++;
                        }
                        if (i78 < iE) {
                            int iE2 = nn1Var.e();
                            if (i78 < iE2) {
                                int i81 = i78;
                                int i82 = 0;
                                while (i81 < iE2 && !nn1Var.d(i81)) {
                                    int i83 = iE2;
                                    char cA3 = nn1Var.a(i81);
                                    if (cA3 < '0' || cA3 > '9') {
                                        i12 = i82;
                                    } else {
                                        i82++;
                                        i81++;
                                        iE2 = i83;
                                    }
                                }
                                i12 = i82;
                            } else {
                                i12 = 0;
                            }
                            char c4 = '\r';
                            if (i12 >= 13) {
                                sb.append((char) 902);
                                rf5.b(nn1Var, i78, i12, sb);
                                i78 += i12;
                                i79 = 2;
                                i80 = 0;
                            } else {
                                int iE3 = nn1Var.e();
                                int i84 = i78;
                                while (true) {
                                    if (i84 < iE3) {
                                        int i85 = 0;
                                        while (true) {
                                            if (i85 < c4) {
                                                if (i84 >= iE3 || nn1Var.d(i84)) {
                                                    iE3 = iE3;
                                                } else {
                                                    char cA4 = nn1Var.a(i84);
                                                    iE3 = iE3;
                                                    if (cA4 >= '0' && cA4 <= '9') {
                                                        i85++;
                                                        i84++;
                                                        iE3 = iE3;
                                                        c4 = '\r';
                                                    }
                                                }
                                                c4 = '\r';
                                            } else {
                                                iE3 = iE3;
                                            }
                                        }
                                        if (i85 >= c4) {
                                            i13 = (i84 - i78) - i85;
                                        } else if (i85 <= 0) {
                                            if (!nn1Var.d(i84) && ((cA2 = nn1Var.a(i84)) == '\t' || cA2 == '\n' || cA2 == c4 || (cA2 >= ' ' && cA2 <= '~'))) {
                                                i84++;
                                                c4 = '\r';
                                            }
                                        }
                                    }
                                    i13 = i84 - i78;
                                }
                                if (i13 >= 5 || i12 == iE) {
                                    if (i79 != 0) {
                                        sb.append((char) 900);
                                        i14 = 0;
                                        i79 = 0;
                                    } else {
                                        i14 = i80;
                                    }
                                    int iC = rf5.c(nn1Var, i78, i13, sb, i14);
                                    i78 += i13;
                                    i80 = iC;
                                } else {
                                    CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
                                    int iE4 = nn1Var.e();
                                    for (int i86 = i78; i86 < iE4; i86++) {
                                        int i87 = i86;
                                        int i88 = 0;
                                        while (true) {
                                            if (i88 < 13 && !nn1Var.d(i87) && (cA = nn1Var.a(i87)) >= '0') {
                                                if (cA <= '9' && (i16 = i86 + (i88 = i88 + 1)) < iE4) {
                                                    i87 = i16;
                                                }
                                            }
                                        }
                                        if (i88 >= 13) {
                                            i15 = i86 - i78;
                                            if (i15 == 0) {
                                                i15 = 1;
                                            }
                                            bytes = nn1Var.f(i78, i78 + i15).toString().getBytes(charset);
                                            if (((bytes == null || i15 != 1) && (bytes == null || bytes.length != 1)) || i79 != 0) {
                                                rf5.a(bytes, bytes.length, i79, sb);
                                                i79 = 1;
                                                i80 = 0;
                                            } else {
                                                rf5.a(bytes, 1, 0, sb);
                                            }
                                            i78 += i15;
                                        } else {
                                            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(nn1Var.a(i86))) {
                                                char cA5 = nn1Var.a(i86);
                                                throw new k30("Non-encodable character detected: " + cA5 + " (Unicode: " + ((int) cA5) + ')');
                                            }
                                        }
                                    }
                                    i15 = i86 - i78;
                                    if (i15 == 0) {
                                        i15 = 1;
                                    }
                                    bytes = nn1Var.f(i78, i78 + i15).toString().getBytes(charset);
                                    if (bytes == null) {
                                    }
                                    rf5.a(bytes, bytes.length, i79, sb);
                                    i79 = 1;
                                    i80 = 0;
                                    i78 += i15;
                                }
                            }
                        }
                    }
                } else {
                    sb.append((char) 902);
                    rf5.b(nn1Var, 0, iE, sb);
                }
                String string = sb.toString();
                int length = string.length();
                float f = 0.0f;
                int i89 = 2;
                int i90 = 2;
                while (true) {
                    if (i89 <= 30) {
                        int i91 = length + 1 + i76;
                        int i92 = i91 / i89;
                        int i93 = i92 + 1;
                        if (i89 * i93 < i91 + i89) {
                            i92 = i93;
                        }
                        if (i92 >= 2) {
                            if (i92 <= 30) {
                                float f2 = (((i89 * 17) + 69) * 0.357f) / (i92 * 2.0f);
                                if (iArr4 == null || Math.abs(f2 - 3.0f) <= Math.abs(f - 3.0f)) {
                                    f = f2;
                                    iArr4 = new int[]{i89, i92};
                                }
                            }
                            i90 = i89;
                            i89++;
                        }
                    } else {
                        i89 = i90;
                    }
                }
                if (iArr4 == null) {
                    int i94 = length + 1 + i76;
                    int i95 = i94 / i89;
                    int i96 = i95 + 1;
                    if (i89 * i96 < i94 + i89) {
                        i95 = i96;
                    }
                    if (i95 < 2) {
                        c = 0;
                        c2 = 1;
                        iArr4 = new int[]{2, 2};
                    } else {
                        c = 0;
                        c2 = 1;
                    }
                } else {
                    c = 0;
                    c2 = 1;
                }
                if (iArr4 == null) {
                    throw new k30("Unable to fit message in columns");
                }
                int i97 = iArr4[c];
                int i98 = iArr4[c2];
                int i99 = (i97 * i98) - i76;
                int i100 = i99 > length + 1 ? (i99 - length) - 1 : 0;
                if (length + i76 + 1 > 929) {
                    throw new k30("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                }
                int i101 = length + i100 + 1;
                StringBuilder sb2 = new StringBuilder(i101);
                sb2.append((char) i101);
                sb2.append(string);
                for (int i102 = 0; i102 < i100; i102++) {
                    sb2.append((char) 900);
                }
                String string2 = sb2.toString();
                char[] cArr = new char[i76];
                int length2 = string2.length();
                for (int i103 = 0; i103 < length2; i103++) {
                    int i104 = i76 - 1;
                    int iCharAt = (string2.charAt(i103) + cArr[i104]) % 929;
                    while (true) {
                        iArr3 = we9.a;
                        if (i104 >= 1) {
                            cArr[i104] = (char) ((cArr[i104 - 1] + (929 - ((iArr3[2][i104] * iCharAt) % 929))) % 929);
                            i104--;
                        }
                    }
                    cArr[0] = (char) ((929 - ((iCharAt * iArr3[2][0]) % 929)) % 929);
                }
                StringBuilder sb3 = new StringBuilder(i76);
                for (int i105 = i76 - 1; i105 >= 0; i105--) {
                    char c5 = cArr[i105];
                    if (c5 != 0) {
                        cArr[i105] = (char) (929 - c5);
                    }
                    sb3.append(cArr[i105]);
                }
                String string3 = sb3.toString();
                vz vzVar = new vz(i98, i97);
                String strConcat = string2.concat(string3);
                int i106 = 0;
                for (int i107 = 0; i107 < i98; i107++) {
                    int i108 = i107 % 3;
                    vzVar.b++;
                    te9.a(130728, 17, vzVar.c());
                    if (i108 == 0) {
                        i9 = (i107 / 3) * 30;
                        i7 = ((i98 - 1) / 3) + i9;
                        i10 = i97 - 1;
                    } else {
                        if (i108 == 1) {
                            i9 = (i107 / 3) * 30;
                            int i109 = i98 - 1;
                            i7 = (2 * 3) + i9 + (i109 % 3);
                            i10 = i109 / 3;
                        } else {
                            int i110 = (i107 / 3) * 30;
                            i7 = (i97 - 1) + i110;
                            i8 = (2 * 3) + i110 + ((i98 - 1) % 3);
                        }
                        iArr2 = te9.a;
                        te9.a(iArr2[i108][i7], 17, vzVar.c());
                        for (i11 = 0; i11 < i97; i11++) {
                            te9.a(iArr2[i108][strConcat.charAt(i106)], 17, vzVar.c());
                            i106++;
                        }
                        te9.a(iArr2[i108][i8], 17, vzVar.c());
                        te9.a(260649, 18, vzVar.c());
                    }
                    i8 = i10 + i9;
                    iArr2 = te9.a;
                    te9.a(iArr2[i108][i7], 17, vzVar.c());
                    while (i11 < i97) {
                        te9.a(iArr2[i108][strConcat.charAt(i106)], 17, vzVar.c());
                        i106++;
                    }
                    te9.a(iArr2[i108][i8], 17, vzVar.c());
                    te9.a(260649, 18, vzVar.c());
                }
                byte[][] bArrG = vzVar.g(1, 4);
                if ((i2 > i) != (bArrG[0].length < bArrG.length)) {
                    bArrG = k(bArrG);
                    z = true;
                } else {
                    z = false;
                }
                int iMin2 = Math.min(i / bArrG[0].length, i2 / bArrG.length);
                if (iMin2 <= 1) {
                    return c(bArrG, 30);
                }
                byte[][] bArrG2 = vzVar.g(iMin2, iMin2 * 4);
                if (z) {
                    bArrG2 = k(bArrG2);
                }
                return c(bArrG2, 30);
        }
    }

    @Override // defpackage.jb5
    public void o(Exception exc) {
        ze3 ze3Var = lt4.Y;
        if (Log.isLoggable(ze3Var.b, 6)) {
            Log.e("MobileVisionBase", ze3Var.a("Error preloading model resource"), exc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc1
    public void p(cn3 cn3Var, e67 e67Var) throws w0 {
        o93 o93Var = (o93) e67Var;
        cn3Var.getClass();
        nn1 nn1Var = new nn1("BeforeReceive", 3);
        ho3 ho3Var = cn3Var.Y;
        nn1 nn1Var2 = ho3.o;
        ho3Var.getClass();
        nn1Var2.getClass();
        if (!ho3Var.e(nn1Var)) {
            int iC = ho3Var.c(nn1Var2);
            if (iC == -1) {
                throw new w0("Phase " + nn1Var2 + " was not registered for this pipeline", 2);
            }
            ho3Var.a.add(iC, new fl5(nn1Var, new ol5()));
        }
        ho3Var.f(nn1Var, new l16(o93Var, null, 0));
    }

    public String toString() {
        switch (this.U) {
            case 24:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.lv5
    public void n(int i, Object obj) {
    }

    @Override // defpackage.lv5
    public void m() {
    }
}
