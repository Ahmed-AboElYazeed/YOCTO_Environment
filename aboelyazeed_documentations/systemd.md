![image-20260523163529423](assets/image-20260523163529423.png)

![image-20260523163611313](assets/image-20260523163611313.png)

```
root@raspberrypi3-64:~# systemctl status
* raspberrypi3-64
    State: starting
    Units: 265 loaded (incl. loaded aliases)
     Jobs: 5 queued
   Failed: 1 units
    Since: Thu 1970-01-01 00:00:03 UTC; 55 years 4 months ago
  systemd: 255.21^
   CGroup: /
           |-init.scope
           | `-1 /sbin/init
           |-system.slice
           | |-avahi-daemon.service
           | | |-304 "avahi-daemon: running [raspberrypi3-64.local]"
           | | `-314 "avahi-daemon: chroot helper"
           | |-bluetooth.service
           | | `-303 /usr/libexec/bluetooth/bluetoothd
           | |-busybox-klogd.service
           | | `-268 /usr/sbin/klogd -n
           | |-busybox-syslog.service
           | | `-269 /usr/sbin/syslogd -n
           | |-connman.service
           | | `-300 /usr/sbin/connmand -n
           | |-dbus.service
           | | `-270 /usr/bin/dbus-daemon --system --address=systemd: --nofork --nopidfile --systemd-act...
           | |-ofono.service
           | | `-284 /usr/sbin/ofonod -n
           | |-rpcbind.service
           | | `-124 /usr/sbin/rpcbind -w -f
           | |-system-getty.slice
           | | `-getty@tty1.service
           | |   `-360 /sbin/agetty -o "-p -- \\u" --noclear - linux
           | |-system-wpa_supplicant.slice
           | | `-wpa_supplicant@wlan0.service
           | |   `-293 /usr/sbin/wpa_supplicant -c/etc/wpa_supplicant/wpa_supplicant-wlan0.conf -iwlan0
           | |-systemd-journald.service
           | | `-126 /usr/lib/systemd/systemd-journald
           | |-systemd-logind.service
           | | `-292 /usr/lib/systemd/systemd-logind
           | |-systemd-networkd-wait-online.service
           | | `-427 /usr/lib/systemd/systemd-networkd-wait-online
           | |-systemd-networkd.service
           | | `-301 /usr/lib/systemd/systemd-networkd
           | |-systemd-resolved.service
           | | `-250 /usr/lib/systemd/systemd-resolved
           | |-systemd-timesyncd.service
           | | `-251 /usr/lib/systemd/systemd-timesyncd
           | |-systemd-udevd.service
           | | `-udev
           | |   `-171 /usr/lib/systemd/systemd-udevd
           | |-systemd-userdbd.service
           | | |-180 /usr/lib/systemd/systemd-userdbd
           | | |-182 "systemd-userwork: waiting..."
           | | |-183 "systemd-userwork: waiting..."
           | | `-184 "systemd-userwork: waiting..."
           | |-wifi-configure.service
           | | `-395 /bin/systemctl enable --now systemd-networkd-wait-online.service
           | `-wpa_supplicant.service
           |   `-311 /usr/sbin/wpa_supplicant -u
           `-user.slice
             |-user-0.slice
             | |-session-c2.scope
             | | |-361 /bin/login --
             | | |-454 -sh
             | | `-464 systemctl status
             | `-user@0.service
             |   `-init.scope
             |     |-447 /usr/lib/systemd/systemd --user
             |     `-449 "(sd-pam)"
             `-user-1000.slice
               |-session-c1.scope
               | |-362 /usr/bin/weston --continue-without-input --modules=systemd-notify.so
               | |-437 "(sd-pam)"
               | |-438 /usr/libexec/weston-keyboard
               | `-439 /usr/libexec/weston-desktop-shell
               `-user@1000.service
                 `-init.scope
                   |-430 /usr/lib/systemd/systemd --user
                   `-432 "(sd-pam)"
root@raspberrypi3-64:~# 


```



### a running systemV service on the systemd yocto image

prove backward compitability.

![image-20260605005703943](assets/image-20260605005703943.png)
