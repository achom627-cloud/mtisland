package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class st9 {
    public static final fg a = new fg(1022);

    public static final void a(ij3 ij3Var, String str, int i, int i2, int i3) {
        if (i2 == -1) {
            int iK = k(i, i3, str);
            int iJ = j(iK, i3, str);
            if (iJ > iK) {
                ij3Var.d(str.substring(iK, iJ), kr2.U);
                return;
            }
            return;
        }
        int iK2 = k(i, i2, str);
        int iJ2 = j(iK2, i2, str);
        if (iJ2 > iK2) {
            String strSubstring = str.substring(iK2, iJ2);
            int iK3 = k(i2 + 1, i3, str);
            ij3Var.h(strSubstring, str.substring(iK3, j(iK3, i3, str)));
        }
    }

    public static final List b(nv2 nv2Var) {
        hu4 hu4Var = hu4.X;
        nv2Var.getClass();
        switch (nv2Var.b.ordinal()) {
            case 0:
                return null;
            case 1:
                return hu4Var.t();
            case 2:
                return hu4Var.v();
            case 3:
                return df1.U(hu4Var.A(), q39.d(0L, qz8.l(hu4.H(R.string.capsule_text_low, 16L), hu4.H(R.string.capsule_text_battery, 13L), hu4.H(R.string.capsule_text_plug_in, 17L), hu4.H(R.string.capsule_text_low_battery, 12L), hu4.H(R.string.capsule_text_charge, 22L))));
            case 4:
                return q39.d(10L, qz8.l(hu4.F(hu4Var, 10L, 320, null, 12), hu4.F(hu4Var, 1L, 321, null, 12), hu4.F(hu4Var, 11L, 326, null, 12), hu4.F(hu4Var, 3L, 327, null, 12), hu4.F(hu4Var, 2L, 328, null, 12), hu4.F(hu4Var, 5L, 329, null, 12), hu4.F(hu4Var, 4L, 330, null, 12), hu4.F(hu4Var, 6L, 331, null, 12), hu4.F(hu4Var, 12L, 332, null, 12), hu4.F(hu4Var, 13L, 323, null, 12), hu4.F(hu4Var, 0L, 324, null, 12), hu4.F(hu4Var, 14L, 325, null, 12), hu4.H(R.string.capsule_text_wifi, 7L), hu4.H(R.string.capsule_text_online, 8L), hu4.H(R.string.capsule_text_connected, 9L), hu4.H(R.string.capsule_text_wifi_on, 15L)));
            case 5:
                return q39.d(1L, qz8.l(hu4.G(hu4Var, 0L, iu0.r0, null, 281, 4), hu4.G(hu4Var, 1L, iu0.q0, null, 280, 4), hu4.G(hu4Var, 2L, iu0.t0, null, 285, 4), hu4.G(hu4Var, 3L, iu0.s0, null, 284, 4)));
            case 6:
                return q39.d(0L, qz8.l(hu4.F(hu4Var, 0L, 268, null, 12), hu4.F(hu4Var, 1L, 269, null, 12), hu4.F(hu4Var, 11L, 272, null, 12), hu4.F(hu4Var, 12L, 273, null, 12), hu4.F(hu4Var, 13L, 274, null, 12), hu4.F(hu4Var, 2L, 275, null, 12), hu4.F(hu4Var, 3L, 276, null, 12), hu4.F(hu4Var, 4L, 277, null, 12), hu4.F(hu4Var, 5L, 278, null, 12), hu4.F(hu4Var, 6L, 279, null, 12), hu4.F(hu4Var, 7L, 270, null, 12), hu4.F(hu4Var, 14L, 271, null, 12), hu4.H(R.string.capsule_text_usb, 8L), hu4.H(R.string.capsule_text_drive, 9L), hu4.H(R.string.capsule_text_mounted, 10L), hu4.H(R.string.capsule_text_connected, 15L)));
            case 7:
                return q39.d(0L, qz8.l(hu4.h(hu4Var, 0L, 268, 24.0f, 8), hu4.h(hu4Var, 1L, 269, 24.0f, 8), hu4.h(hu4Var, 21L, 272, 0.0f, 12), hu4.h(hu4Var, 23L, 273, 0.0f, 12), hu4.h(hu4Var, 25L, 274, 0.0f, 12), hu4.h(hu4Var, 2L, 275, 24.0f, 8), hu4.h(hu4Var, 3L, 276, 22.0f, 8), hu4.h(hu4Var, 4L, 277, 24.0f, 8), hu4.h(hu4Var, 5L, 278, 24.0f, 8), hu4.h(hu4Var, 6L, 279, 24.0f, 8), hu4.h(hu4Var, 7L, 270, 24.0f, 8), hu4.h(hu4Var, 27L, 271, 0.0f, 12), hu4.H(R.string.capsule_text_usb, 17L), hu4.H(R.string.capsule_text_ejected, 18L), hu4.H(R.string.capsule_text_removed, 19L), hu4.H(R.string.capsule_text_usb_ejected, 16L), hu4.H(R.string.capsule_text_usb_off, 28L), hu4.H(R.string.capsule_text_disconnected, 29L)));
            case 8:
                return q39.d(0L, qz8.l(hu4.h(hu4Var, 0L, 181, 24.0f, 8), hu4.h(hu4Var, 5L, 182, 24.0f, 8), hu4.h(hu4Var, 20L, 185, 0.0f, 12), hu4.h(hu4Var, 22L, 186, 0.0f, 12), hu4.h(hu4Var, 24L, 187, 0.0f, 12), hu4.h(hu4Var, 26L, 188, 0.0f, 12), hu4.h(hu4Var, 13L, 189, 22.0f, 8), hu4.h(hu4Var, 15L, 190, 22.0f, 8), hu4.h(hu4Var, 1L, 191, 24.0f, 8), hu4.h(hu4Var, 2L, 192, 24.0f, 8), hu4.h(hu4Var, 3L, 183, 24.0f, 8), hu4.h(hu4Var, 4L, 184, 24.0f, 8), hu4.H(R.string.capsule_text_audio, 18L), hu4.H(R.string.capsule_text_headphones, 17L), hu4.H(R.string.capsule_text_disconnected, 16L), hu4.H(R.string.capsule_text_buds, 27L)));
            case 9:
                return hu4Var.z();
            case 10:
                return hu4Var.u();
            case 11:
                return q39.d(0L, qz8.l(hu4.F(hu4Var, 0L, 255, null, 12), hu4.F(hu4Var, 1L, 256, null, 12), hu4.F(hu4Var, 2L, 260, null, 12), hu4.F(hu4Var, 3L, 261, null, 12), hu4.F(hu4Var, 4L, 262, null, 12), hu4.F(hu4Var, 12L, 263, null, 12), hu4.F(hu4Var, 5L, 264, null, 12), hu4.F(hu4Var, 6L, 265, null, 12), hu4.F(hu4Var, 7L, 266, null, 12), hu4.F(hu4Var, 13L, 267, null, 12), hu4.F(hu4Var, 14L, 257, null, 12), hu4.F(hu4Var, 15L, 258, null, 12), hu4.F(hu4Var, 16L, 259, null, 12), hu4.H(R.string.capsule_text_hi, 9L), hu4.H(R.string.capsule_text_open, 10L), hu4.H(R.string.capsule_text_welcome, 11L), hu4.H(R.string.capsule_text_unlocked, 8L), hu4.H(R.string.capsule_text_hello, 17L)));
            case 12:
                return q39.d(0L, qz8.l(hu4.F(hu4Var, 0L, 181, null, 12), hu4.F(hu4Var, 5L, 182, null, 12), hu4.F(hu4Var, 6L, 185, null, 12), hu4.F(hu4Var, 7L, 186, null, 12), hu4.F(hu4Var, 8L, 187, null, 12), hu4.F(hu4Var, 9L, 188, null, 12), hu4.F(hu4Var, 10L, 189, null, 12), hu4.F(hu4Var, 11L, 190, null, 12), hu4.F(hu4Var, 1L, 191, null, 12), hu4.F(hu4Var, 2L, 192, null, 12), hu4.F(hu4Var, 3L, 183, null, 12), hu4.F(hu4Var, 4L, 184, null, 12)));
            case 13:
                return qz8.l(hu4.G(hu4Var, 0L, iu0.o0, null, 135, 4), hu4.G(hu4Var, 1L, iu0.n0, null, 134, 4), hu4.G(hu4Var, 2L, iu0.p0, null, 136, 4));
            case 14:
                return hu4Var.s();
            case 15:
                return hu4Var.r();
            case 16:
                return hu4Var.x();
            case 17:
                return hu4Var.w();
            case 18:
                return hu4Var.y();
            case 19:
                return q39.d(1L, qz8.l(hu4.h(hu4Var, 1L, 292, 20.0f, 8), hu4.h(hu4Var, 0L, 293, 20.0f, 8), hu4.h(hu4Var, 17L, 298, 0.0f, 12), hu4.h(hu4Var, 19L, 299, 0.0f, 12), hu4.h(hu4Var, 21L, 300, 0.0f, 12), hu4.h(hu4Var, 23L, 301, 0.0f, 12), hu4.h(hu4Var, 25L, 302, 0.0f, 12), hu4.h(hu4Var, 5L, 303, 24.0f, 8), hu4.F(hu4Var, 26L, 304, null, 12), hu4.F(hu4Var, 27L, 305, null, 12), hu4.h(hu4Var, 2L, 294, 24.0f, 8), hu4.h(hu4Var, 3L, 295, 20.0f, 8), hu4.h(hu4Var, 4L, 296, 24.0f, 8), hu4.h(hu4Var, 29L, 297, 0.0f, 12), hu4.H(R.string.capsule_text_vpn, 13L), hu4.H(R.string.capsule_text_no_vpn, 14L), hu4.H(R.string.capsule_text_vpn_off, 12L), hu4.H(R.string.capsule_text_unprotected, 15L), hu4.H(R.string.capsule_text_disconnected, 30L)));
            case 20:
                return q39.d(5L, qz8.l(hu4.G(hu4Var, 0L, iu0.x0, null, 243, 4), hu4.G(hu4Var, 1L, iu0.w0, null, 242, 4), hu4.G(hu4Var, 2L, iu0.y0, null, 31, 4), hu4.G(hu4Var, 3L, iu0.B0, null, 254, 4), hu4.G(hu4Var, 4L, iu0.A0, null, 253, 4), hu4.G(hu4Var, 5L, iu0.C0, null, 241, 4), hu4.G(hu4Var, 6L, iu0.z0, null, 251, 4), hu4.G(hu4Var, 7L, iu0.K0, null, 252, 4)));
            case 21:
                return df1.V(hu4Var.i(), hu4.H(R.string.capsule_text_connected, 19L));
            case 22:
                return q39.d(11L, qz8.l(hu4.h(hu4Var, 0L, 118, 0.0f, 12), hu4.h(hu4Var, 11L, 119, 0.0f, 12), hu4.h(hu4Var, 5L, 123, 0.0f, 12), hu4.h(hu4Var, 1L, 124, 0.0f, 12), hu4.h(hu4Var, 2L, 125, 0.0f, 12), hu4.h(hu4Var, 12L, 126, 0.0f, 12), hu4.h(hu4Var, 13L, 127, 0.0f, 12), hu4.h(hu4Var, 14L, 128, 0.0f, 12), hu4.h(hu4Var, 15L, 129, 0.0f, 12), hu4.h(hu4Var, 3L, 130, 0.0f, 12), hu4.h(hu4Var, 4L, 120, 0.0f, 12), hu4.h(hu4Var, 6L, 121, 0.0f, 12), hu4.h(hu4Var, 16L, 122, 0.0f, 12), hu4.H(R.string.capsule_text_bt, 9L), hu4.H(R.string.capsule_text_bluetooth, 7L), hu4.H(R.string.capsule_text_bt_off, 10L), hu4.H(R.string.capsule_text_bluetooth_off, 8L), hu4.H(R.string.capsule_text_no_bt, 19L), hu4.H(R.string.capsule_text_disconnected, 20L)));
            case 23:
                return qz8.l(hu4.F(hu4Var, 0L, 168, null, 12), hu4.F(hu4Var, 1L, 169, null, 12), hu4.F(hu4Var, 2L, 173, null, 12), hu4.F(hu4Var, 3L, 174, null, 12), hu4.F(hu4Var, 5L, 175, null, 12), hu4.F(hu4Var, 4L, 176, null, 12), hu4.F(hu4Var, 6L, 177, null, 12), hu4.F(hu4Var, 7L, 178, null, 12), hu4.F(hu4Var, 11L, 179, null, 12), hu4.F(hu4Var, 12L, 180, null, 12), hu4.F(hu4Var, 13L, 170, null, 12), hu4.F(hu4Var, 14L, 171, null, 12), hu4.F(hu4Var, 15L, 172, null, 12), hu4.H(R.string.capsule_text_dnd, 8L), hu4.H(R.string.capsule_text_quiet, 9L), hu4.H(R.string.capsule_text_focus, 10L), hu4.H(R.string.capsule_text_dnd_on, 16L));
            case 24:
                return qz8.l(hu4.h(hu4Var, 0L, 168, 24.0f, 8), hu4.h(hu4Var, 3L, 169, 24.0f, 8), hu4.h(hu4Var, 5L, 173, 24.0f, 8), hu4.h(hu4Var, 10L, 174, 0.0f, 12), hu4.h(hu4Var, 12L, 175, 0.0f, 12), hu4.h(hu4Var, 14L, 176, 0.0f, 12), hu4.h(hu4Var, 16L, 177, 0.0f, 12), hu4.h(hu4Var, 18L, 178, 0.0f, 12), hu4.h(hu4Var, 20L, 179, 0.0f, 12), hu4.h(hu4Var, 22L, 180, 0.0f, 12), hu4.h(hu4Var, 24L, 170, 0.0f, 12), hu4.h(hu4Var, 26L, 171, 0.0f, 12), hu4.h(hu4Var, 28L, 172, 0.0f, 12), hu4.H(R.string.capsule_text_dnd, 7L), hu4.H(R.string.capsule_text_dnd_off, 6L), hu4.H(R.string.capsule_text_quiet_off, 8L), hu4.H(R.string.capsule_text_focus_off, 29L));
            case 25:
                return q39.d(2L, qz8.l(hu4.F(hu4Var, 5L, 227, null, 12), hu4.F(hu4Var, 4L, 228, null, 12), hu4.F(hu4Var, 2L, 233, null, 12), hu4.F(hu4Var, 1L, 234, null, 12), hu4.F(hu4Var, 3L, 235, null, 12), hu4.F(hu4Var, 9L, 237, null, 12), hu4.F(hu4Var, 0L, 238, null, 12), hu4.F(hu4Var, 10L, 230, null, 12), hu4.H(R.string.capsule_text_auto, 7L), hu4.H(R.string.capsule_text_rotation, 6L), hu4.H(R.string.capsule_text_auto_rotate, 8L), hu4.H(R.string.capsule_text_rotate, 11L)));
            case 26:
                return q39.d(11L, qz8.l(hu4.h(hu4Var, 11L, 227, 0.0f, 4), hu4.h(hu4Var, 13L, 228, 0.0f, 12), hu4.F(hu4Var, 14L, 231, null, 12), hu4.F(hu4Var, 15L, 232, null, 12), hu4.h(hu4Var, 17L, 233, 0.0f, 12), hu4.h(hu4Var, 3L, 234, 24.0f, 8), hu4.h(hu4Var, 5L, 235, 24.0f, 8), hu4.F(hu4Var, 18L, 236, null, 12), hu4.h(hu4Var, 20L, 237, 0.0f, 12), hu4.h(hu4Var, 0L, 238, 24.0f, 8), hu4.F(hu4Var, 6L, 229, null, 12), hu4.h(hu4Var, 22L, 230, 0.0f, 12), hu4.H(R.string.capsule_text_rotation, 8L), hu4.H(R.string.capsule_text_locked, 9L), hu4.H(R.string.capsule_text_rotation_locked, 7L), hu4.H(R.string.capsule_text_auto_off, 23L)));
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return qz8.l(hu4.F(hu4Var, 1L, 106, null, 12), hu4.F(hu4Var, 0L, 107, null, 12), hu4.F(hu4Var, 3L, 110, null, 12), hu4.F(hu4Var, 2L, 111, null, 12), hu4.F(hu4Var, 11L, 112, null, 12), hu4.F(hu4Var, 12L, 113, null, 12), hu4.F(hu4Var, 5L, 114, null, 12), hu4.F(hu4Var, 4L, 115, null, 12), hu4.F(hu4Var, 13L, 116, null, 12), hu4.F(hu4Var, 14L, 117, null, 12), hu4.F(hu4Var, 7L, 108, null, 12), hu4.F(hu4Var, 6L, 109, null, 12), hu4.H(R.string.capsule_text_eco, 9L), hu4.H(R.string.capsule_text_battery_saver, 8L), hu4.H(R.string.capsule_text_power_saving, 10L), hu4.H(R.string.capsule_text_eco_on, 15L));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return qz8.l(hu4.h(hu4Var, 1L, 106, 20.0f, 8), hu4.h(hu4Var, 0L, 107, 20.0f, 8), hu4.h(hu4Var, 3L, 110, 20.0f, 8), hu4.h(hu4Var, 2L, 111, 20.0f, 8), hu4.h(hu4Var, 21L, 112, 0.0f, 12), hu4.h(hu4Var, 23L, 113, 0.0f, 12), hu4.h(hu4Var, 5L, 114, 20.0f, 8), hu4.h(hu4Var, 4L, 115, 20.0f, 8), hu4.h(hu4Var, 25L, 116, 0.0f, 12), hu4.h(hu4Var, 27L, 117, 0.0f, 12), hu4.h(hu4Var, 7L, 108, 20.0f, 8), hu4.h(hu4Var, 6L, 109, 20.0f, 8), hu4.H(R.string.capsule_text_eco, 18L), hu4.H(R.string.capsule_text_battery_saver, 17L), hu4.H(R.string.capsule_text_eco_off, 19L), hu4.H(R.string.capsule_text_battery_saver_off, 16L), hu4.H(R.string.capsule_text_normal, 28L));
            case 29:
                return qz8.l(hu4.F(hu4Var, 1L, 207, null, 12), hu4.F(hu4Var, 0L, 208, null, 12), hu4.F(hu4Var, 7L, 214, null, 12), hu4.F(hu4Var, 8L, 215, null, 12), hu4.F(hu4Var, 9L, 216, null, 12), hu4.F(hu4Var, 10L, 217, null, 12), hu4.F(hu4Var, 11L, 218, null, 12), hu4.F(hu4Var, 12L, 219, null, 12), hu4.F(hu4Var, 3L, 209, null, 12), hu4.F(hu4Var, 2L, 210, null, 12), hu4.F(hu4Var, 4L, 211, null, 12), hu4.H(R.string.capsule_text_gps, 6L), hu4.H(R.string.capsule_text_location, 5L), hu4.H(R.string.capsule_text_gps_on, 13L));
            case 30:
                return qz8.l(hu4.h(hu4Var, 1L, 207, 22.0f, 8), hu4.h(hu4Var, 0L, 208, 20.0f, 8), hu4.F(hu4Var, 14L, 212, null, 12), hu4.F(hu4Var, 15L, 213, null, 12), hu4.h(hu4Var, 17L, 214, 0.0f, 12), hu4.h(hu4Var, 19L, 215, 0.0f, 12), hu4.h(hu4Var, 21L, 216, 0.0f, 12), hu4.h(hu4Var, 23L, 217, 0.0f, 12), hu4.h(hu4Var, 25L, 218, 0.0f, 12), hu4.h(hu4Var, 27L, 219, 0.0f, 12), hu4.h(hu4Var, 3L, 209, 22.0f, 8), hu4.h(hu4Var, 2L, 210, 22.0f, 8), hu4.h(hu4Var, 4L, 211, 22.0f, 8), hu4.H(R.string.capsule_text_gps, 12L), hu4.H(R.string.capsule_text_location, 11L), hu4.H(R.string.capsule_text_gps_off, 13L), hu4.H(R.string.capsule_text_location_off, 10L), hu4.H(R.string.capsule_text_no_gps, 28L));
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                return q39.d(0L, qz8.l(hu4.F(hu4Var, 0L, 137, null, 12), hu4.F(hu4Var, 1L, 138, null, 12), hu4.F(hu4Var, 2L, 148, null, 12), hu4.F(hu4Var, 3L, 149, null, 12), hu4.F(hu4Var, 4L, 150, null, 12), hu4.F(hu4Var, 5L, 151, null, 12), hu4.F(hu4Var, 6L, 152, null, 12), hu4.F(hu4Var, 7L, 153, null, 12), hu4.F(hu4Var, 8L, 154, null, 12), hu4.F(hu4Var, 9L, 155, null, 12), hu4.F(hu4Var, 10L, 139, null, 12), hu4.F(hu4Var, 11L, 140, null, 12), hu4.F(hu4Var, 12L, 141, null, 12), hu4.F(hu4Var, 13L, 142, null, 12), hu4.F(hu4Var, 14L, 143, null, 12), hu4.F(hu4Var, 15L, 144, null, 12), hu4.F(hu4Var, 16L, 145, null, 12), hu4.F(hu4Var, 17L, 146, null, 12), hu4.H(R.string.capsule_text_charged, 18L), hu4.H(R.string.capsule_text_battery, 19L), hu4.H(R.string.capsule_text_ready, 20L), hu4.H(R.string.capsule_text_done, 21L)));
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                return q39.d(0L, qz8.l(hu4.F(hu4Var, 0L, 220, null, 12), hu4.F(hu4Var, 5L, 221, null, 12), hu4.F(hu4Var, 6L, 222, null, 12), hu4.F(hu4Var, 1L, 223, null, 12), hu4.F(hu4Var, 7L, 224, null, 12), hu4.F(hu4Var, 8L, 225, null, 12), hu4.F(hu4Var, 9L, 226, null, 12), hu4.H(R.string.capsule_text_mobile_data, 2L), hu4.H(R.string.capsule_text_data, 3L), hu4.H(R.string.capsule_text_online, 4L)));
            case 33:
                return q39.d(0L, qz8.l(hu4.E(hu4Var, 0L, R.drawable.ic_mobile_data_off), hu4.h(hu4Var, 5L, 220, 0.0f, 12), hu4.h(hu4Var, 6L, 221, 0.0f, 12), hu4.h(hu4Var, 7L, 222, 0.0f, 12), hu4.h(hu4Var, 1L, 223, 0.0f, 12), hu4.h(hu4Var, 8L, 224, 0.0f, 12), hu4.h(hu4Var, 9L, 225, 0.0f, 12), hu4.h(hu4Var, 10L, 226, 0.0f, 12), hu4.H(R.string.capsule_text_mobile_data, 2L), hu4.H(R.string.capsule_text_data, 3L), hu4.H(R.string.capsule_text_offline, 4L)));
            default:
                ev2.m();
                return null;
        }
    }

    public static final List c(nv2 nv2Var) {
        hu4 hu4Var = hu4.X;
        nv2Var.getClass();
        switch (nv2Var.b.ordinal()) {
            case 0:
                return null;
            case 1:
                return hu4Var.k();
            case 2:
                return df1.V(hu4Var.i(), hu4.H(R.string.capsule_text_connected, 19L));
            case 3:
                return hu4Var.k();
            case 4:
                return df1.V(hu4Var.q(), hu4.H(R.string.capsule_text_connected, 20L));
            case 5:
                return hu4Var.q();
            case 6:
                return df1.V(hu4Var.q(), hu4.H(R.string.capsule_text_connected, 20L));
            case 7:
                return df1.V(hu4Var.A(), hu4.H(R.string.capsule_text_disconnected, 23L));
            case 8:
                return df1.V(hu4Var.i(), hu4.H(R.string.capsule_text_disconnected, 20L));
            case 9:
                return df1.V(hu4Var.A(), hu4.H(R.string.capsule_text_disconnected, 23L));
            case 10:
                return hu4Var.k();
            case 11:
                return df1.V(hu4Var.q(), hu4.H(R.string.capsule_text_completed, 9L));
            case 12:
                return hu4Var.k();
            case 13:
                return hu4Var.q();
            case 14:
                return hu4Var.q();
            case 15:
                return hu4Var.A();
            case 16:
                return hu4Var.q();
            case 17:
                return hu4Var.A();
            case 18:
                return df1.V(hu4Var.q(), hu4.H(R.string.capsule_text_connected, 20L));
            case 19:
                return df1.V(hu4Var.A(), hu4.H(R.string.capsule_text_disconnected, 23L));
            case 20:
                return hu4Var.q();
            case 21:
                return df1.V(hu4Var.q(), hu4.H(R.string.capsule_text_connected, 20L));
            case 22:
                return df1.V(hu4Var.A(), hu4.H(R.string.capsule_text_disconnected, 23L));
            case 23:
                return hu4Var.q();
            case 24:
                return hu4Var.A();
            case 25:
                return hu4Var.q();
            case 26:
                return hu4Var.A();
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return hu4Var.q();
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return hu4Var.A();
            case 29:
                return hu4Var.q();
            case 30:
                return hu4Var.A();
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                return hu4Var.k();
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                return hu4Var.q();
            case 33:
                return hu4Var.A();
            default:
                ev2.m();
                return null;
        }
    }

    public static final dm1 d(nv2 nv2Var) {
        nv2Var.getClass();
        List listB = b(nv2Var);
        return listB != null ? n39.f(nv2Var.o, listB) : new dm1(0L, R.drawable.ic_test_dot_8, iu0.U, R.drawable.ic_android_mini_24, 0, null, null, 4080);
    }

    public static final dm1 e(nv2 nv2Var) {
        nv2Var.getClass();
        return q39.n(d(nv2Var), nv2Var.C);
    }

    public static final dm1 f(nv2 nv2Var) {
        nv2Var.getClass();
        List listC = c(nv2Var);
        return listC != null ? n39.f(nv2Var.p, listC) : new dm1(0L, R.drawable.ic_test_dot_8, iu0.U, R.drawable.ic_android_mini_24, 0, null, null, 4080);
    }

    public static final dm1 g(nv2 nv2Var) {
        nv2Var.getClass();
        return q39.n(f(nv2Var), nv2Var.D);
    }

    public static final boolean h(nv2 nv2Var, boolean z) {
        long j = z ? nv2Var.o : nv2Var.p;
        List listB = z ? b(nv2Var) : c(nv2Var);
        if (listB != null) {
            return q39.h(j, listB);
        }
        return j == 0 || j == -1;
    }

    public static bi5 i(String str) {
        int i;
        str.getClass();
        if (str.length() - 1 < 0) {
            bi5.b.getClass();
            return ai5.b;
        }
        ai5 ai5Var = bi5.b;
        ij3 ij3Var = new ij3(1);
        int length = str.length() - 1;
        int i2 = 0;
        int i3 = -1;
        if (length >= 0) {
            int i4 = 0;
            i = 0;
            int i5 = -1;
            while (true) {
                if (i2 != 1000) {
                    char cCharAt = str.charAt(i4);
                    if (cCharAt == '&') {
                        a(ij3Var, str, i, i5, i4);
                        i = i4 + 1;
                        i2++;
                        i5 = -1;
                    } else if (cCharAt == '=' && i5 == -1) {
                        i5 = i4;
                    }
                    if (i4 == length) {
                        i3 = i5;
                        break;
                    }
                    i4++;
                }
                return ij3Var.I();
            }
        }
        i = 0;
        if (i2 != 1000) {
            a(ij3Var, str, i, i3, str.length());
        }
        return ij3Var.I();
    }

    public static final int j(int i, int i2, String str) {
        while (i2 > i && n58.d(str.charAt(i2 - 1))) {
            i2--;
        }
        return i2;
    }

    public static final int k(int i, int i2, String str) {
        while (i < i2 && n58.d(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
